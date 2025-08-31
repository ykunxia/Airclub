package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalEquipmentDTO;
import java.util.Map;

public interface PortalEquipmentService {

	/***
	 * 增加实体
	 * @param portalEquipmentDto
	 * @return
	 * @throws Exception
	 */
	PortalEquipmentDTO addEntity(PortalEquipmentDTO portalEquipmentDto) throws BaseException;

	/***
	 * 删除实体
	 * @param equipmentId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long equipmentId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalEquipmentDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalEquipmentDTO portalEquipmentDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  equipmentId
	 * @return
	 * @throws Exception
	 */
	PortalEquipmentDTO findEntity(Long equipmentId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalEquipmentDTO> findEntityList(Map map) throws BaseException;

}
