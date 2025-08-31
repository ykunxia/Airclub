package com.airclub.controller;


import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyCourseSchedulingDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyCourseSchedulingService;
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
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/course/scheduling")
@Transactional
@RestController
@RequestMapping("/course/scheduling")
public class SyCourseSchedulingController {

    private Logger logger = LoggerFactory.getLogger(SyCourseSchedulingController.class);

    @Autowired
    private SyCourseSchedulingService syCourseSchedulingService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException {
        syCourseSchedulingDto = syCourseSchedulingService.addEntity(syCourseSchedulingDto);
        if (null == syCourseSchedulingDto) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syCourseSchedulingDto);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException  {
        boolean delReturnBl = syCourseSchedulingService.deleteEntity(syCourseSchedulingDto.getSchedulingId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(syCourseSchedulingDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getSyCourseById(@RequestBody SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException {
        syCourseSchedulingDto = syCourseSchedulingService.findEntity(syCourseSchedulingDto.getSchedulingId());
        if (null != syCourseSchedulingDto) {
            return RetResponse.makeOKRsp(syCourseSchedulingDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody SyCourseSchedulingDTO syCourseSchedulingDto)  throws BaseException {
        int record = syCourseSchedulingService.updateEntity(syCourseSchedulingDto);
        if (record == 1) {
            return RetResponse.makeOKRsp(syCourseSchedulingService.findEntity(syCourseSchedulingDto.getSchedulingId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyCourseSchedulingList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyCourseSchedulingDTO> syCourseSchedulingDtoList = syCourseSchedulingService.findEntityList(paramsMap);
        if (null != syCourseSchedulingDtoList) {
            return RetResponse.makeOKRsp(syCourseSchedulingDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "dateList", method = RequestMethod.POST)
    public RetResult getSyCourseSchedulingDateList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<String> dateList = syCourseSchedulingService.findDateList(paramsMap);
        if (null != dateList) {
            return RetResponse.makeOKRsp(dateList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
