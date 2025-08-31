package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyPointRewardDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyPointRewardService;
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

@Api(tags = "Interface", description = "/point/reward")
@Transactional
@RestController
@RequestMapping("/point/reward")
public class SyPointRewardController {

    private Logger logger = LoggerFactory.getLogger(SyPointRewardController.class);

    @Autowired
    private SyPointRewardService syPointRewardService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyPointRewardDTO syPointRewardDto) throws BaseException {
        syPointRewardDto = syPointRewardService.addEntity(syPointRewardDto);
        if (null == syPointRewardDto) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syPointRewardDto);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyPointRewardDTO syPointRewardDto) throws BaseException  {
        boolean delReturnBl = syPointRewardService.deleteEntity(syPointRewardDto.getRewardId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(syPointRewardDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getSyPointRewardById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long rewardId = MapUtils.getLong(paramsMap, "rewardId");
        SyPointRewardDTO syPointRewardDto = new SyPointRewardDTO();
        syPointRewardDto.setRewardId(rewardId);
        syPointRewardDto = syPointRewardService.findEntity(syPointRewardDto);
        if (null != syPointRewardDto) {
            return RetResponse.makeOKRsp(syPointRewardDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody SyPointRewardDTO syPointRewardDto)  throws BaseException {
        int record = syPointRewardService.updateEntity(syPointRewardDto);
        if (record == 1) {
            return RetResponse.makeOKRsp(syPointRewardService.findEntity(syPointRewardDto));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyPointRewardList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyPointRewardDTO> syPointRewardDtoList = syPointRewardService.findEntityList(paramsMap);
        if (null != syPointRewardDtoList) {
            return RetResponse.makeOKRsp(syPointRewardDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}

