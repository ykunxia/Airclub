package com.airclub.mapper;


import com.airclub.domain.PortalMenuDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PortalMenuMapper extends BaseMapper<PortalMenuDO> {

    /***
     * 判断是否重复
     * @param portalMenuDO
     * @return
     */
    int checkRepeat(PortalMenuDO portalMenuDO);

    /***
     * 更新
     * @param portalMenuDO
     * @return
     */
    Integer updateMenu(PortalMenuDO portalMenuDO);

    /***
     * 批量删除菜单
     * @param menuIdList
     * @return
     */
    Integer batchDeleteMenu(@Param("menuIdList") List<Long> menuIdList);

    /***
     * 查询总条数
     * @param portalMenuDO
     * @return
     */
    Integer getPortalMenuCount(Map portalMenuDO);

    /***
     * 查询列表
     * @param portalMenuDO
     * @return
     */
    List<PortalMenuDO> getPortalMenuList(Map portalMenuDO);

    /***
     * 查询某个菜单下，隔一级下所有菜单
     * 例如传的是一级目录菜单Id，要查该一级目录下对应的三级目录对应的所有菜单
     * @param portalMenuDO
     * @return
     */
    List<PortalMenuDO> getPortalMenuListByTop2MenuId(Map portalMenuDO);
}
