package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalWelcomePageDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalWelcomePageService;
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
 * @create 2021/11/3 22:08
 * @Description
 */


@Api(tags = "Interface", description = "/portal/welcome/page")
@Transactional
@RestController
@RequestMapping("/portal/welcome/page")
public class PortalWelcomePageController {

    private Logger logger = LoggerFactory.getLogger(PortalWelcomePageController.class);

    @Autowired
    private PortalWelcomePageService portalWelcomePageService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException {
        portalWelcomePageDTO = portalWelcomePageService.addEntity(portalWelcomePageDTO);
        if (null == portalWelcomePageDTO) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(portalWelcomePageDTO);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException  {
        boolean delReturnBl = portalWelcomePageService.deleteEntity(portalWelcomePageDTO.getPageId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(portalWelcomePageDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalWelcomePageById(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Long pageId = MapUtils.getLong(paramsMap, "pageId");
        PortalWelcomePageDTO portalWelcomePageDTO = new PortalWelcomePageDTO();
        portalWelcomePageDTO.setPageId(pageId);
        portalWelcomePageDTO = portalWelcomePageService.findEntity(portalWelcomePageDTO);
        if (null != portalWelcomePageDTO) {
            return RetResponse.makeOKRsp(portalWelcomePageDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("修改")
    @RequestMapping(value = "modify", method = RequestMethod.POST)
    public RetResult modify(@RequestBody  PortalWelcomePageDTO portalWelcomePageDTO)  throws BaseException {
        int record = portalWelcomePageService.updateEntity(portalWelcomePageDTO);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalWelcomePageDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getPortalWelcomePageList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<PortalWelcomePageDTO> portalWelcomePageDTOPageInfo = portalWelcomePageService.findEntityList(paramsMap);
        if (null != portalWelcomePageDTOPageInfo) {
            return RetResponse.makeOKRsp(portalWelcomePageDTOPageInfo);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
