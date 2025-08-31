package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalTenantDTO;

import java.util.List;
import java.util.Map;

public interface PortalTenantService {

	/***
	 * 增加实体
	 * @param portalTenantDTO
	 * @return
	 * @throws Exception
	 */
	public PortalTenantDTO save(PortalTenantDTO portalTenantDTO) throws BaseException;

	/***
	 * 增加实体
	 * @param portalTenantDTO
	 * @return
	 * @throws Exception
	 */
	public PortalTenantDTO addEntity(PortalTenantDTO portalTenantDTO) throws BaseException;

	/***
	 * 删除实体
	 * @param tenantId
	 * @return
	 * @throws Exception
	 */
	public boolean deleteEntity(Long tenantId) throws BaseException;


	/***
	 * 批量删除
	 * @param tenantIdList
	 * @return
	 * @throws BaseException
	 */
	public boolean deleteEntity(List<Long> tenantIdList) throws BaseException;

	/***
	 * 修改实体
	 * @param portalTenantDTO
	 * @return
	 * @throws Exception
	 */
	public Integer updateEntity(PortalTenantDTO portalTenantDTO) throws BaseException;

	/***
	 * 查询实体
	 * @param  portalTenantDTO
	 * @return
	 * @throws Exception
	 */
	public PortalTenantDTO findEntity(PortalTenantDTO portalTenantDTO) throws BaseException;

	public PortalTenantDTO findEntity(Long tenantId) throws BaseException;

	List<PortalTenantDTO> getEntityList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public PageInfo<PortalTenantDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 注册展示租户列表
	 * @return
	 * @throws BaseException
	 */
	List<PortalTenantDTO> registerShowTenant(Map map) throws BaseException;

	/***
	 * 通过Name查找
	 * @param paramMap
	 * @return
	 * @throws BaseException
	 */
	PortalTenantDTO findEntityByName(Map paramMap) throws BaseException;

}
