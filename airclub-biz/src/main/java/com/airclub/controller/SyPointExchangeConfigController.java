package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.mapper.SyPointExchangeConfigMapper;
import com.airclub.model.SyPointExchangeConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyPointExchangeConfigService;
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

@Api(tags = "Interface", description = "/point/exchange/config")
@Transactional
@RestController
@RequestMapping("/point/exchange/config")
public class SyPointExchangeConfigController {

    private Logger logger = LoggerFactory.getLogger(SyPointExchangeConfigController.class);

    @Autowired
    private SyPointExchangeConfigService syPointExchangeConfigService;

    @Autowired
    private SyPointExchangeConfigMapper syPointExchangeConfigMapper;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("上传图片")
    @RequestMapping(value = "uploading_image", method = RequestMethod.POST)
    public RetResult modifyPhotos(@RequestBody SyPointExchangeConfigDTO syPointExchangeConfigDto)  throws BaseException {
        SyPointExchangeConfigDTO syPointExchangeConfigUpdate = new SyPointExchangeConfigDTO();
        syPointExchangeConfigUpdate.setExchangeConfigId(syPointExchangeConfigDto.getExchangeConfigId());
        syPointExchangeConfigUpdate.setExchangeGoodsImage(syPointExchangeConfigDto.getExchangeGoodsImage());
        int record = syPointExchangeConfigService.updateEntity(syPointExchangeConfigUpdate);
        if (record == 1) {
            return RetResponse.makeOKRsp(syPointExchangeConfigService.findEntity(syPointExchangeConfigDto.getExchangeConfigId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException {
        syPointExchangeConfigDto = syPointExchangeConfigService.addEntity(syPointExchangeConfigDto);
        if (null == syPointExchangeConfigDto) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syPointExchangeConfigDto);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException  {
        boolean delReturnBl = syPointExchangeConfigService.deleteEntity(syPointExchangeConfigDto.getExchangeConfigId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(syPointExchangeConfigDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getSyPointExchangeConfigById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long exchangeConfigId = MapUtils.getLong(paramsMap, "exchangeConfigId");
        SyPointExchangeConfigDTO syPointExchangeConfigDto = new SyPointExchangeConfigDTO();
        syPointExchangeConfigDto.setExchangeConfigId(exchangeConfigId);
        syPointExchangeConfigDto = syPointExchangeConfigService.findEntity(syPointExchangeConfigDto);
        if (null != syPointExchangeConfigDto) {
            return RetResponse.makeOKRsp(syPointExchangeConfigDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody SyPointExchangeConfigDTO syPointExchangeConfigDto)  throws BaseException {
        int record = syPointExchangeConfigService.updateEntity(syPointExchangeConfigDto);
        if (record == 1) {
            return RetResponse.makeOKRsp(syPointExchangeConfigService.findEntity(syPointExchangeConfigDto));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyPointExchangeConfigList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyPointExchangeConfigDTO> syPointExchangeConfigDtoList = syPointExchangeConfigService.findEntityList(paramsMap);
        if (null != syPointExchangeConfigDtoList) {
            return RetResponse.makeOKRsp(syPointExchangeConfigDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}

