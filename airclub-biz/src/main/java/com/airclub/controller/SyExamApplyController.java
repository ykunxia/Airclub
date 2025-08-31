package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyExamApplyDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyExamApplyService;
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

@Api(tags = "Interface", description = "/exam/apply")
@Transactional
@RestController
@RequestMapping("/exam/apply")

public class SyExamApplyController {
    @Autowired
    public SyExamApplyService syExamApplyService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyExamApplyDTO syExamApplyDTO) throws BaseException {
        syExamApplyDTO = syExamApplyService.addEntity(syExamApplyDTO);
        if (null == syExamApplyDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syExamApplyDTO);
        }
    }
    @ApiOperation("上传证件照")
    @RequestMapping(value = "uploading_image", method = RequestMethod.POST)
    public RetResult modifyPhotos(@RequestBody SyExamApplyDTO syExamApplyDTO)  throws BaseException {
        SyExamApplyDTO syExamApplyUpdate = new SyExamApplyDTO();
        syExamApplyUpdate.setApplyId(syExamApplyDTO.getApplyId());
        syExamApplyUpdate.setExamPersonPhoto(syExamApplyDTO.getExamPersonPhoto());
        int record = syExamApplyService.updateEntity(syExamApplyUpdate);
        if (record == 1) {
            return RetResponse.makeOKRsp(syExamApplyService.findEntity(syExamApplyDTO.getApplyId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyExamApplyDTO syExamApplyDTO) throws BaseException  {
        boolean delReturnBl = syExamApplyService.deleteEntity(syExamApplyDTO.getApplyId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(syExamApplyDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getExamApplyById(@RequestBody SyExamApplyDTO syExamApplyDTO) throws BaseException {
        syExamApplyDTO = syExamApplyService.findEntity(syExamApplyDTO.getApplyId());
        if (null != syExamApplyDTO) {
            return RetResponse.makeOKRsp(syExamApplyDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody SyExamApplyDTO syExamApplyDTO)  throws BaseException {
        int record = syExamApplyService.updateEntity(syExamApplyDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(syExamApplyService.findEntity(syExamApplyDTO.getApplyId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getExamApplyList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyExamApplyDTO> spExamApplyDTOList = syExamApplyService.findEntityList(paramsMap);
        if (null != spExamApplyDTOList) {
            return RetResponse.makeOKRsp(spExamApplyDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
