package com.airclub.aop;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.enums.RetCode;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalServiceRecordDTO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.RetResult;
import com.airclub.service.HttpGrabService;
import com.airclub.thread.RecordServiceThread;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.MapUtils;
import org.apache.ibatis.reflection.ReflectionException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Aspect
@Component
public class TagAspect {

    Logger logger = LoggerFactory.getLogger(TagAspect.class);

    @Autowired
    private HttpGrabService httpGrabService;

    @Value("${service.record.enable:false}")
    private boolean serviceRecordEnable;



    private static List<String> noOptClass = new ArrayList<>();

    static {
        noOptClass.add("com.airclub.controller.TenantController");
    }

    //前置通知
    @Before(value = "execution(* com.airclub.controller.*.*.*(..)) || execution(* com.airclub.controller.*.*(..))")
    public void myBefore(JoinPoint point) {
        logger.info("==TagAspect==Before");
        // 获取方法的参数值数组。
//        initTenantId(point);
    }

    /***
     * 向请求参数中加入租户标识
     * 基于对前端数据不能完全信任的原则，使用后端记录的租户信息
     * @param point 切面
     */
    private Map initTenantId(JoinPoint point) {
        Object requestParamObject = null;
        Long tenantId = null;
        String sessionId = null;
        if (point == null) {
            return null;
        }
        String className = point.getTarget().getClass().getName();
        if (noOptClass.contains(className)) {
            return null;
        }
//        String simpleClassName = point.getTarget().getClass().getSimpleName();
//        String methodName = point.getSignature().getName();
//        logger.info("=========className:{}", className);
//        logger.info("=========simpleClassName:{}", simpleClassName);
//        logger.info("=========methodName:{}", methodName);

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        sessionId = request.getSession().getId();
        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        if (null != object && object instanceof PortalUserDTO) {
            PortalUserDTO portalUserDTO = (PortalUserDTO) object;
            logger.info("==roleId:{},==tenantId:{}", portalUserDTO.getRoleId(), portalUserDTO.getTenantId());
            tenantId = portalUserDTO.getTenantId();
        }

        Object[] methodArgs = point.getArgs();
        for (int i = 0; i < methodArgs.length; i++) {
            //参数值
            Object value = methodArgs[i];
            if (value == null) {
                return null;
            }
            // 如果入参是Map, 查询
            if (value instanceof Map) {
                Map valueMap = (Map) value;
                requestParamObject = value;
                if (null != tenantId) {
                    valueMap.put("tenantId", tenantId);
                }

                valueMap = ServletUtil.outParamsPageInfo(valueMap);
                value = valueMap;
            }
            else if (!(value instanceof HttpServletRequest)) {
                requestParamObject = value;
            }
            else {
                requestParamObject = null;
            }
            Class cls = value.getClass();
            Method setTenantIdMethod = null;
            try {
                for (Method method : cls.getMethods()) {
                    if (method.getName().equals("setTenantId")) {
                        setTenantIdMethod = method;
                        break;
                    }
                }
                if (null != setTenantIdMethod) {
                    logger.info("===========该参数有设置租户描点=====");
                    setTenantIdMethod.invoke(value, tenantId);
                }
            }
            catch (IllegalAccessException | InvocationTargetException ex) {
                logger.error("=========IllegalAccessException|InvocationTargetException:", ex);
            }
        }
        Map requestParamObjectMap = new HashMap();
        requestParamObjectMap.put("tenantId", tenantId);
        requestParamObjectMap.put("requestParamObject", requestParamObject);
        requestParamObjectMap.put("sessionId", sessionId);
        return requestParamObjectMap;
    }

    //后置通知
    @AfterReturning(value = "execution(* com.airclub.controller.*.*.*(..)) || execution(* com.airclub.controller.*.*(..))")
    public void myAfterReturning() {
        logger.info("==TagAspect==AfterReturning");
    }

    //环绕通知
    @Around(value = "execution(* com.airclub.controller.*.*.*(..)) || execution(* com.airclub.controller.*.*(..))")
    public Object myAround(ProceedingJoinPoint pjp) throws NoSuchMethodException {
        logger.info("==TagAspect==这是环绕通知-start");

        long startTime;
        long endTime;
        long duration;

        startTime = System.currentTimeMillis();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        HttpServletResponse response = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getResponse();
//        Signature signature = pjp.getSignature();
//        MethodSignature methodSignature = (MethodSignature) signature;
//        Method targetMethod = methodSignature.getMethod();
//        Method realMethod = pjp.getTarget().getClass().getDeclaredMethod(signature.getName(), targetMethod.getParameterTypes());
        Object result = null;
        String responseFlag = null;
        String errorDescribe = null;
        Object requestParamObject = null;
        Long tenantId = null;
        String sessionId = null;
        try {
            // 获取登录用户的租户信息
            Map requestParamObjectMap = initTenantId(pjp);
            requestParamObject = MapUtils.getObject(requestParamObjectMap,"requestParamObject");
            tenantId = MapUtils.getLong(requestParamObjectMap, "tenantId");
            sessionId = MapUtils.getString(requestParamObjectMap, "sessionId");

            result = pjp.proceed();
            responseFlag = "Y";
        }
        catch (BaseException | ReflectionException baseException) {
            logger.error("==TagAspect==baseException==", baseException);
            result = new RetResult();
            if (result instanceof RetResult) {
                ((RetResult) result).setCode(RetCode.FAIL);
                ((RetResult) result).setMessage(baseException.toString());
            }
            responseFlag = "N";
            errorDescribe = baseException.toString();
        }
        catch (Throwable ex) {
            result = RetResponse.makeRsp(500, ex.getMessage());
            logger.error("==TagAspect==Throwable==", ex);
            responseFlag = "N";
            errorDescribe = ex.toString();
        }
        endTime = System.currentTimeMillis();
        duration = endTime - startTime;
        if (result instanceof RetResult) {
            ((RetResult) result).setStatus(Boolean.TRUE);
            ((RetResult) result).setServer(getServerInfo(request));
            ((RetResult) result).setClient(httpGrabService.getClientIpAddress(request));
            ((RetResult) result).setDuration(ACDateUtils.getInstance().getDistanceTime(duration));
            ((RetResult) result).setTime(ACDateUtils.getInstance().getCurrentDate());
            ((RetResult) result).setSessionId(request.getRequestedSessionId());
        }
        if (serviceRecordEnable) {
            PortalServiceRecordDTO portalServiceRecordDTO = new PortalServiceRecordDTO();
            portalServiceRecordDTO.setRequestUrl(request.getRequestURI());
            portalServiceRecordDTO.setRequestMethod(request.getMethod());
            if (requestParamObject != null) {
                portalServiceRecordDTO.setRequestParams(JSON.toJSONString(requestParamObject));
            }
            else {
                Map parasMap = ServletUtil.getArrayParams(request);
                portalServiceRecordDTO.setRequestParams(JSON.toJSONString(parasMap));
            }
            portalServiceRecordDTO.setTenantId(tenantId);
            portalServiceRecordDTO.setResponseDuration(duration);
            portalServiceRecordDTO.setResponseFlag(responseFlag);
            portalServiceRecordDTO.setErrorDescribe(errorDescribe);
            portalServiceRecordDTO.setSessionId(sessionId);
            RecordServiceThread recordServiceThread = new RecordServiceThread(portalServiceRecordDTO);
            recordServiceThread.start();
            if (logger.isInfoEnabled()) {
                logger.info("====portalServiceRecordDTO:{}", JSON.toJSONString(portalServiceRecordDTO));
            }
        }
        logger.info("==TagAspect==这是环绕通知-end");
        return result;
    }

    //异常通知
    @AfterThrowing(value = "execution(* com.airclub.controller.*.*.*(..)) || execution(* com.airclub.controller.*.*(..))")
    public void myAfterThrowing() {
        logger.info("==TagAspect==这是异常通知哦,在执行目标对象之前执行");
    }

    //最终通知
    @After(value = "execution(* com.airclub.controller.*.*.*(..)) || execution(* com.airclub.controller.*.*(..))")
    public void myAfter() {
        logger.info("==TagAspect==这是最终通知哦");
    }

//    /**
//     * 使用javassist来获取方法参数名称
//     *
//     * @param className  类名
//     * @param methodName 方法名
//     * @return
//     * @throws Exception
//     */
//    private String[] getFieldsName(String className, String methodName) throws NotFoundException, ClassNotFoundException {
//        Class<?> clazz = Class.forName(className);
//        String clazz_name = clazz.getName();
//        ClassPool pool = ClassPool.getDefault();
//        ClassClassPath classPath = new ClassClassPath(clazz);
//        pool.insertClassPath(classPath);
//
//        CtClass ctClass = pool.get(clazz_name);
//        CtMethod ctMethod = ctClass.getDeclaredMethod(methodName);
//        MethodInfo methodInfo = ctMethod.getMethodInfo();
//        CodeAttribute codeAttribute = methodInfo.getCodeAttribute();
//        LocalVariableAttribute attr = (LocalVariableAttribute) codeAttribute.getAttribute(LocalVariableAttribute.tag);
//        if (attr == null) {
//            return null;
//        }
//        String[] paramsArgsName = new String[ctMethod.getParameterTypes().length];
//        int pos = Modifier.isStatic(ctMethod.getModifiers()) ? 0 : 1;
//        for (int i = 0; i < paramsArgsName.length; i++) {
//            paramsArgsName[i] = attr.variableName(i + pos);
//        }
//        return paramsArgsName;
//    }

    /***
     * 获取服务器信息
     * @param request
     * @return
     */
    private String getServerInfo(HttpServletRequest request) {
        StringBuffer serverSBuffer = new StringBuffer();
        serverSBuffer.append(request.getRemoteHost());
        serverSBuffer.append("[");
        serverSBuffer.append(httpGrabService.getServerIPAddress());
        serverSBuffer.append("]");
        serverSBuffer.append(":");
        serverSBuffer.append(request.getServerPort());
        return serverSBuffer.toString();
    }


}
