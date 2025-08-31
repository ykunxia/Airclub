package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalSmsRecordDTO;
import com.airclub.domain.PortalSmsRecordDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalSmsRecordMapper;
import com.airclub.service.PortalSmsRecordService;
import com.airclub.service.SequenceService;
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
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service("portalSmsRecordService")
public class PortalSmsRecordServiceImpl implements PortalSmsRecordService {

    private Logger logger = LoggerFactory.getLogger(PortalSmsRecordServiceImpl.class);

	@Autowired
	private PortalSmsRecordMapper portalSmsRecordMapper;

	@Autowired
	SequenceService sequenceService;

	@Override
	@Transactional
	public PortalSmsRecordDTO addEntity(PortalSmsRecordDTO portalSmsRecordDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalSmsRecordDto));
		PortalSmsRecordDO portalSmsRecordDo = new PortalSmsRecordDO();
		BeanUtils.copyProperties(portalSmsRecordDto, portalSmsRecordDo);
		portalSmsRecordDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalSmsRecordMapper.checkRepeat(portalSmsRecordDo);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long recordId = sequenceService.getSequenceId("PORTAL_SMS_RECORD.RECORD_ID_SEQ");
		portalSmsRecordDo.setRecordId(recordId);
		portalSmsRecordDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		if (null != portalSmsRecordDto.getDuration()) {
			Date gmtExpDate = ACDateUtils.getInstance().getNextSecond(portalSmsRecordDto.getDuration().intValue());
			portalSmsRecordDo.setGmtExpDate(gmtExpDate);
		}
		record = portalSmsRecordMapper.add(portalSmsRecordDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalSmsRecordDo, portalSmsRecordDto);
		return portalSmsRecordDto;
	}

	@Override
	public boolean deleteEntity(Long recordId) throws BaseException {
		logger.info("deleteEntity");
		PortalSmsRecordDO portalSmsRecordDo = new PortalSmsRecordDO();
		portalSmsRecordDo.setRecordId(recordId);
		portalSmsRecordDo = portalSmsRecordMapper.findEntity(portalSmsRecordDo);
		if (null == portalSmsRecordDo) {
			throw new BaseException("not.found");
		}
		return portalSmsRecordMapper.delEntity(recordId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalSmsRecordDTO portalSmsRecordDto) throws BaseException {
		logger.info("updateEntity");
		PortalSmsRecordDO portalSmsRecordDo = new PortalSmsRecordDO();
		BeanUtils.copyProperties(portalSmsRecordDto, portalSmsRecordDo);
		return portalSmsRecordMapper.update(portalSmsRecordDo);
	}

	@Override
	public PortalSmsRecordDTO findEntity(Long recordId) throws BaseException {
		logger.info("findEntity");
		PortalSmsRecordDO portalSmsRecordDo = new PortalSmsRecordDO();
		portalSmsRecordDo.setRecordId(recordId);
		portalSmsRecordDo = portalSmsRecordMapper.findEntity(portalSmsRecordDo);
		if (null == portalSmsRecordDo) {
			return null;
		}
		PortalSmsRecordDTO portalSmsRecordDto = new PortalSmsRecordDTO();
		BeanUtils.copyProperties(portalSmsRecordDo, portalSmsRecordDto);
		return portalSmsRecordDto;
	}

	@Override
	public boolean checkSmsIsOrNotDuration(Map map)throws BaseException {
		if (StringUtils.isBlank(MapUtils.getString(map, "accNbr"))) {
			throw new BaseException("non-empty.validate.fail", "accNbr");
		}
		if (StringUtils.isBlank(MapUtils.getString(map, "smsParam"))) {
			throw new BaseException("non-empty.validate.fail", "smsParam");
		}
		if (StringUtils.isBlank(MapUtils.getString(map, "moduleCode"))) {
			throw new BaseException("non-empty.validate.fail", "moduleCode");
		}
		map.put("nowTime", ACDateUtils.getInstance().getCurrentDate());
		List<PortalSmsRecordDO> doList = portalSmsRecordMapper.findPortalSmsRecordList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			return true;
		}
		return false;
	}

	@Override
	public PageInfo<PortalSmsRecordDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalSmsRecordDTO> dtoList = new ArrayList<>();
		List<PortalSmsRecordDO> doList = portalSmsRecordMapper.findPortalSmsRecordList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalSmsRecordDTO.class);
		}
		Integer totalRecord = portalSmsRecordMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalSmsRecordDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
