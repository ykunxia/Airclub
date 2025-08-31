package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.mapper.PortalTenantConfigMapper;
import com.airclub.model.ParamCodeDTO;
import com.airclub.model.PortalTenantConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalTenantConfigService;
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
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/tenant/config")
@Transactional
@RestController
@RequestMapping("/tenant/config")
public class PortalTenantConfigController {

    private Logger logger = LoggerFactory.getLogger(PortalTenantConfigController.class);

    @Autowired
    private PortalTenantConfigService portalTenantConfigService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

   // @ApiOperation("上传图片")
   // @RequestMapping(value = "uploading_image", method = RequestMethod.POST)
   // public RetResult modifyPhotos(@RequestBody PortalTenantConfigDTO portalTenantConfigDto)  throws BaseException {
   //     PortalTenantConfigDTO portalTenantConfigUpdate = new PortalTenantConfigDTO();
   //     portalTenantConfigUpdate.setTenantId(portalTenantConfigDto.getTenantId());
   //     portalTenantConfigUpdate.setValueType(portalTenantConfigDto.getValueType());
   //     int record = portalTenantConfigService.updateEntity(portalTenantConfigUpdate);
   //     if (record == 1) {
   //         return RetResponse.makeOKRsp(portalTenantConfigService.findEntity(portalTenantConfigDto));
   //     }
   //     else {
   //         return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
   //     }
   // }

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalTenantConfigDTO portalTenantConfigDto) throws BaseException {
        portalTenantConfigDto = portalTenantConfigService.addEntity(portalTenantConfigDto);
        if (null == portalTenantConfigDto) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalTenantConfigDto);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalTenantConfigDTO portalTenantConfigDto) throws BaseException  {
        boolean delReturnBl = portalTenantConfigService.deleteEntity(portalTenantConfigDto);
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalTenantConfigDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalTenantConfigById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long tenantId = MapUtils.getLong(paramsMap, "tenantId");
        String paramCode = MapUtils.getString(paramsMap, "paramCode");
        PortalTenantConfigDTO portalTenantConfigDto = new PortalTenantConfigDTO();
        portalTenantConfigDto.setTenantId(tenantId);
        portalTenantConfigDto.setParamCode(paramCode);
        portalTenantConfigDto = portalTenantConfigService.findEntity(portalTenantConfigDto);
        if (null != portalTenantConfigDto) {
            return RetResponse.makeOKRsp(portalTenantConfigDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalTenantConfigDTO portalTenantConfigDto)  throws BaseException {
        int record = portalTenantConfigService.updateEntity(portalTenantConfigDto);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalTenantConfigService.findEntity(portalTenantConfigDto));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalTenantConfigList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalTenantConfigDTO> portalTenantConfigDtoList = portalTenantConfigService.findEntityList(paramsMap);
        if (null != portalTenantConfigDtoList) {
            return RetResponse.makeOKRsp(portalTenantConfigDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("查看配置列表")
    @RequestMapping(value = "paramCodeList", method = RequestMethod.POST)
    public RetResult getParamCodeList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<ParamCodeDTO> paramCodeDTOList = portalTenantConfigService.findParamCodeList(paramsMap);
        if (null != paramCodeDTOList) {
            return RetResponse.makeOKRsp(paramCodeDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("通过配置名称查询代号")
    @RequestMapping(value = "paramCodeByName", method = RequestMethod.POST)
    public RetResult getParamCodeByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        ParamCodeDTO paramCodeDTO = portalTenantConfigService.findParamCodeByName(paramsMap);
        if (null != paramCodeDTO) {
            return RetResponse.makeOKRsp(paramCodeDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}

