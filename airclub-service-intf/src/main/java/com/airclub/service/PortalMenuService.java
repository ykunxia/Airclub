package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalMenuDTO;

import java.util.List;
import java.util.Map;

public interface PortalMenuService {

    /***
     * 判断是否有重复
     * @param portalMenuDTO
     * @return 有重复返回true，没有重复返回false
     */
    boolean checkRepeat(PortalMenuDTO portalMenuDTO);

    /***
     * 菜单新增
     * @param portalMenuDTO
     * @return
     */
    PortalMenuDTO addMenu(PortalMenuDTO portalMenuDTO);

    /***
     * 菜单删除
     * @param menuId
     * @return
     */
    int deleteMenu(Long menuId);

    /***
     * 批量删除菜单
     * @param menuIds
     * @return
     */
    int batchDeleteMenu(Long[] menuIds);

    /***
     * 菜单修改
     * @param portalMenuDTO
     * @return
     */
    int modifyMenu(PortalMenuDTO portalMenuDTO);

    /***
     * 查询单条
     * @param menuId
     * @return
     */
    PortalMenuDTO getMenuObj(Long menuId);

    /***
     * 查询列表
     * @param menuQueryMap
     * @return
     */
    List<PortalMenuDTO> getMenuList(Map menuQueryMap) throws BaseException;

    /***
     * 查询列表
     * @param menuQueryMap
     * @return
     */
    List<PortalMenuDTO> getPortalMenuListByTop2MenuId(Map menuQueryMap) throws BaseException;
}
