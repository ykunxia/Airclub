package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalJobDTO;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.domain.PortalJobUserDO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalJobUserMapper;
import com.airclub.service.PortalJobService;
import com.airclub.service.PortalJobUserService;
import com.airclub.service.SequenceService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

@Service("portalJobUserService")
public class PortalJobUserServiceImpl implements PortalJobUserService {

	private Logger logger = LoggerFactory.getLogger(PortalJobUserServiceImpl.class);

	@Autowired
	private PortalJobUserMapper portalJobUserMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalJobService portalJobService;

	@Override
	public PortalJobUserDTO batchAddEntity(PortalJobUserDTO portalJobUserDto) throws BaseException {
		PortalJobDTO portalJobDTO = portalJobService.findEntity(portalJobUserDto.getJobId());
		if (null == portalJobDTO) {
			throw new BaseException("query.obj.not.found", "职位[" + portalJobUserDto.getJobId() + "]");
		}
		List<Long> selStaffIdList = ObjectConversion.copy(portalJobUserDto.getSelStaffIdList(), Long.class);
		logger.info("=====batchAddEntity==selStaffIdList:{}", JSON.toJSONString(selStaffIdList));
		List<Long> oldSelStaffIdList =  ObjectConversion.copy(portalJobUserDto.getOldSelStaffIdList(), Long.class);
		logger.info("=====batchAddEntity==oldSelStaffIdList:{}", JSON.toJSONString(oldSelStaffIdList));
		// 取交集
		selStaffIdList.retainAll(oldSelStaffIdList);
		List<Long> noDoStaffIdList = selStaffIdList;

		// 新 - 旧，需增
		selStaffIdList = ObjectConversion.copy(portalJobUserDto.getSelStaffIdList(), Long.class);
		selStaffIdList.removeAll(oldSelStaffIdList);
		List<Long> addStaffIdList = selStaffIdList;

		// 旧 - 新，需减
		selStaffIdList = ObjectConversion.copy(portalJobUserDto.getSelStaffIdList(), Long.class);
		oldSelStaffIdList.removeAll(selStaffIdList);
		List<Long> deleteStaffIdList = oldSelStaffIdList;

		// 计算有没有超出约定的职位供职人数限定
		int newNumber = noDoStaffIdList.size();
		if (CollectionUtils.isNotEmpty(addStaffIdList)) {
			newNumber += addStaffIdList.size();
		}
		if (CollectionUtils.isNotEmpty(deleteStaffIdList)) {
			newNumber -= deleteStaffIdList.size();
		}

		if (newNumber > portalJobDTO.getJobAmount()) {
			throw new BaseException("job.amount.limit.fail", String.valueOf(portalJobDTO.getJobAmount()));
		}

		if (CollectionUtils.isNotEmpty(addStaffIdList)) {
			PortalJobUserDTO addPortalJobUserDto = new PortalJobUserDTO();
			BeanUtils.copyProperties(portalJobUserDto, addPortalJobUserDto);
			for (Long userId : addStaffIdList) {
				addPortalJobUserDto.setUserId(userId);
				addEntity(addPortalJobUserDto);
			}
		}
		if (CollectionUtils.isNotEmpty(deleteStaffIdList)) {
			PortalJobUserDTO deletePortalJobUserDto = new PortalJobUserDTO();
			BeanUtils.copyProperties(portalJobUserDto, deletePortalJobUserDto);
			for (Long userId : deleteStaffIdList) {
				deletePortalJobUserDto.setUserId(userId);
				deleteEntity(deletePortalJobUserDto);
			}
		}
		return portalJobUserDto;
	}

	@Override
	public PortalJobUserDTO addEntity(PortalJobUserDTO portalJobUserDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalJobUserDto));
		PortalJobUserDO portalJobUserDo = new PortalJobUserDO();
		BeanUtils.copyProperties(portalJobUserDto, portalJobUserDo);
//		portalJobUserDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalJobUserMapper.checkRepeat(portalJobUserDo);
		portalJobUserDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long jobUserId = sequenceService.getSequenceId("PORTAL_JOB_USER.JOB_USER_ID_SEQ");
		portalJobUserDo.setJobUserId(jobUserId);
		portalJobUserDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalJobUserDo.setJobUserState("0AA");
		portalJobUserDo.setVersion(0L);
		record = portalJobUserMapper.add(portalJobUserDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalJobUserDo, portalJobUserDto);
		return portalJobUserDto;
	}

	@Override
	public boolean deleteEntity(Long jobUserId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(jobUserId));
		PortalJobUserDO portalJobUserDo = new PortalJobUserDO();
		portalJobUserDo.setJobUserId(jobUserId);
		portalJobUserDo = portalJobUserMapper.findEntity(portalJobUserDo);
		if (null == portalJobUserDo) {
			throw new BaseException("not.found");
		}
		return portalJobUserMapper.delEntity(jobUserId) == 1 ? true : false;
	}

	@Override
	public boolean deleteEntity(PortalJobUserDTO portalJobUserDto) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(portalJobUserDto));
		PortalJobUserDO portalJobUserDo = new PortalJobUserDO();
		BeanUtils.copyProperties(portalJobUserDto, portalJobUserDo);
		return portalJobUserMapper.delEntityUserIdJobId(portalJobUserDo) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalJobUserDTO portalJobUserDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalJobUserDto));
		PortalJobUserDO portalJobUserDo = new PortalJobUserDO();
		BeanUtils.copyProperties(portalJobUserDto, portalJobUserDo);
		return portalJobUserMapper.update(portalJobUserDo);
	}

	@Override
	public PortalJobUserDTO findEntity(Long jobUserId) throws BaseException {
		logger.info("findEntity");
		PortalJobUserDO portalJobUserDo = new PortalJobUserDO();
		portalJobUserDo.setJobUserId(jobUserId);
		portalJobUserDo = portalJobUserMapper.findEntity(portalJobUserDo);
		if (null == portalJobUserDo) {
			return null;
		}
		PortalJobUserDTO portalJobUserDto = new PortalJobUserDTO();
		BeanUtils.copyProperties(portalJobUserDo, portalJobUserDto);
		return portalJobUserDto;
	}

	@Override
	public List<PortalJobUserDTO> findList(Map map) throws BaseException {
		List<PortalJobUserDTO> dtoList = new ArrayList<>();
		List<PortalJobUserDO> doList = portalJobUserMapper.findPortalJobUserList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalJobUserDTO.class);
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalJobUserDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalJobUserDTO> dtoList = findList(map);
		Integer totalRecord = portalJobUserMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalJobUserDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public List<PortalJobUserDTO> findSameDepartmentStaffList(Map map) throws BaseException {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object || object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		Map qryMap;
		// 查询当前用户所在部门，如果有兼职，可能查到多个部门信息
		qryMap = new HashMap();
		qryMap.put("userId", loginUserDTO.getUserId());
		List<PortalJobUserDTO> portalJobUserDTOList = this.findList(qryMap);
		if (CollectionUtils.isNotEmpty(portalJobUserDTOList)) {
			//查到部门信息，可能是多个部门
			List<Long> departmentIdList = portalJobUserDTOList.stream().map(PortalJobUserDTO::getDepartmentId).collect(Collectors.toList());
			// 如果传了部门进来，只返回指定部门的，一个人可能任职多部门
			if (null != MapUtils.getLong(map, "departmentId")) {
				departmentIdList = departmentIdList.stream().filter(departmentId -> MapUtils.getLong(map, "departmentId").equals(departmentId)).collect(Collectors.toList());
			}
			qryMap = new HashMap();
			qryMap.put("departmentIdList", departmentIdList);
			// 查询同部门的人，包括自己
			portalJobUserDTOList = this.findList(qryMap);
			if (CollectionUtils.isEmpty(portalJobUserDTOList)) {
				logger.error("=====没有找到当前登录人的部门信息:{}", qryMap);
			}
			// 排除自己
			portalJobUserDTOList = portalJobUserDTOList.stream().filter(portalJobUserDTO -> !portalJobUserDTO.getUserId().equals(loginUserDTO.getUserId())).collect(Collectors.toList());
			if (CollectionUtils.isEmpty(portalJobUserDTOList)) {
				logger.error("=====没有同部门的人:{}", qryMap);
			}
			return portalJobUserDTOList;
		}
		return new ArrayList<>();
	}
}
