package com.airclub.controller;

import com.airclub.core.ret.obj.RetResponse;
import com.airclub.listener.MySessionContext;
import com.airclub.result.obj.RetResult;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/7/15 15:41
 * Description:Session数据
 ***/
@Api(tags = "Session Data Interface", description = "/session")
@RestController
@RequestMapping("session")
public class PortalSessionController {
    @ApiOperation("所有Session数据")
    @RequestMapping(value = "session_list", method = RequestMethod.GET)
    public RetResult sessionList(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        String sessionId = MapUtils.getString(paramsMap, "sessionId");
        if (StringUtils.isNotEmpty(sessionId)) {
            return RetResponse.makeOKRsp(MySessionContext.getSession(sessionId));
        }
        return RetResponse.makeOKRsp(MySessionContext.getAllSession().keySet());
    }


    @ApiOperation("清空所有Session数据")
    @RequestMapping(value = "remove_session", method = RequestMethod.GET)
    public RetResult clearAllSession(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        String sessionId = MapUtils.getString(paramsMap, "sessionId");
        if (StringUtils.isNotEmpty(sessionId)) {

            return RetResponse.makeOKRsp(MySessionContext.delSession(sessionId));
        }
        return RetResponse.makeOKRsp(MySessionContext.getAllSession().keySet());
    }
}
