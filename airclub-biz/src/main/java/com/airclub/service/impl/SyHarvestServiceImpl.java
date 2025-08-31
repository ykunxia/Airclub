package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.model.*;
import com.airclub.domain.SyHarvestDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyHarvestMapper;
import com.airclub.service.*;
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
import java.util.stream.Collectors;

@Service("syHarvestService")
public class SyHarvestServiceImpl implements SyHarvestService {

	private Logger logger = LoggerFactory.getLogger(SyHarvestServiceImpl.class);

	@Autowired
	private SyHarvestMapper syHarvestMapper;
	@Autowired
	PortalUserService portalUserService;
	@Autowired
	SyHarvestDiscussService syHarvestDiscussService;

	@Autowired
	private SyPointConfigService syPointConfigService;

	@Autowired
	SequenceService sequenceService;
	@Autowired
	private CrStaffService crStaffService;

	@Autowired
	private SyPointRecordService syPointRecordService;

	@Autowired
	private CrStaffMapper crStaffMapper;

	@Autowired
	private PortalMessageRemindService portalMessageRemindService;

	@Override
	public SyHarvestDTO addEntity(SyHarvestDTO syHarvestDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syHarvestDto));
		SyHarvestDO syHarvestDo = new SyHarvestDO();
		BeanUtils.copyProperties(syHarvestDto, syHarvestDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syHarvestDo.setUserId(loginUserDTO.getUserId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		syHarvestDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syHarvestMapper.checkRepeat(syHarvestDo);
		syHarvestDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long harvestId = sequenceService.getSequenceId("SY_HARVEST.HARVEST_ID_SEQ");
		syHarvestDo.setHarvestId(harvestId);
		syHarvestDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		//syHarvestDo.setHarvestState("0AA");
		syHarvestDo.setVersion(0L);
		record = syHarvestMapper.add(syHarvestDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syHarvestDo, syHarvestDto);
		// 添加积分记录
		addPoint(syHarvestDto);
		return syHarvestDto;
	}
	public void addPoint(SyHarvestDTO syHarvestDto) throws BaseException {
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syHarvestDto.getUserId());
		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syHarvestDto.getTenantId());
			map.put("pointClassId", 4L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				// 添加员工
				crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
				crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
				if (null == crStaffDTO) {
					throw new BaseException("add.staff.fail");
				}

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syHarvestDto.getTenantId());
				syPointRecordDTO.setRecordFkId(syHarvestDto.getHarvestId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}
				// user表添加staffId
				userDTO.setStaffId(crStaffDTO.getStaffId());
				portalUserService.updatePortalUser(userDTO);
			}
		}
		else {
			CrStaffDO crStaffDO = new CrStaffDO();
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syHarvestDto.getTenantId());
			map.put("pointClassId", 4L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syHarvestDto.getTenantId());
				syPointRecordDTO.setRecordFkId(syHarvestDto.getHarvestId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}

				// 修改积分总数
				crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
				Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
				if (updateRecord != 1) {
					throw new BaseException("modify.fail");
				}
			}

		}
	}

	public void deletePoint(SyHarvestDTO syHarvestDTO) throws BaseException {
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syHarvestDTO.getUserId());
		// 判断是否有员工信息
		CrStaffDO crStaffDO = new CrStaffDO();
		if (null != userDTO.getStaffId()) {
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 查询对应日报的积分记录
			Map map = new HashMap();
			map.put("tenantId",syHarvestDTO.getTenantId());
			map.put("staffId", crStaffDTO.getStaffId());
			map.put("pointClassId", 4L);
			map.put("recordFkId", syHarvestDTO.getHarvestId());
			List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
			if(CollectionUtils.isNotEmpty(syPointRecordDTOList) && syPointRecordDTOList.size()==1){
				SyPointRecordDTO syPointRecordDTO = syPointRecordDTOList.get(0);

				Boolean del = syPointRecordService.deleteEntity(syPointRecordDTO.getRecordId());
				if (!del) {
					throw new BaseException("delete.point.record.fail");
				}

				// 修改积分总数
				crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() - syPointRecordDTO.getPointValue());
				Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
				if (updateRecord != 1) {
					throw new BaseException("modify.fail");
				}
			}
		}

	}

	@Override
	public boolean deleteEntity(Long harvestId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(harvestId));
		SyHarvestDO syHarvestDo = new SyHarvestDO();
		syHarvestDo.setHarvestId(harvestId);
		syHarvestDo = syHarvestMapper.findEntity(syHarvestDo);
		if (null == syHarvestDo) {
			throw new BaseException("not.found");
		}
		SyHarvestDTO syHarvestDTO = new SyHarvestDTO();
		BeanUtils.copyProperties(syHarvestDo, syHarvestDTO);
		deletePoint(syHarvestDTO);
		return syHarvestMapper.delEntity(harvestId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyHarvestDTO syHarvestDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syHarvestDto));
		SyHarvestDO syHarvestDo = new SyHarvestDO();
		syHarvestDo.setHarvestId(syHarvestDto.getHarvestId());
		syHarvestDo = syHarvestMapper.findEntity(syHarvestDo);
		if (null == syHarvestDo) {
			return null;
		}
		syHarvestDo = new SyHarvestDO();
		BeanUtils.copyProperties(syHarvestDto, syHarvestDo);
		return syHarvestMapper.update(syHarvestDo);
	}

	@Override
	public Integer updateEntityScore(SyHarvestDTO syHarvestDto) throws BaseException {
		logger.info("updateEntityScore");

		syHarvestDto.setScoreTime(ACDateUtils.getInstance().getCurrentDate());
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syHarvestDto.setScoreOperator(loginUserDTO.getUserName());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		SyHarvestDO oldSyHarvestDo = new SyHarvestDO();
		oldSyHarvestDo.setHarvestId(syHarvestDto.getHarvestId());
		oldSyHarvestDo = syHarvestMapper.findEntity(oldSyHarvestDo);
		if (null == oldSyHarvestDo) {
			return null;
		}
		SyHarvestDO syHarvestDo = new SyHarvestDO();
		BeanUtils.copyProperties(syHarvestDto, syHarvestDo);
		Integer updateRecord = syHarvestMapper.update(syHarvestDo);
		if (1 == syHarvestDo.getScore()) {
			PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
			portalMessageRemindDTO.setMessageFkType("E");
			portalMessageRemindDTO.setMessageFkId(syHarvestDo.getHarvestId());
			portalMessageRemindDTO.setMessageFlag("0");
			portalMessageRemindDTO.setMessageToUserId(oldSyHarvestDo.getUserId());
			portalMessageRemindDTO.setTenantId(syHarvestDo.getTenantId());
			portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
			if (null == portalMessageRemindDTO) {
				throw new BaseException("add.message.remind.fail");
			}
		}
		if (0 == syHarvestDo.getScore()) {
			Map map = new HashMap();
			map.put("tenantId", oldSyHarvestDo.getTenantId());
			map.put("messageFkType", "E");
			map.put("messageFkId", syHarvestDo.getHarvestId());
			List<PortalMessageRemindDTO> portalMessageRemindDTOList = portalMessageRemindService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(portalMessageRemindDTOList) && portalMessageRemindDTOList.size() == 1) {
				Boolean delRecord = portalMessageRemindService.deleteEntity(portalMessageRemindDTOList.get(0).getMessageId());
				if (!delRecord) {
					throw new BaseException("delete.message.remind.fail");
				}
			}
			else{
				throw new BaseException("search.message.remind.fail");
			}

		}
		return updateRecord;
	}

	@Override
	public SyHarvestDTO findEntity(Long harvestId) throws BaseException {
		logger.info("findEntity");
		SyHarvestDO syHarvestDo = new SyHarvestDO();
		syHarvestDo.setHarvestId(harvestId);
		syHarvestDo = syHarvestMapper.findEntity(syHarvestDo);
		if (null == syHarvestDo) {
			return null;
		}
		SyHarvestDTO syHarvestDto = new SyHarvestDTO();
		BeanUtils.copyProperties(syHarvestDo, syHarvestDto);
		return syHarvestDto;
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
	public PageInfo<SyHarvestDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyHarvestDTO> dtoList = new ArrayList<>();
		List<SyHarvestDO> doList = syHarvestMapper.findSyHarvestList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyHarvestDTO.class);
		}
		//获取登陆人的权限
		PortalUserDTO portalUserDTO = getLogonInfo();
		Map discussListMap = new HashMap();
		discussListMap.put("tenantId", portalUserDTO.getTenantId());
		List<SyHarvestDiscussDTO> syHarvestDiscussDTOList = syHarvestDiscussService.findList(discussListMap);
		if (CollectionUtils.isNotEmpty(dtoList)) {
			for (SyHarvestDTO dto : dtoList) {
				List<SyHarvestDiscussDTO> harvestDiscussDTOList = new ArrayList<>();
				harvestDiscussDTOList = syHarvestDiscussDTOList.stream().filter(obj -> null != obj.getHarvestId() && obj.getHarvestId().equals(dto.getHarvestId())).collect(Collectors.toList());
				dto.setMessageNum(Long.valueOf(harvestDiscussDTOList.size()));
			}
		}
		Integer totalRecord = syHarvestMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyHarvestDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
