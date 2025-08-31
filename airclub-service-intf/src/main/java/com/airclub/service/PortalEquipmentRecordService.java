package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalEquipmentRecordDTO;
import java.util.Map;

public interface PortalEquipmentRecordService {

	/***
	 * 增加实体
	 * @param portalEquipmentRecordDto
	 * @return
	 * @throws Exception
	 */
	PortalEquipmentRecordDTO addEntity(PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException;

	/***
	 * 删除实体
	 * @param recordId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long recordId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalEquipmentRecordDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  recordId
	 * @return
	 * @throws Exception
	 */
	PortalEquipmentRecordDTO findEntity(Long recordId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalEquipmentRecordDTO> findEntityList(Map map) throws BaseException;

}
