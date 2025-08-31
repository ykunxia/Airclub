package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalDepartmentDTO;
import com.airclub.domain.PortalDepartmentDO;
import com.airclub.model.PortalJobDTO;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalDepartmentMapper;
import com.airclub.service.*;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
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
import java.util.stream.Collectors;

@Service("portalDepartmentService")
public class PortalDepartmentServiceImpl implements PortalDepartmentService {

	private Logger logger = LoggerFactory.getLogger(PortalDepartmentServiceImpl.class);

	@Autowired
	private PortalDepartmentMapper portalDepartmentMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalJobUserService portalJobUserService;

	@Autowired
	PortalJobService portalJobService;

	@Override
	public PortalDepartmentDTO addEntity(PortalDepartmentDTO portalDepartmentDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalDepartmentDto));
		PortalDepartmentDO portalDepartmentDo = new PortalDepartmentDO();
		BeanUtils.copyProperties(portalDepartmentDto, portalDepartmentDo);
		portalDepartmentDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalDepartmentMapper.checkRepeat(portalDepartmentDo);
		portalDepartmentDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long departmentId = sequenceService.getSequenceId("PORTAL_DEPARTMENT.DEPARTMENT_ID_SEQ");
		portalDepartmentDo.setDepartmentId(departmentId);
		portalDepartmentDo.setDepartmentState("0AA");
		portalDepartmentDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalDepartmentDo.setVersion(0L);
		if (null == portalDepartmentDo.getDepartmentSort()) {
			portalDepartmentDo.setDepartmentSort(0f);
		}
		record = portalDepartmentMapper.add(portalDepartmentDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalDepartmentDo, portalDepartmentDto);
		return portalDepartmentDto;
	}

	@Override
	public boolean deleteEntity(Long departmentId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(departmentId));
		PortalDepartmentDO portalDepartmentDo = new PortalDepartmentDO();
		portalDepartmentDo.setDepartmentId(departmentId);
		portalDepartmentDo = portalDepartmentMapper.findEntity(portalDepartmentDo);
		if (null == portalDepartmentDo) {
			throw new BaseException("not.found");
		}
		return portalDepartmentMapper.delEntity(departmentId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalDepartmentDTO portalDepartmentDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalDepartmentDto));
		PortalDepartmentDO portalDepartmentDo = new PortalDepartmentDO();
		BeanUtils.copyProperties(portalDepartmentDto, portalDepartmentDo);
		return portalDepartmentMapper.update(portalDepartmentDo);
	}

	@Override
	public PortalDepartmentDTO findEntity(Long departmentId) throws BaseException {
		logger.info("findEntity");
		PortalDepartmentDO portalDepartmentDo = new PortalDepartmentDO();
		portalDepartmentDo.setDepartmentId(departmentId);
		portalDepartmentDo = portalDepartmentMapper.findEntity(portalDepartmentDo);
		if (null == portalDepartmentDo) {
			return null;
		}
		PortalDepartmentDTO portalDepartmentDto = new PortalDepartmentDTO();
		BeanUtils.copyProperties(portalDepartmentDo, portalDepartmentDto);
		return portalDepartmentDto;
	}

	/***
	 * 获取登录人信息
	 * @return
	 */
	private PortalUserDTO getLogonInfo() {
		PortalUserDTO loginUserDTO = null;
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
		}
		return loginUserDTO;
	}

	@Override
	public List<PortalDepartmentDTO> findList(Map map) throws BaseException {

		PortalUserDTO portalUserDTO = getLogonInfo();
		Map portalJobUserMap = new HashMap();
		portalJobUserMap.put("userId",portalUserDTO.getUserId());
		List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findList(portalJobUserMap);
		PortalJobUserDTO portalJobUserDTO = new PortalJobUserDTO();
		List<Long> jobIdList = portalJobUserDTOList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
		Map jobIdMap = new HashMap();
		jobIdMap.put("jobIdList",jobIdList);
		List<PortalJobDTO> portalJobDTOList = portalJobService.findList(jobIdMap);

		Integer powerLevelMax = portalJobDTOList.get(0).getPowerLevel();
		for (int i = 0;i<portalJobDTOList.size(); i++) {
			if (powerLevelMax < portalJobDTOList.get(i).getPowerLevel()){
				powerLevelMax = portalJobDTOList.get(i).getPowerLevel();
			}
		}

		List<PortalDepartmentDTO> dtoList = new ArrayList<>();
		List<PortalDepartmentDO> doList = portalDepartmentMapper.findPortalDepartmentList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalDepartmentDTO.class);
		}

		// 如果是传了qryAll，表示是要查出部门和员工
		if (StringUtils.isNotBlank(MapUtils.getString(map, "qryAll"))) {
			final Integer powerLevel = powerLevelMax;
			dtoList.stream().forEach(portalDepartmentDTO -> {
				try {
					Map qryMap = new HashMap();
					qryMap.put("departmentId", portalDepartmentDTO.getDepartmentId());
					List<PortalJobUserDTO> departmentUserDTOList = portalJobUserService.findList(qryMap);
					List<PortalJobUserDTO> departmentUserDtoList = new ArrayList<>();


					if (CollectionUtils.isNotEmpty(departmentUserDTOList)) {

						for (int i = 0;i< departmentUserDTOList.size(); i++) {
							Map portalJobUsermap = new HashMap();
							portalJobUsermap.put("userId",departmentUserDTOList.get(i).getUserId());
							List<PortalJobUserDTO> portalJobUserDtoList = portalJobUserService.findList(portalJobUsermap);
							PortalJobUserDTO portalJobUserDto = new PortalJobUserDTO();
							List<Long> jobIdlist = portalJobUserDtoList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
							Map jobIdmap = new HashMap();
							jobIdmap.put("jobIdList",jobIdlist);
							List<PortalJobDTO> portalJobDtoList = portalJobService.findList(jobIdmap);

							Integer powerLevelmax = portalJobDtoList.get(0).getPowerLevel();
							for (int j = 0;j<portalJobDtoList.size(); j++) {
								if (powerLevelmax < portalJobDtoList.get(j).getPowerLevel()){
									powerLevelmax = portalJobDtoList.get(j).getPowerLevel();
								}
							}

							if (powerLevel >= powerLevelmax) {
								departmentUserDtoList.add(departmentUserDTOList.get(i));
							}

						}

						portalDepartmentDTO.setDepartmentUserDTOList(departmentUserDtoList);
					}
				}
				catch (BaseException baseException) {
					logger.error("===========baseException:", baseException);
				}
			});
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalDepartmentDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalDepartmentDTO> dtoList = findList(map);
		Integer totalRecord = portalDepartmentMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalDepartmentDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public PortalDepartmentDTO findEntityByName(Map paramMap) throws BaseException {
		List<PortalDepartmentDO> list = portalDepartmentMapper.findPortalDepartmentList(paramMap);
		if (CollectionUtils.isEmpty(list)) {
			throw new BaseException("select.department.not_exist", MapUtils.getString(paramMap, "departmentName"));
		}
		if (list.size() > 1) {
			ThreadI18NMessage threadI18NMessage;
			String i18nMessage;
			threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
			i18nMessage = threadI18NMessage.getMessage("select.department.no_the_only");
			logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
			throw new BaseException("select.department.no_the_only", MapUtils.getString(paramMap, "departmentName"));
		}
		PortalDepartmentDTO portalDepartmentDTO = new PortalDepartmentDTO();
		BeanUtils.copyProperties(list.get(0), portalDepartmentDTO);
		return portalDepartmentDTO;
	}
}
