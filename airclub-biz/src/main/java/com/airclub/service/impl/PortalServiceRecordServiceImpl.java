package com.airclub.service.impl;

import com.airclub.model.PortalServiceRecordDTO;
import com.airclub.domain.PortalServiceRecordDO;
import com.airclub.mapper.PortalServiceRecordMapper;
import com.airclub.service.PortalServiceRecordService;
import com.airclub.service.SequenceService;
import com.airclub.util.ACDateUtils;
import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service("portalServiceRecordService")
public class PortalServiceRecordServiceImpl implements PortalServiceRecordService {

    private Logger logger = LoggerFactory.getLogger(PortalServiceRecordServiceImpl.class);

	@Resource
	private PortalServiceRecordMapper portalServiceRecordMapper;

	@Autowired
	SequenceService sequenceService;

	@Override
	public synchronized PortalServiceRecordDTO addEntity(PortalServiceRecordDTO portalServiceRecordDto) {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalServiceRecordDto));
		PortalServiceRecordDO portalServiceRecordDo = new PortalServiceRecordDO();
		BeanUtils.copyProperties(portalServiceRecordDto, portalServiceRecordDo);
		Long recordId = sequenceService.getSequenceId("PORTAL_SERVICE_RECORD.RECORD_ID_SEQ");
		portalServiceRecordDo.setRecordId(recordId);
		portalServiceRecordDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalServiceRecordDo.setRecordState("A");
		portalServiceRecordMapper.add(portalServiceRecordDo);
		return portalServiceRecordDto;
	}

	@Override
	public PortalServiceRecordDTO batchAddEntity(List<PortalServiceRecordDTO> portalServiceRecordDTOList) {
		return null;
	}
}
