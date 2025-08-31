package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.PortalRoleMenuDTO;

import java.util.List;
import java.util.Map;

public interface PortalRoleService {

    /***
     * 新增角色
     * @param portalRoleDTO
     * @return
     */
    PortalRoleDTO saveRole(PortalRoleDTO portalRoleDTO) throws BaseException;

    /***
     * 删除角色
     * @param roleId
     * @return
     */
    int deleteRole(Long roleId) throws BaseException;

    /***
     * 修改角色
     * @param portalRoleDTO
     * @return
     */
    int modifyRole(PortalRoleDTO portalRoleDTO) throws BaseException;

    /***
     * 查询单条
     * @param roleId
     * @return
     */
    PortalRoleDTO getRoleObj(Long roleId, String menuClass) throws BaseException;

    /***
     * 查单条角色下的菜单标识集合，不分层
     * @param roleId
     * @return
     */
    List<Long> getRoleMenuIdList(Long roleId, String menuClass);

    /***
     * 查询该角色，该菜单下的子菜单
     * @param roleId
     * @param menuParentId
     * @return
     */
    PortalRoleDTO getMenuListByMenuParentId(Long roleId, Long menuParentId, String menuClass);

    /***
     * 查询列表
     * @param roleQueryMap
     * @return
     */
    PageInfo<PortalRoleDTO> getList(Map roleQueryMap) throws BaseException ;

    /***
     *
     * @param roleQueryMap
     * @return
     */
    List<PortalRoleDTO> getRoleList(Map roleQueryMap);

    /***
     * 给角色加菜单
     * @return
     */
    int addRoleMenu(PortalRoleMenuDTO portalRoleMenuDTO);

    int deleteRoleMenu(PortalRoleMenuDTO portalRoleMenuDTO);

    /***
     * 通过Name查找
     * @param paramMap
     * @return
     * @throws BaseException
     */
    PortalRoleDTO findEntityByName(Map paramMap) throws BaseException;
}
