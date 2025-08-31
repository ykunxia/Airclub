package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.CrStaffDTO;
import com.airclub.model.EnglishLevelDTO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.CrStaffService;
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

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/20 11:34
 * @Description
 */


@Api(tags = "Interface", description = "/cr/staff")
@Transactional
@RestController
@RequestMapping("/cr/staff")
public class CrStaffController {

    private Logger logger = LoggerFactory.getLogger(CrStaffController.class);

    @Autowired
    private CrStaffService crStaffService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("修改头像")
    @RequestMapping(value = "modify_staff_photo", method = RequestMethod.POST)
    public RetResult modifyPhotos(@RequestBody CrStaffDTO crStaffDTO)  throws BaseException {
        CrStaffDTO crStaffDTOUpdate = new CrStaffDTO();
        crStaffDTOUpdate.setStaffId(crStaffDTO.getStaffId());
        crStaffDTOUpdate.setElectronicPhotos(crStaffDTO.getElectronicPhotos());
        int record = crStaffService.updateEntity(crStaffDTOUpdate);
        if (record == 1) {
            return RetResponse.makeOKRsp(crStaffService.findEntity(crStaffDTO.getStaffId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody CrStaffDTO crStaffDTO) throws BaseException {
        crStaffDTO = crStaffService.addEntity(crStaffDTO);
        if (null == crStaffDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(crStaffDTO);
        }
    }
    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody CrStaffDTO crStaffDTO) throws BaseException  {
        boolean delReturnBl = crStaffService.deleteEntity(crStaffDTO.getStaffId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(crStaffDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalStaffById(@RequestBody CrStaffDTO crStaffDTO) throws BaseException {
        crStaffDTO = crStaffService.findEntity(crStaffDTO.getStaffId());
        if (null != crStaffDTO) {
            return RetResponse.makeOKRsp(crStaffDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody CrStaffDTO crStaffDTO)  throws BaseException {
        int record = crStaffService.updateEntity(crStaffDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(crStaffService.findEntity(crStaffDTO.getStaffId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getCrStaffList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<CrStaffDTO> CrStaffDtoList = crStaffService.findEntityList(paramsMap);
        if (null != CrStaffDtoList) {
            return RetResponse.makeOKRsp(CrStaffDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("查看学生列表")
    @RequestMapping(value = "/student/list", method = RequestMethod.POST)
    public RetResult getCrStudentList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<CrStaffDTO> CrStaffDtoList = crStaffService.findStudentEntityList(paramsMap);
        if (null != CrStaffDtoList) {
            return RetResponse.makeOKRsp(CrStaffDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("查看英文能力列表")
    @RequestMapping(value = "englishLevelList", method = RequestMethod.POST)
    public RetResult getEnglishLevelList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        List<EnglishLevelDTO> englishLevelDTOList = crStaffService.findEnglishLevelList(paramsMap);
        if (null != englishLevelDTOList) {
            return RetResponse.makeOKRsp(englishLevelDTOList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("通过英文能力名称查询代号")
    @RequestMapping(value = "englishLevelByName", method = RequestMethod.POST)
    public RetResult getEnglishLevelByName(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        EnglishLevelDTO englishLevelDTO = crStaffService.findEnglishLevelByName(paramsMap);
        if (null != englishLevelDTO) {
            return RetResponse.makeOKRsp(englishLevelDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
