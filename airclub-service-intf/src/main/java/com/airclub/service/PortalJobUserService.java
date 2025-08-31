package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalJobUserDTO;

import java.util.List;
import java.util.Map;

public interface PortalJobUserService {

	/***
	 * 批量处理
	 * @param portalJobUserDto
	 * @return
	 * @throws BaseException
	 */
	PortalJobUserDTO batchAddEntity(PortalJobUserDTO portalJobUserDto) throws BaseException;

	/***
	 * 增加实体
	 * @param portalJobUserDto
	 * @return
	 * @throws Exception
	 */
	PortalJobUserDTO addEntity(PortalJobUserDTO portalJobUserDto) throws BaseException;

	/***
	 * 删除实体
	 * @param jobUserId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long jobUserId) throws BaseException;

	/***
	 * 根据userId，jobId，tenantId来删除
	 * @param portalJobUserDto
	 * @return
	 * @throws BaseException
	 */
	boolean deleteEntity(PortalJobUserDTO portalJobUserDto) throws BaseException;

	/***
	 * 修改实体
	 * @param portalJobUserDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalJobUserDTO portalJobUserDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  jobUserId
	 * @return
	 * @throws Exception
	 */
	PortalJobUserDTO findEntity(Long jobUserId) throws BaseException;

	/***
	 * 查询List
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<PortalJobUserDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalJobUserDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 查询同部门的员工，不包括自己
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<PortalJobUserDTO> findSameDepartmentStaffList(Map map) throws BaseException;

}
