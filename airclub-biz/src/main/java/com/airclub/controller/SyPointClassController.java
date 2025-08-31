package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyPointClassDTO;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyPointClassService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/point/class")
@Transactional
@RestController
@RequestMapping("/point/class")
public class SyPointClassController {
    private Logger logger = LoggerFactory.getLogger(SyPointClassController.class);

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @Autowired
    private SyPointClassService syPointClassService;

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyPointClassList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<SyPointClassDTO> syPointClassDTOList = syPointClassService.findEntityList(paramsMap);
        if (null != syPointClassDTOList) {
            return RetResponse.makeOKRsp(syPointClassDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("根据名称查单条数据")
    @RequestMapping(value = "getPointClassByName", method = RequestMethod.POST)
    public RetResult<SyPointClassDTO> getPointClassByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        SyPointClassDTO syPointClassDTO = syPointClassService.findEntityByName(paramsMap);
        if (null != syPointClassDTO) {
            return RetResponse.makeOKRsp(syPointClassDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }
}
