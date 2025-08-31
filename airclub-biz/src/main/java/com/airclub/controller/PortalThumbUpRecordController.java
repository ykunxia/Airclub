package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalThumbUpRecordDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalThumbUpRecordService;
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
 * @date 2022/1/20 18:16
 */
@Api(tags = "Interface", description = "/portal/thumb/up/record")
@Transactional
@RestController
@RequestMapping("/portal/thumb/up/record")
public class PortalThumbUpRecordController {
    private Logger logger = LoggerFactory.getLogger(PortalThumbUpRecordController.class);

    @Autowired
    private PortalThumbUpRecordService portalThumbUpRecordService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        portalThumbUpRecordDTO = portalThumbUpRecordService.addEntity(portalThumbUpRecordDTO);
        if (null == portalThumbUpRecordDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException  {
        boolean delReturnBl = portalThumbUpRecordService.deleteEntity(portalThumbUpRecordDTO.getRecordId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalTenantById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long recordId = MapUtils.getLong(paramsMap, "recordId");
        PortalThumbUpRecordDTO portalThumbUpRecordDTO = new PortalThumbUpRecordDTO();
        portalThumbUpRecordDTO.setRecordId(recordId);
        portalThumbUpRecordDTO = portalThumbUpRecordService.findEntity(portalThumbUpRecordDTO);
        if (null != portalThumbUpRecordDTO) {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalThumbUpRecordDTO portalThumbUpRecordDTO)  throws BaseException {
        int record = portalThumbUpRecordService.updateEntity(portalThumbUpRecordDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalThumbUpRecordList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
        PageInfo<PortalThumbUpRecordDTO> portalThumbUpRecordDTOList = portalThumbUpRecordService.findEntityList(paramsMap);
        if (null != portalThumbUpRecordDTOList) {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("查看点赞数")
    @RequestMapping(value = "getList", method = RequestMethod.POST)
    public RetResult getPortalThumbUpList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
        List<PortalThumbUpRecordDTO> portalThumbUpRecordDTOList = portalThumbUpRecordService.getEntityList(paramsMap);
        if (null != portalThumbUpRecordDTOList) {
            return RetResponse.makeOKRsp(portalThumbUpRecordDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("删除记录")
    @RequestMapping(value = "delByVisitor", method = RequestMethod.POST)
    public RetResult delByVisitor(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
        Boolean del = portalThumbUpRecordService.deleteEntityByVisitor(paramsMap);
        if (del) {
            return RetResponse.makeOKRsp(paramsMap);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
