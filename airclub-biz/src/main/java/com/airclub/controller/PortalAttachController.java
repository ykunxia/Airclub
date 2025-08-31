package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalAttachDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalAttachService;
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

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/30 19:04
 * @Description
 */

@Api(tags = "Interface", description = "/portal/attach")
@Transactional
@RestController
@RequestMapping("/portal/attach")
public class PortalAttachController {

    @Autowired
    private PortalAttachService portalAttachService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalAttachDTO portalAttachDTO) throws BaseException {
        portalAttachDTO = portalAttachService.addEntity(portalAttachDTO);
        if (null == portalAttachDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalAttachDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalAttachDTO portalAttachDTO) throws BaseException  {
        boolean delReturnBl = portalAttachService.deleteEntity(portalAttachDTO.getAttachId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalAttachDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalAttachById(@RequestBody PortalAttachDTO portalAttachDTO) throws BaseException {
        portalAttachDTO = portalAttachService.findEntity(portalAttachDTO.getAttachId());
        if (null != portalAttachDTO) {
            return RetResponse.makeOKRsp(portalAttachDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalAttachDTO portalAttachDTO)  throws BaseException {
        int record = portalAttachService.updateEntity(portalAttachDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalAttachService.findEntity(portalAttachDTO.getAttachId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalAttachList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalAttachDTO> portalAttachDTOList = portalAttachService.findEntityList(paramsMap);
        if (null != portalAttachDTOList) {
            return RetResponse.makeOKRsp(portalAttachDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
