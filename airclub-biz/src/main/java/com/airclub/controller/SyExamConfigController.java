package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.SyExamApplyDTO;
import com.airclub.model.SyExamConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyExamConfigService;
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
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/exam/config")
@Transactional
@RestController
@RequestMapping("/exam/config")
public class SyExamConfigController {
    @Autowired
    public SyExamConfigService syExamConfigService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyExamConfigDTO syExamConfigDTO) throws BaseException {
        syExamConfigDTO = syExamConfigService.addEntity(syExamConfigDTO);
        if (null == syExamConfigDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syExamConfigDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyExamConfigDTO syExamConfigDTO) throws BaseException  {
        boolean delReturnBl = syExamConfigService.deleteEntity(syExamConfigDTO.getExamId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(syExamConfigDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getExamConfigById(@RequestBody SyExamConfigDTO syExamConfigDTO) throws BaseException {
        syExamConfigDTO = syExamConfigService.findEntity(syExamConfigDTO.getExamId());
        if (null != syExamConfigDTO) {
            return RetResponse.makeOKRsp(syExamConfigDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody SyExamConfigDTO syExamConfigDTO)  throws BaseException {
        int record = syExamConfigService.updateEntity(syExamConfigDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(syExamConfigService.findEntity(syExamConfigDTO.getExamId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getExamConfigList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyExamConfigDTO> syExamConfigDTOList = syExamConfigService.findEntityList(paramsMap);
        if (null != syExamConfigDTOList) {
            return RetResponse.makeOKRsp(syExamConfigDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("根据日期和时间查单条数据")
    @RequestMapping(value = "getByDateAndTime", method = RequestMethod.POST)
    public RetResult<SyExamConfigDTO> getByDateAndTime(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        SyExamConfigDTO syExamConfigDTO = syExamConfigService.findEntityByName(paramsMap);
        if (null != syExamConfigDTO) {
            return RetResponse.makeOKRsp(syExamConfigDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("查看日期列表")
    @RequestMapping(value = "examDateList", method = RequestMethod.POST)
    public RetResult getExamDateList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<SyExamConfigDTO> examDateList = syExamConfigService.getDateList(paramsMap);
        if (null != examDateList) {
            return RetResponse.makeOKRsp(examDateList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
