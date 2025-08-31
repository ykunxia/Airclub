package com.airclub.controller;
import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalStaffDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalStaffService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Api(tags = "Interface", description = "/portal/staff")
@Transactional
@RestController
@RequestMapping("/portal/staff")

public class PortalStaffController {
    @Autowired
    public PortalStaffService portalStaffService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalStaffDTO portalStaffDTO) throws BaseException {
        portalStaffDTO = portalStaffService.addEntity(portalStaffDTO);
        if (null == portalStaffDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalStaffDTO);
        }
    }
    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalStaffDTO portalStaffDTO) throws BaseException  {
        boolean delReturnBl = portalStaffService.deleteEntity(portalStaffDTO.getStaffId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalStaffDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalStaffById(@RequestBody PortalStaffDTO portalStaffDTO) throws BaseException {
        portalStaffDTO = portalStaffService.findEntity(portalStaffDTO.getStaffId());
        if (null != portalStaffDTO) {
            return RetResponse.makeOKRsp(portalStaffDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalStaffDTO portalStaffDTO)  throws BaseException {
        int record = portalStaffService.updateEntity(portalStaffDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalStaffService.findEntity(portalStaffDTO.getStaffId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalStaffList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalStaffDTO> portalStaffDTOList = portalStaffService.findEntityList(paramsMap);
        if (null != portalStaffDTOList) {
            return RetResponse.makeOKRsp(portalStaffDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("根据名称查单条数据")
    @RequestMapping(value = "getPortalStaffByName", method = RequestMethod.POST)
    public RetResult<PortalStaffDTO> getPortalStaffByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PortalStaffDTO portalStaffDTO = portalStaffService.findEntityByName(paramsMap);
        if (null != portalStaffDTO) {
            return RetResponse.makeOKRsp(portalStaffDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }


}
