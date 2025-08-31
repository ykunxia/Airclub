//package com.airclub.controller;
//
//import com.airclub.core.ret.BaseException;
//import com.airclub.core.ret.obj.RetResponse;
//import com.airclub.model.PortalEnterpriseDTO;
//import com.airclub.result.obj.PageInfo;
//import com.airclub.result.obj.RetResult;
//import com.airclub.service.PortalEnterpriseService;
//import com.airclub.service.ThreadI18NMessage;
//import com.airclub.util.ServletUtil;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RestController;
//
//import javax.servlet.http.HttpServletRequest;
//import java.util.Map;
//
//@Api(tags = "Interface", description = "/enterprise")
//@Transactional
//@RestController
//@RequestMapping("/enterprise")
//
//public class PortalEnterpriseController {
//    @Autowired
//    public PortalEnterpriseService portalEnterpriseService;
//
//    @Autowired
//    ThreadI18NMessage threadI18NMessage;
//
//    @ApiOperation("添加")
//    @RequestMapping(value = "add", method = RequestMethod.POST)
//    public RetResult add(@RequestBody PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException {
//        portalEnterpriseDTO = portalEnterpriseService.addEntity(portalEnterpriseDTO);
//        if (null == portalEnterpriseDTO) {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
//        }
//        else {
//            return RetResponse.makeOKRsp(portalEnterpriseDTO);
//        }
//    }
//
//    @ApiOperation("删除")
//    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
//    public RetResult delete(@RequestBody PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException  {
//        boolean delReturnBl = portalEnterpriseService.deleteEntity(portalEnterpriseDTO.getEnterpriseId());
//        if (delReturnBl) {
//            return RetResponse.makeOKRsp(portalEnterpriseDTO);
//        }
//        else {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
//        }
//    }
//
//    @ApiOperation("查单条数据")
//    @RequestMapping(value = "get", method = RequestMethod.POST)
//    public RetResult getPortalEnterpriseById(@RequestBody PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException {
//        portalEnterpriseDTO = portalEnterpriseService.findEntity(portalEnterpriseDTO.getEnterpriseId());
//        if (null != portalEnterpriseDTO) {
//            return RetResponse.makeOKRsp(portalEnterpriseDTO);
//        }
//        else {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
//        }
//    }
//
//    @ApiOperation("修改")
//    @RequestMapping(value = "modify", method = RequestMethod.POST)
//    public RetResult modify(@RequestBody PortalEnterpriseDTO portalEnterpriseDTO)  throws BaseException {
//        int record = portalEnterpriseService.updateEntity(portalEnterpriseDTO);
//        if (record == 1) {
//            return RetResponse.makeOKRsp(portalEnterpriseService.findEntity(portalEnterpriseDTO.getEnterpriseId()));
//        }
//        else {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
//        }
//    }
//
//    @ApiOperation("查看列表")
//    @RequestMapping(value = "list", method = RequestMethod.POST)
//    public RetResult getSpOrderPositionList(HttpServletRequest request) throws BaseException {
//        Map paramsMap = ServletUtil.getArrayParams(request);
//        PageInfo<PortalEnterpriseDTO> portalEnterpriseDTOList = portalEnterpriseService.findEntityList(paramsMap);
//        if (null != portalEnterpriseDTOList) {
//            return RetResponse.makeOKRsp(portalEnterpriseDTOList);
//        }
//        else {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
//        }
//    }
//
//    @ApiOperation("根据名称查单条数据")
//    @RequestMapping(value = "getEnterpriseByName", method = RequestMethod.POST)
//    public RetResult<PortalEnterpriseDTO> getEnterpriseByName(HttpServletRequest request) throws BaseException {
//        Map paramsMap = ServletUtil.getArrayParams(request);
//        PortalEnterpriseDTO portalEnterpriseDTO = portalEnterpriseService.findEntityByName(paramsMap);
//        if (null != portalEnterpriseDTO) {
//            return RetResponse.makeOKRsp(portalEnterpriseDTO);
//        }
//        else {
//            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
//        }
//    }
//
//}
