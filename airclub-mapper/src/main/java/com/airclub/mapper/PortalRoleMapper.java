package com.airclub.mapper;

import com.airclub.domain.PortalRoleDO;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface PortalRoleMapper extends BaseMapper<PortalRoleDO> {

    /***
     * 更新
     * @param portalRoleDO
     * @return
     */
    Integer update(PortalRoleDO portalRoleDO);

    /***
     * 判断是否有重复
     * @param portalRoleDO
     * @return
     */
    Integer checkRepeat(PortalRoleDO portalRoleDO);

    /***
     * 查询总条数
     * @param portalRoleDO
     * @return
     */
    Integer getPortalRoleCount(Map portalRoleDO);

    /***
     * 查询列表
     * @param portalRoleDO
     * @return
     */
    List<PortalRoleDO> getPortalRoleList(Map portalRoleDO);
}
