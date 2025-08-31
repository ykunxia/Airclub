package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.EquipmentStateEnum;
import com.airclub.model.PortalEquipmentDTO;
import com.airclub.domain.PortalEquipmentDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalEquipmentMapper;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service("portalEquipmentService")
public class PortalEquipmentServiceImpl implements PortalEquipmentService {

	private Logger logger = LoggerFactory.getLogger(PortalEquipmentServiceImpl.class);

	@Autowired
	private PortalEquipmentMapper portalEquipmentMapper;

	@Autowired
	SequenceService sequenceService;
	@Override
	public PortalEquipmentDTO addEntity(PortalEquipmentDTO portalEquipmentDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalEquipmentDto));
		PortalEquipmentDO portalEquipmentDo = new PortalEquipmentDO();
		BeanUtils.copyProperties(portalEquipmentDto, portalEquipmentDo);
		portalEquipmentDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalEquipmentMapper.checkRepeat(portalEquipmentDo);
		portalEquipmentDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long equipmentId = sequenceService.getSequenceId("PORTAL_EQUIPMENT.EQUIPMENT_ID_SEQ");
		portalEquipmentDo.setEquipmentId(equipmentId);
		portalEquipmentDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalEquipmentDo.setVersion(0L);
		portalEquipmentDo.setEquipmentState("0AA");
		if (null == portalEquipmentDo.getEquipmentSort()) {
			portalEquipmentDo.setEquipmentSort(0d);
		}
		if (null == portalEquipmentDo.getEquipmentType()) {
			// 设备类型，默认是M-机器
			portalEquipmentDo.setEquipmentType("M");
		}
		record = portalEquipmentMapper.add(portalEquipmentDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalEquipmentDo, portalEquipmentDto);
		return portalEquipmentDto;
	}

	@Override
	public boolean deleteEntity(Long equipmentId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(equipmentId));
		PortalEquipmentDO portalEquipmentDo = new PortalEquipmentDO();
		portalEquipmentDo.setEquipmentId(equipmentId);
		portalEquipmentDo = portalEquipmentMapper.findEntity(portalEquipmentDo);
		if (null == portalEquipmentDo) {
			throw new BaseException("not.found");
		}
		return portalEquipmentMapper.delEntity(equipmentId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalEquipmentDTO portalEquipmentDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalEquipmentDto));
		PortalEquipmentDO portalEquipmentDo = new PortalEquipmentDO();
		BeanUtils.copyProperties(portalEquipmentDto, portalEquipmentDo);
		return portalEquipmentMapper.update(portalEquipmentDo);
	}

	@Override
	public PortalEquipmentDTO findEntity(Long equipmentId) throws BaseException {
		logger.info("findEntity");
		PortalEquipmentDO portalEquipmentDo = new PortalEquipmentDO();
		portalEquipmentDo.setEquipmentId(equipmentId);
		portalEquipmentDo = portalEquipmentMapper.findEntity(portalEquipmentDo);
		if (null == portalEquipmentDo) {
			return null;
		}
		PortalEquipmentDTO portalEquipmentDto = new PortalEquipmentDTO();
		BeanUtils.copyProperties(portalEquipmentDo, portalEquipmentDto);
		portalEquipmentDto.setEquipmentStateName(EquipmentStateEnum.getName(portalEquipmentDto.getEquipmentState()));
		return portalEquipmentDto;
	}

	@Override
	public PageInfo<PortalEquipmentDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalEquipmentDTO> dtoList = new ArrayList<>();
		List<PortalEquipmentDO> doList = portalEquipmentMapper.findPortalEquipmentList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalEquipmentDTO.class);
		}
		dtoList.stream().forEach(obj -> {
			obj.setEquipmentStateName(EquipmentStateEnum.getName(obj.getEquipmentState()));
		});
		Integer totalRecord = portalEquipmentMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalEquipmentDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
