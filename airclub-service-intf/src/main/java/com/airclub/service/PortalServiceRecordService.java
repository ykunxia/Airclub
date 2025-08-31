package com.airclub.service;

import com.airclub.model.PortalServiceRecordDTO;

import java.util.List;

public interface PortalServiceRecordService {

	/***
	 * 增加实体
	 * @param portalServiceRecordDto
	 * @return
	 * @throws Exception
	 */
	PortalServiceRecordDTO addEntity(PortalServiceRecordDTO portalServiceRecordDto);

	PortalServiceRecordDTO batchAddEntity(List<PortalServiceRecordDTO> portalServiceRecordDTOList);
}
