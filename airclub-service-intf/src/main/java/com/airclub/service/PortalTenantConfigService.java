package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.ParamCodeDTO;
import com.airclub.model.PortalTenantConfigDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface PortalTenantConfigService {

	/***
	 * 增加实体
	 * @param portalTenantConfigDTO
	 * @return
	 * @throws Exception
	 */
	public PortalTenantConfigDTO addEntity(PortalTenantConfigDTO portalTenantConfigDTO) throws BaseException;

	/***
	 * 删除实体
	 * @param portalTenantConfigDTO
	 * @return
	 * @throws Exception
	 */
	public boolean deleteEntity(PortalTenantConfigDTO portalTenantConfigDTO) throws BaseException;

	/***
	 * 修改实体
	 * @param portalTenantConfigDTO
	 * @return
	 * @throws Exception
	 */
	public Integer updateEntity(PortalTenantConfigDTO portalTenantConfigDTO) throws BaseException;

	/***
	 * 查询实体
	 * @param  portalTenantConfigDTO
	 * @return
	 * @throws Exception
	 */
	public PortalTenantConfigDTO findEntity(PortalTenantConfigDTO portalTenantConfigDTO) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public PageInfo<PortalTenantConfigDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public List<PortalTenantConfigDTO> getEntityList(Map map) throws BaseException;

	List<ParamCodeDTO> findParamCodeList(Map map) throws BaseException;

	ParamCodeDTO findParamCodeByName(Map map) throws BaseException;

}
