package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalDepartmentDTO;

import java.util.List;
import java.util.Map;

public interface PortalDepartmentService {

	/***
	 * 增加实体
	 * @param portalDepartmentDto
	 * @return
	 * @throws Exception
	 */
	PortalDepartmentDTO addEntity(PortalDepartmentDTO portalDepartmentDto) throws BaseException;

	/***
	 * 删除实体
	 * @param departmentId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long departmentId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalDepartmentDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalDepartmentDTO portalDepartmentDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  departmentId
	 * @return
	 * @throws Exception
	 */
	PortalDepartmentDTO findEntity(Long departmentId) throws BaseException;

	/***
	 * 查询List
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<PortalDepartmentDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalDepartmentDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 查询实体
	 * @param  map
	 * @return
	 * @throws Exception
	 */
	PortalDepartmentDTO findEntityByName(Map map) throws BaseException;

}
