package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalAdvertisingDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalAdvertisingService;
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

@Api(tags = "Interface", description = "/portal/advertising")
@Transactional
@RestController
@RequestMapping("/portal/advertising")
public class PortalAdvertisingController {

    @Autowired
    public PortalAdvertisingService portalAdvertisingService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException {
        portalAdvertisingDTO = portalAdvertisingService.addEntity(portalAdvertisingDTO);
        if (null == portalAdvertisingDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalAdvertisingDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException  {
        boolean delReturnBl = portalAdvertisingService.deleteEntity(portalAdvertisingDTO.getAdvertisingId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalAdvertisingDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalAdvertisingById(@RequestBody PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException {
        portalAdvertisingDTO = portalAdvertisingService.findEntity(portalAdvertisingDTO.getAdvertisingId());
        if (null != portalAdvertisingDTO) {
            return RetResponse.makeOKRsp(portalAdvertisingDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalAdvertisingDTO portalAdvertisingDTO)  throws BaseException {
        int record = portalAdvertisingService.updateEntity(portalAdvertisingDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalAdvertisingService.findEntity(portalAdvertisingDTO.getAdvertisingId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalAdvertisingList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalAdvertisingDTO> portalAdvertisingDTOList = portalAdvertisingService.findEntityList(paramsMap);
        if (null != portalAdvertisingDTOList) {
            return RetResponse.makeOKRsp(portalAdvertisingDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
