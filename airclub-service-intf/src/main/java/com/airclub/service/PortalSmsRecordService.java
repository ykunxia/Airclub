package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalSmsRecordDTO;

import java.util.List;
import java.util.Map;

public interface PortalSmsRecordService {

	/***
	 * 增加实体
	 * @param portalSmsRecordDto
	 * @return
	 * @throws Exception
	 */
	PortalSmsRecordDTO addEntity(PortalSmsRecordDTO portalSmsRecordDto) throws BaseException;

	/***
	 * 删除实体
	 * @param recordId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long recordId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalSmsRecordDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalSmsRecordDTO portalSmsRecordDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  recordId
	 * @return
	 * @throws Exception
	 */
	PortalSmsRecordDTO findEntity(Long recordId) throws BaseException;

	/***
	 * 检查短信验证码是否在有效时间内
	 * @param map
	 * @return
	 */
	boolean checkSmsIsOrNotDuration(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalSmsRecordDTO> findEntityList(Map map) throws BaseException;

}
