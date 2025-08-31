package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.PortalRoleMenuDTO;
import com.airclub.service.PortalRoleService;
import com.airclub.service.PortalUserService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Api(tags = "Role Interface", description = "/role")
@RestController
@RequestMapping("/role")
@Transactional
public class PortalRoleController {
    Logger logger = LoggerFactory.getLogger(PortalRoleController.class);

    @Autowired
    PortalRoleService portalRoleService;

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("角色添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalRoleDTO portalRoleDTO) throws BaseException {
        portalRoleDTO = portalRoleService.saveRole(portalRoleDTO);
        if (null == portalRoleDTO) {
            return RetResponse.makeErrRsp("fail");
        }
        else {
            return RetResponse.makeOKRsp(portalRoleDTO);
        }
    }

    @ApiOperation("删除添加")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalRoleDTO portalRoleDTO) throws BaseException {
        int record = portalRoleService.deleteRole(portalRoleDTO.getRoleId());
        if (record == 1) {
            return RetResponse.makeOKRsp(portalRoleDTO);
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("查单条角色")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getRoleById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long roleId = MapUtils.getLong(paramsMap, "roleId");
        String menuClass = MapUtils.getString(paramsMap, "menuClass");
        PortalRoleDTO portalRoleDTO = portalRoleService.getRoleObj(roleId, menuClass);
        if (null == portalRoleDTO) {
            return RetResponse.makeErrRsp("fail");
        }
        return RetResponse.makeOKRsp(portalRoleDTO);
    }

    @ApiOperation("查单条角色下的菜单标识集合，不分层")
    @RequestMapping(value = "getRoleMenuIdList", method = RequestMethod.POST)
    public RetResult<List<Long>> getRoleMenuIdListById(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long roleId = MapUtils.getLong(paramsMap, "roleId");
        String menuClass = MapUtils.getString(paramsMap, "menuClass");
        List<Long> menuIdList = portalRoleService.getRoleMenuIdList(roleId, menuClass);
        if (null == menuIdList) {
            return RetResponse.makeErrRsp("fail");
        }
        return RetResponse.makeOKRsp(menuIdList);
    }

    @ApiOperation("根据角色Id、菜单Id查子菜单")
    @RequestMapping(value = "getMenuList", method = RequestMethod.POST)
    public RetResult getRoleByIdAndMenuId(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long roleId = MapUtils.getLong(paramsMap, "roleId");
        Long menuId = MapUtils.getLong(paramsMap, "menuId");
        String menuClass = MapUtils.getString(paramsMap, "menuClass");
        PortalRoleDTO portalRoleDTO = portalRoleService.getMenuListByMenuParentId(roleId, menuId, menuClass);
        if (null == portalRoleDTO) {
            return RetResponse.makeErrRsp("fail");
        }
        portalRoleDTO.setMenuParentId(menuId);
        return RetResponse.makeOKRsp(portalRoleDTO);
    }

    @ApiOperation("修改角色")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalRoleDTO portalRoleDTO) throws BaseException {
        int record = portalRoleService.modifyRole(portalRoleDTO);
        if (record > 0) {
            return RetResponse.makeOKRsp(record);
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }


    @ApiOperation("查角色列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getRoleList(HttpServletRequest request) throws BaseException  {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalRoleDTO> portalRoleList = portalRoleService.getList(paramsMap);
        if (null != portalRoleList) {
            return RetResponse.makeOKRsp(portalRoleList);
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("给角色添加菜单")
    @RequestMapping(value = "role_add_menu", method = RequestMethod.POST)
    public RetResult addMenuForRole(@RequestBody PortalRoleMenuDTO portalRoleMenuDTO) {
        logger.info("==addMenuForRole:{}", JSON.toJSONString(portalRoleMenuDTO));
        int record = portalRoleService.addRoleMenu(portalRoleMenuDTO);

        return RetResponse.makeOKRsp(record);
    }

    @ApiOperation("给角色删除菜单")
    @RequestMapping(value = "role_delete_menu", method = RequestMethod.DELETE)
    public RetResult deleteMenuForRole(@RequestBody PortalRoleMenuDTO portalRoleMenuDTO) throws BaseException  {
        logger.info("==deleteMenuForRole:{}", JSON.toJSONString(portalRoleMenuDTO));
        int record = portalRoleService.deleteRoleMenu(portalRoleMenuDTO);
        return RetResponse.makeOKRsp(record);
    }

    @ApiOperation("查角色用户列表")
    @RequestMapping(value = "role_user_list", method = RequestMethod.POST)
    public RetResult getRoleUserList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalUserDTO> portalRoleList = portalUserService.findEntityList(paramsMap);
        if (null != portalRoleList) {
            return RetResponse.makeOKRsp(portalRoleList);
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("查单条角色用户")
    @RequestMapping(value = "get_role_user", method = RequestMethod.POST)
    public RetResult getRoleUserById(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long userId = MapUtils.getLong(paramsMap, "userId");
        PortalUserDTO portalUserDTO = portalUserService.findPortalUserById(userId);
        if (null == portalUserDTO) {
            return RetResponse.makeErrRsp("fail");
        }
        return RetResponse.makeOKRsp(portalUserDTO);
    }

    @ApiOperation("添加角色用户")
    @RequestMapping(value = "role_user_add", method = RequestMethod.POST)
    public RetResult roleUserAdd(@RequestBody PortalUserDTO portalUserDTO) throws BaseException {
        if (StringUtils.isEmpty(portalUserDTO.getUserNbr()) && StringUtils.isNumeric(portalUserDTO.getUserCode())) {
            portalUserDTO.setUserNbr(portalUserDTO.getUserCode());
        }
        Long userId = portalUserService.addPortalUser(portalUserDTO);
        if (null != userId && userId > 0) {
            portalUserDTO = portalUserService.findPortalUserById(userId);
            return RetResponse.makeOKRsp(portalUserDTO);
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("修改角色用户")
    @RequestMapping(value = "role_user_modify", method = RequestMethod.POST)
    public RetResult roleUserModify(@RequestBody PortalUserDTO portalUserDTO) throws BaseException {
        if (StringUtils.isEmpty(portalUserDTO.getUserNbr()) && StringUtils.isNumeric(portalUserDTO.getUserCode())) {
            portalUserDTO.setUserNbr(portalUserDTO.getUserCode());
        }
        Integer record = portalUserService.updatePortalUser(portalUserDTO);
        if (record > 0) {
            return RetResponse.makeOKRsp("success");
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("删除角色用户")
    @RequestMapping(value = "role_user_delete", method = RequestMethod.DELETE)
    public RetResult roleUserDelete(@RequestBody PortalUserDTO portalUserDTO) throws BaseException {
        Long userId = portalUserDTO.getUserId();
        int record = portalUserService.deletePortalUser(userId);
        if (record > 0) {
            return RetResponse.makeOKRsp("success");
        }
        else {
            return RetResponse.makeErrRsp("fail");
        }
    }

    @ApiOperation("根据名称查单条数据")
    @RequestMapping(value = "getRoleByName", method = RequestMethod.POST)
    public RetResult<PortalRoleDTO> getRoleByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PortalRoleDTO portalRoleDTO = portalRoleService.findEntityByName(paramsMap);
        if (null != portalRoleDTO) {
            return RetResponse.makeOKRsp(portalRoleDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }
}
