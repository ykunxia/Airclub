package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalInfoCollectionDTO;
import com.airclub.model.PortalStaffDTO;
import com.airclub.model.SyPointConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalInfoCollectionService;
import com.airclub.service.SyPointConfigService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Api(tags = "Interface", description = "/portal/info")
@Transactional
@RestController
@RequestMapping("/portal/info")

public class PortalInfoCollectionController {
    private Logger logger = LoggerFactory.getLogger(SyPointConfigController.class);

    @Autowired
    private PortalInfoCollectionService portalInfoCollectionService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException {
        portalInfoCollectionDTO = portalInfoCollectionService.addEntity(portalInfoCollectionDTO);
        if (null == portalInfoCollectionDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalInfoCollectionDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException  {
        boolean delReturnBl = portalInfoCollectionService.deleteEntity(portalInfoCollectionDTO.getInfoId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalInfoCollectionDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalInfoById(@RequestBody PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException {
        portalInfoCollectionDTO = portalInfoCollectionService.findEntity(portalInfoCollectionDTO.getInfoId());
        if (null != portalInfoCollectionDTO) {
            return RetResponse.makeOKRsp(portalInfoCollectionDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalInfoCollectionDTO portalInfoCollectionDTO)  throws BaseException {
        int record = portalInfoCollectionService.updateEntity(portalInfoCollectionDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalInfoCollectionService.findEntity(portalInfoCollectionDTO.getInfoId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyPointConfigList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalInfoCollectionDTO> portalInfoDtoList = portalInfoCollectionService.findEntityList(paramsMap);
        if (null != portalInfoDtoList) {
            return RetResponse.makeOKRsp(portalInfoDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
