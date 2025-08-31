package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalShareRecordDTO;
import com.airclub.model.PortalTenantDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalShareRecordService;
import com.airclub.service.PortalTenantService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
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

/**
 * @author dingxu
 * @description
 * @date 2021/12/31 19:32
 */
@Api(tags = "Interface", description = "/portal/share/record")
@Transactional
@RestController
@RequestMapping("/portal/share/record")
public class PortalShareRecordController {

    private Logger logger = LoggerFactory.getLogger(PortalShareRecordController.class);

    @Autowired
    private PortalShareRecordService portalShareRecordService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalShareRecordDTO portalShareRecordDTO) throws BaseException {
        portalShareRecordDTO = portalShareRecordService.addEntity(portalShareRecordDTO);
        if (null == portalShareRecordDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalShareRecordDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalShareRecordDTO portalShareRecordDTO) throws BaseException  {
        boolean delReturnBl = portalShareRecordService.deleteEntity(portalShareRecordDTO.getRecord());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalShareRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }


    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalTenantById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long record = MapUtils.getLong(paramsMap, "record");
        PortalShareRecordDTO portalShareRecordDTO = new PortalShareRecordDTO();
        portalShareRecordDTO.setRecord(record);
        portalShareRecordDTO = portalShareRecordService.findEntity(portalShareRecordDTO);
        if (null != portalShareRecordDTO) {
            return RetResponse.makeOKRsp(portalShareRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalShareRecordDTO portalShareRecordDTO)  throws BaseException {
        int record = portalShareRecordService.updateEntity(portalShareRecordDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalShareRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalShareRecordList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
        PageInfo<PortalShareRecordDTO> portalShareRecordDTOList = portalShareRecordService.findEntityList(paramsMap);
        if (null != portalShareRecordDTOList) {
            return RetResponse.makeOKRsp(portalShareRecordDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
