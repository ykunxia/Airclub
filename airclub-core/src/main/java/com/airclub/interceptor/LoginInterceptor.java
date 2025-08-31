package com.airclub.interceptor;

import com.airclub.anno.IgnoreSession;
import com.airclub.service.HttpGrabService;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ReqUtils;
import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    Logger logger = LoggerFactory.getLogger(this.getClass());


    @Autowired
    private HttpGrabService httpGrabService;

    //Controller方法调用之前
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();

        if (method.isAnnotationPresent(IgnoreSession.class)) {
            logger.info("请求路径【{}】,来访IP地址：【{}】", request.getRequestURI(), ReqUtils.getInstance().getIPAddress());
            return true;
        }
        Object user = (Object) request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        //如果session中没有user，表示没登陆
        if (user == null) {
            //这个方法返回false表示忽略当前请求，如果一个用户调用了需要登陆才能使用的接口，如果他没有登陆这里会直接忽略掉
            //当然你可以利用response给用户返回一些提示信息，告诉他没登陆
//            response.sendRedirect(request.getContextPath() + "/");
//            response.sendRedirect(request.getContextPath() + "/demo/hello?param=23");
            //这句话的意思，是告诉servlet用UTF-8转码，而不是用默认的ISO8859
            response.setHeader("Content-type", "text/html;charset=UTF-8");
            response.setCharacterEncoding("UTF-8");
            String clientIp = httpGrabService.getClientIpAddress(request);
            String serverIp = httpGrabService.getServerIPAddress();
            Integer serverPort = request.getServerPort();
            String sessionId = request.getRequestedSessionId();
            Map returnMap = new HashMap();
            returnMap.put("status", Boolean.FALSE);
            returnMap.put("code", 401);
            returnMap.put("message", "用户登录超时或未登录，请先登录...");
            returnMap.put("clientIp", clientIp);
            returnMap.put("serverIp", serverIp);
            returnMap.put("serverPort", serverPort);
            returnMap.put("sessionId", sessionId);
            response.setStatus(401);
//            String responseString = String.format("用户登录超时或未登录，请先登录...客户端IP：%s，服务端IP：%s，端口：%s, sessionId:%s", clientIp, serverIp, serverPort, sessionId);
            response.getWriter().write(JSON.toJSONString(returnMap));
            return false;
        }
        else {
            return true;    //如果session里有user，表示该用户已经登陆，放行，用户即可继续调用自己需要的接口
        }
    }

    //Controller方法调用之后，视图渲染之前
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           ModelAndView modelAndView) throws Exception {
        // TODO Auto-generated method stub
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    //整个请求结束之后调用
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
            throws Exception {
        // TODO Auto-generated method stub
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }

}
