package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalMessageRemindDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalMessageRemindService;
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
 * @Date 2022/3/19 19:01
 * @Version 1.0
 */
@Api(tags = "Interface", description = "/portal/message/remind")
@Transactional
@RestController
@RequestMapping("/portal/message/remind")

public class PortalMessageRemindController {
    private Logger logger = LoggerFactory.getLogger(PortalMessageRemindController.class);

    @Autowired
    private PortalMessageRemindService portalMessageRemindService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
        if (null == portalMessageRemindDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalMessageRemindDTO);
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalMessageRemindDTO portalMessageRemindDTO)  throws BaseException {
        int record = portalMessageRemindService.updateEntity(portalMessageRemindDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalMessageRemindService.findEntity(portalMessageRemindDTO));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }


    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        boolean delReturnBl = portalMessageRemindService.deleteEntity(portalMessageRemindDTO.getMessageId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalMessageRemindDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }
    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getSickPersonById(@RequestBody PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        portalMessageRemindDTO = portalMessageRemindService.findEntity(portalMessageRemindDTO.getMessageId());
        if (null != portalMessageRemindDTO) {
            return RetResponse.makeOKRsp(portalMessageRemindDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getHlSickPersonList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalMessageRemindDTO> hlSickPersonList = portalMessageRemindService.findEntityList(paramsMap);
        if (null != hlSickPersonList) {
            return RetResponse.makeOKRsp(hlSickPersonList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
