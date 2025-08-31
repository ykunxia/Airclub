package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyDailyAuditTaskDO;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.mapper.SyDailyAuditTaskMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("syDailyAuditTaskService")
public class SyDailyAuditTaskServiceImpl implements SyDailyAuditTaskService {

	private Logger logger = LoggerFactory.getLogger(SyDailyAuditTaskServiceImpl.class);

	@Autowired
	private SyDailyAuditTaskMapper syDailyAuditTaskMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalUserService portalUserService;

	@Autowired
	SyDailyService syDailyService;

	@Autowired
	private SyPointConfigService syPointConfigService;

	@Autowired
	private SyPointRecordService syPointRecordService;

	@Autowired
	private CrStaffMapper crStaffMapper;

	@Autowired
	private CrStaffService crStaffService;

	@Override
	public SyDailyAuditTaskDTO addEntity(SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syDailyAuditTaskDto));
		SyDailyAuditTaskDO syDailyAuditTaskDo = new SyDailyAuditTaskDO();
		BeanUtils.copyProperties(syDailyAuditTaskDto, syDailyAuditTaskDo);
		syDailyAuditTaskDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syDailyAuditTaskMapper.checkRepeat(syDailyAuditTaskDo);
		syDailyAuditTaskDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long taskId = sequenceService.getSequenceId("SY_DAILY_AUDIT_TASK.TASK_ID_SEQ");
		syDailyAuditTaskDo.setTaskId(taskId);
		syDailyAuditTaskDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syDailyAuditTaskDo.setTaskState("0AA");
		syDailyAuditTaskDo.setVersion(0L);
		record = syDailyAuditTaskMapper.add(syDailyAuditTaskDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syDailyAuditTaskDo, syDailyAuditTaskDto);
		return syDailyAuditTaskDto;
	}

	public void addPoint(SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException {
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById( syDailyAuditTaskDto.getUserId());
		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据审核对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syDailyAuditTaskDto.getSyDailyDTO().getTenantId());
			map.put("pointClassId", 2L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if(CollectionUtils.isNotEmpty(syPointConfigDTOList)){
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
				syPointRecordDTO.setTenantId(syDailyAuditTaskDto.getSyDailyDTO().getTenantId());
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
			map.put("tenantId", syDailyAuditTaskDto.getUserId());
			map.put("pointClassId", 2L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyAuditTaskDto.getSyDailyDTO().getTenantId());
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


	@Override
	public boolean deleteEntity(Long taskId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(taskId));
		SyDailyAuditTaskDO syDailyAuditTaskDo = new SyDailyAuditTaskDO();
		syDailyAuditTaskDo.setTaskId(taskId);
		syDailyAuditTaskDo = syDailyAuditTaskMapper.findEntity(syDailyAuditTaskDo);
		if (null == syDailyAuditTaskDo) {
			throw new BaseException("not.found");
		}
		return syDailyAuditTaskMapper.delEntity(taskId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syDailyAuditTaskDto));
		SyDailyAuditTaskDO syDailyAuditTaskDo = new SyDailyAuditTaskDO();
		BeanUtils.copyProperties(syDailyAuditTaskDto, syDailyAuditTaskDo);
		return syDailyAuditTaskMapper.update(syDailyAuditTaskDo);
	}

	@Override
	public SyDailyAuditTaskDTO findEntity(Long taskId) throws BaseException {
		logger.info("findEntity");
		SyDailyAuditTaskDO syDailyAuditTaskDo = new SyDailyAuditTaskDO();
		syDailyAuditTaskDo.setTaskId(taskId);
		syDailyAuditTaskDo = syDailyAuditTaskMapper.findEntity(syDailyAuditTaskDo);
		if (null == syDailyAuditTaskDo) {
			return null;
		}
		SyDailyAuditTaskDTO syDailyAuditTaskDto = new SyDailyAuditTaskDTO();
		BeanUtils.copyProperties(syDailyAuditTaskDo, syDailyAuditTaskDto);
		syDailyAuditTaskDto.setSyDailyDTO(syDailyService.findEntity(syDailyAuditTaskDto.getDailyId()));
		return syDailyAuditTaskDto;
	}

	@Override
	public PageInfo<SyDailyAuditTaskDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList=====map:{}", map);
		List<SyDailyAuditTaskDTO> dtoList = new ArrayList<>();
		List<SyDailyAuditTaskDO> doList = syDailyAuditTaskMapper.findSyDailyAuditTaskList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyDailyAuditTaskDTO.class);
		}
		for (SyDailyAuditTaskDTO dto : dtoList) {
			dto.setSyDailyDTO(syDailyService.findEntity(dto.getDailyId()));
		}
		Integer totalRecord = syDailyAuditTaskMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyDailyAuditTaskDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public List<SyDailyAuditTaskDTO> getList(Map map) throws BaseException {
		List<SyDailyAuditTaskDTO> dtoList = new ArrayList<>();
		List<SyDailyAuditTaskDO> doList = syDailyAuditTaskMapper.findSyDailyAuditTaskList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyDailyAuditTaskDTO.class);
		}
		return dtoList;
	}
}
