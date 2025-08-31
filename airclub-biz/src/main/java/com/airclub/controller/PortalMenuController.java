package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalMenuDTO;
import com.airclub.service.PortalMenuService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Api(tags = "Menu Interface", description = "/menu")
@RestController
@RequestMapping("/menu")
public class PortalMenuController {

    @Autowired
    PortalMenuService portalMenuService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加菜单")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalMenuDTO portalMenuDTO) {
        if (portalMenuService.checkRepeat(portalMenuDTO)) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("portal.menu.repeat"));
        }
        portalMenuDTO = portalMenuService.addMenu(portalMenuDTO);
        if (null == portalMenuDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalMenuDTO);
        }
    }

    @ApiOperation("删除菜单")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalMenuDTO portalMenuDTO) {
        int record = portalMenuService.deleteMenu(portalMenuDTO.getMenuId());
        if (record == 1) {
            return RetResponse.makeOKRsp(portalMenuDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
    }

    @ApiOperation("批量删除菜单")
    @RequestMapping(value = "batch_delete", method = RequestMethod.DELETE)
    public RetResult batchDelete(@RequestBody List<Long> mendIdList) {
        if (null == mendIdList || mendIdList.isEmpty()) {
            return RetResponse.makeErrRsp("mendIdList");
        }
        Long[] menuIds = mendIdList.toArray(new Long[mendIdList.size()]);
        int record = portalMenuService.batchDeleteMenu(menuIds);
        return RetResponse.makeOKRsp(record);
    }

    @ApiOperation("查单条菜单")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getMenuById(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long menuId = MapUtils.getLong(paramsMap, "menuId");
        PortalMenuDTO portalMenuDTO = portalMenuService.getMenuObj(menuId);
        if (null != portalMenuDTO) {
            return RetResponse.makeOKRsp(portalMenuDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改菜单")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalMenuDTO portalMenuDTO) {
        int record = portalMenuService.modifyMenu(portalMenuDTO);
        if (record > 0) {
            return RetResponse.makeOKRsp(record);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
    }

    @ApiOperation("查菜单列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getMenuList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        // 默认从根目录查询
        Long menuParentId = MapUtils.getLong(paramsMap, "menuParentId", 0L);
        paramsMap.put("menuParentId", menuParentId);
        paramsMap.put("isRecursive", true);
        paramsMap.remove("pageSize");
        paramsMap.remove("offset");
        List<PortalMenuDTO> portalMenuList = portalMenuService.getMenuList(paramsMap);
        if (null != portalMenuList) {
            return RetResponse.makeOKRsp(portalMenuList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("null.point.exception"));
        }
    }

    @ApiOperation("查隔级查菜单列表")
    @RequestMapping(value = "menu_list_by_top_2_menu_id", method = RequestMethod.POST)
    public RetResult getPortalMenuListByTop2MenuId(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<PortalMenuDTO> portalMenuList = portalMenuService.getPortalMenuListByTop2MenuId(paramsMap);
        if (CollectionUtils.isNotEmpty(portalMenuList)) {
            return RetResponse.makeOKRsp(portalMenuList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("null.point.exception"));
        }
    }
}
