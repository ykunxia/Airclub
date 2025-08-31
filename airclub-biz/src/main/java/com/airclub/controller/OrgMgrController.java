package com.airclub.controller;


import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.CrCollegProfessionalDTO;
import com.airclub.model.OrgMgrDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.OrgMgrService;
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

@Api(tags = "Interface", description = "/org")
@Transactional
@RestController
@RequestMapping("/org")
public class OrgMgrController {

    @Autowired
    public OrgMgrService orgMgrService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody OrgMgrDTO orgMgrDTO) throws BaseException {
        orgMgrDTO = orgMgrService.addEntity(orgMgrDTO);
        if (null == orgMgrDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(orgMgrDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody OrgMgrDTO orgMgrDTO) throws BaseException  {
        boolean delReturnBl = orgMgrService.deleteEntity(orgMgrDTO.getOrgId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(orgMgrDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getOrgMgrById(@RequestBody OrgMgrDTO orgMgrDto) throws BaseException {
        orgMgrDto = orgMgrService.findEntity(orgMgrDto.getOrgId());
        if (null != orgMgrDto) {
            return RetResponse.makeOKRsp(orgMgrDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody OrgMgrDTO orgMgrDTO)  throws BaseException {
        int record = orgMgrService.updateEntity(orgMgrDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(orgMgrService.findEntity(orgMgrDTO.getOrgId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getOrgMgrList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<OrgMgrDTO> orgMgrDtoList = orgMgrService.findEntityList(paramsMap);
        if (null != orgMgrDtoList) {
            return RetResponse.makeOKRsp(orgMgrDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("根据名称查单条数据")
    @RequestMapping(value = "getOrgByName", method = RequestMethod.POST)
    public RetResult<OrgMgrDTO> getOrgByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        OrgMgrDTO orgMgrDTO = orgMgrService.findEntityByName(paramsMap);
        if (null != orgMgrDTO) {
            return RetResponse.makeOKRsp(orgMgrDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

}
