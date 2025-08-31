package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalMessageBoardDTO;
import com.airclub.model.SyHarvestDiscussDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalMessageBoardService;
import com.airclub.service.SyHarvestDiscussService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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

/**
 * @Author LiuXinrong
 * @Date 2022/3/20 18:20
 * @Version 1.0
 */

@Api(tags = "Interface", description = "/portal/message/board")
@Transactional
@RestController
@RequestMapping("/portal/message/board")
public class PortalMessageBoardController {
    private Logger logger = LoggerFactory.getLogger(PortalMessageBoardController.class);

    @Autowired
    private PortalMessageBoardService portalMessageBoardService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException {
        portalMessageBoardDTO = portalMessageBoardService.addEntity(portalMessageBoardDTO);
        if (null == portalMessageBoardDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalMessageBoardDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException  {
        boolean delReturnBl = portalMessageBoardService.deleteEntity(portalMessageBoardDTO.getMessageId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalMessageBoardDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getMessageBoardById(@RequestBody PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException {
        portalMessageBoardDTO = portalMessageBoardService.findEntity(portalMessageBoardDTO.getMessageId());
        if (null != portalMessageBoardDTO) {
            return RetResponse.makeOKRsp(portalMessageBoardDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalMessageBoardDTO portalMessageBoardDTO)  throws BaseException {
        int record = portalMessageBoardService.updateEntity(portalMessageBoardDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalMessageBoardService.findEntity(portalMessageBoardDTO.getMessageId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getMessageBoardList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalMessageBoardDTO> portalMessageBoardDTOList = portalMessageBoardService.findEntityList(paramsMap);
        if (null != portalMessageBoardDTOList) {
            return RetResponse.makeOKRsp(portalMessageBoardDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
