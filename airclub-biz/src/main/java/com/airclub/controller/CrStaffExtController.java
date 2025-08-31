package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.CrStaffExtDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.CrStaffExtService;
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

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/25 15:32
 * @Description
 */

@Api(tags = "Interface", description = "/staff/ext")
@Transactional
@RestController
@RequestMapping("/staff/ext")
public class CrStaffExtController {

    private Logger logger = LoggerFactory.getLogger(CrStaffExtController.class);

    @Autowired
    private CrStaffExtService crStaffExtService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody CrStaffExtDTO crStaffExtDTO) throws BaseException {
        crStaffExtDTO = crStaffExtService.addEntity(crStaffExtDTO);
        if (null == crStaffExtDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(crStaffExtDTO);
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getCrStaffExtById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long extId = MapUtils.getLong(paramsMap, "extId");
        CrStaffExtDTO crStaffExtDTO = new CrStaffExtDTO();
        crStaffExtDTO.setExtId(extId);
        crStaffExtDTO = crStaffExtService.findEntity(crStaffExtDTO);
        if (null != crStaffExtDTO) {
            return RetResponse.makeOKRsp(crStaffExtDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody CrStaffExtDTO crStaffExtDTO) throws BaseException  {
        boolean delReturnBl = crStaffExtService.deleteEntity(crStaffExtDTO.getExtId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(crStaffExtDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getCrStaffExtList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<CrStaffExtDTO> CrStaffExtDtoList = crStaffExtService.findEntityList(paramsMap);
        if (null != CrStaffExtDtoList) {
            return RetResponse.makeOKRsp(CrStaffExtDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
