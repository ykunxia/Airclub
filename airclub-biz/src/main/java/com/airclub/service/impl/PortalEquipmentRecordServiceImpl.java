package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.EquipmentStateEnum;
import com.airclub.model.PortalEquipmentDTO;
import com.airclub.model.PortalEquipmentRecordDTO;
import com.airclub.domain.PortalEquipmentRecordDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalEquipmentRecordMapper;
import com.airclub.service.PortalEquipmentRecordService;
import com.airclub.service.PortalEquipmentService;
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
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("portalEquipmentRecordService")
public class PortalEquipmentRecordServiceImpl implements PortalEquipmentRecordService {

	private Logger logger = LoggerFactory.getLogger(PortalEquipmentRecordServiceImpl.class);

	@Autowired
	private PortalEquipmentRecordMapper portalEquipmentRecordMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalEquipmentService portalEquipmentService;

	@Override
	@Transactional
	public PortalEquipmentRecordDTO addEntity(PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalEquipmentRecordDto));
		PortalEquipmentRecordDO portalEquipmentRecordDo = new PortalEquipmentRecordDO();
		BeanUtils.copyProperties(portalEquipmentRecordDto, portalEquipmentRecordDo);
		portalEquipmentRecordDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalEquipmentRecordMapper.checkRepeat(portalEquipmentRecordDo);
		portalEquipmentRecordDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long recordId = sequenceService.getSequenceId("PORTAL_EQUIPMENT_RECORD.RECORD_ID_SEQ");
		portalEquipmentRecordDo.setRecordId(recordId);
		portalEquipmentRecordDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalEquipmentRecordDo.setVersion(0L);
		record = portalEquipmentRecordMapper.add(portalEquipmentRecordDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalEquipmentRecordDo, portalEquipmentRecordDto);
		PortalEquipmentDTO portalEquipmentDto = new PortalEquipmentDTO();
		portalEquipmentDto.setEquipmentId(portalEquipmentRecordDto.getEquipmentId());
		portalEquipmentDto.setEquipmentState(portalEquipmentRecordDto.getEquipmentState());
		record = portalEquipmentService.updateEntity(portalEquipmentDto);
		if (record <= 0) {
			throw new BaseException("save.fail");
		}
		return portalEquipmentRecordDto;
	}

	@Override
	public boolean deleteEntity(Long recordId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(recordId));
		PortalEquipmentRecordDO portalEquipmentRecordDo = new PortalEquipmentRecordDO();
		portalEquipmentRecordDo.setRecordId(recordId);
		portalEquipmentRecordDo = portalEquipmentRecordMapper.findEntity(portalEquipmentRecordDo);
		if (null == portalEquipmentRecordDo) {
			throw new BaseException("not.found");
		}
		int record = portalEquipmentRecordMapper.delEntity(recordId);
		if (record != 1) {
			throw new BaseException("delete.fail");
		}
		return record == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalEquipmentRecordDto));
		PortalEquipmentRecordDO portalEquipmentRecordDo = new PortalEquipmentRecordDO();
		portalEquipmentRecordDo.setRecordId(portalEquipmentRecordDto.getRecordId());
		portalEquipmentRecordDo = portalEquipmentRecordMapper.findEntity(portalEquipmentRecordDo);
		if (null == portalEquipmentRecordDo) {
			throw new BaseException("not.found");
		}
		PortalEquipmentRecordDO updateDO = new PortalEquipmentRecordDO();
		BeanUtils.copyProperties(portalEquipmentRecordDto, updateDO);
		int record = portalEquipmentRecordMapper.update(updateDO);
		// 只有修改成功了，且传进来的状态值和传进来的不一样，再去更新设备表的状态值
		if (record > 0 && !portalEquipmentRecordDo.getEquipmentState().equals(updateDO.getEquipmentState())) {
			PortalEquipmentDTO portalEquipmentDto = new PortalEquipmentDTO();
			portalEquipmentDto.setEquipmentId(portalEquipmentRecordDo.getEquipmentId());
			portalEquipmentDto.setEquipmentState(portalEquipmentRecordDto.getEquipmentState());
			record = portalEquipmentService.updateEntity(portalEquipmentDto);
			if (record <= 0) {
				throw new BaseException("save.fail");
			}
		}
		return record;
	}

	@Override
	public PortalEquipmentRecordDTO findEntity(Long recordId) throws BaseException {
		logger.info("findEntity");
		PortalEquipmentRecordDO portalEquipmentRecordDo = new PortalEquipmentRecordDO();
		portalEquipmentRecordDo.setRecordId(recordId);
		portalEquipmentRecordDo = portalEquipmentRecordMapper.findEntity(portalEquipmentRecordDo);
		if (null == portalEquipmentRecordDo) {
			return null;
		}
		PortalEquipmentRecordDTO portalEquipmentRecordDto = new PortalEquipmentRecordDTO();
		BeanUtils.copyProperties(portalEquipmentRecordDo, portalEquipmentRecordDto);
		portalEquipmentRecordDto.setEquipmentStateName(EquipmentStateEnum.getName(portalEquipmentRecordDto.getEquipmentState()));
		return portalEquipmentRecordDto;
	}

	@Override
	public PageInfo<PortalEquipmentRecordDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalEquipmentRecordDTO> dtoList = new ArrayList<>();
		List<PortalEquipmentRecordDO> doList = portalEquipmentRecordMapper.findPortalEquipmentRecordList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalEquipmentRecordDTO.class);
		}
		dtoList.stream().forEach(obj -> {
			obj.setEquipmentStateName(EquipmentStateEnum.getName(obj.getEquipmentState()));
		});
		Integer totalRecord = portalEquipmentRecordMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalEquipmentRecordDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
