package com.airclub.servlet;


import com.airclub.anno.IgnoreSession;
import com.airclub.util.ServletUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
@IgnoreSession
@RequestMapping("servlet/interact/get-post-request-param")
public class HttpRequestServlet {
    Logger logger = LoggerFactory.getLogger(HttpRequestServlet.class);

    @ResponseBody
    @RequestMapping(method = RequestMethod.POST)
    @Transactional
    protected Map doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Map paramsMap = ServletUtil.readRequestMap(request);
        logger.info("==POST==参数：{}", paramsMap);
        return paramsMap;
    }

    @ResponseBody
    @RequestMapping(method = RequestMethod.GET)
    @Transactional
    protected Map doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Map paramsMap = new HashMap();
        ServletUtil.getArrayParams(request, paramsMap);
        logger.info("==GET==参数：{}", paramsMap);
        return paramsMap;
    }
}
