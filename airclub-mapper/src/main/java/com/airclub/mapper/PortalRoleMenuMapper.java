package com.airclub.mapper;

import com.airclub.domain.PortalMenuDO;
import com.airclub.domain.PortalRoleMenuDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface PortalRoleMenuMapper extends BaseMapper<PortalRoleMenuDO> {

    /***
     * 重复检验
     * @param portalRoleMenuDO
     * @return
     */
    int checkRepeat(PortalRoleMenuDO portalRoleMenuDO);
    /***
     *
     * @param portalRoleMenuDO
     * @return
     */
    int add(PortalRoleMenuDO portalRoleMenuDO);

    /**
     * 删除指定角色下的具体菜单
     * @param portalRoleMenuDO
     * @return
     */
    int deleteRoleMenu(PortalRoleMenuDO portalRoleMenuDO);

    /***
     * 给角色批量新增菜单
     * @param portalRoleMenuDOList
     * @return
     */
    int batchAddMenuForRole(@Param("portalRoleMenuDOList") List<PortalRoleMenuDO> portalRoleMenuDOList);

    /***
     * 查询角色菜单
     * @param portalMenuDO
     * @return
     */
    List<PortalMenuDO> getPortalMenuListByRoleId(Map portalMenuDO);


    /***
     * 查询有子菜单的目录
     * @param qryConditionsMap
     * @return
     */
    List<Long> getHaveSonMenuForMenuId(Map qryConditionsMap);
}
