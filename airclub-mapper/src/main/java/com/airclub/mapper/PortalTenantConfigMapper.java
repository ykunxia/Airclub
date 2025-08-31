package com.airclub.mapper;

import com.airclub.domain.PortalTenantConfigDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface PortalTenantConfigMapper extends BaseMapper<PortalTenantConfigDO> {
    /***
     * 新增
     * @param portalTenantConfigDO
     * @return
     */
    Integer add(PortalTenantConfigDO portalTenantConfigDO);

    /***
     * 判断是否有重复
     * @param portalTenantConfigDO
     * @return
     */
    Integer checkRepeat(PortalTenantConfigDO portalTenantConfigDO);

    /***
     * 删除
     * @param portalTenantConfigDO
     * @return
     */
    Integer delEntity(PortalTenantConfigDO portalTenantConfigDO);

    /***
     * 更新
     * @param portalTenantConfigDO
     * @return
     */
    Integer update(PortalTenantConfigDO portalTenantConfigDO);

    /***
     * 查询单条
     * @param portalTenantConfigDO
     * @return
     */
    PortalTenantConfigDO findEntity(PortalTenantConfigDO portalTenantConfigDO);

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
    List<PortalTenantConfigDO> findPortalTenantConfigList (Map map);
}
