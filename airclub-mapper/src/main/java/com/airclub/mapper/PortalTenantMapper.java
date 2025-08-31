package com.airclub.mapper;

import com.airclub.domain.PortalTenantDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalTenantMapper extends BaseMapper<PortalTenantDO> {
	/***
	* 新增
	* @param portalTenantDO
	* @return
	*/
	Integer add(PortalTenantDO portalTenantDO);

	/***
	* 判断是否有重复
	* @param portalTenantDO
	* @return
	*/
	Integer checkRepeat(PortalTenantDO portalTenantDO);

	/***
	* 删除
	* @param tenantId
	* @return
	*/
	Integer delEntity(@Param("tenantId") Long tenantId);

	/***
	* 更新
	* @param portalTenantDO
	* @return
	*/
	Integer update(PortalTenantDO portalTenantDO);

	/***
	* 查询单条
	* @param portalTenantDO
	* @return
	*/
	PortalTenantDO findEntity(PortalTenantDO portalTenantDO);

	/***
	* 查询总条数
	* @param map
	* @return
	*/
	Integer findCount(Map map);

	/***
	* 查询列表
	* @param map
	* @return
	*/
	List<PortalTenantDO> findPortalTenantList(Map map);
}
