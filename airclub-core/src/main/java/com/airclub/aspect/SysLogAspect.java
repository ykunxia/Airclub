package com.airclub.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import com.alibaba.fastjson.JSON;
import com.airclub.anno.SysLog;
import com.airclub.bo.SysLogBO;
import com.airclub.service.SysLogService;

/***
 * 使用@Aspect注解声明一个切面
 */
@Aspect
@Component
public class SysLogAspect {

    Logger logger = LoggerFactory.getLogger(SysLogAspect.class);

    @Autowired
    private SysLogService sysLogService;

    /**
     * 这里我们使用注解的形式
     * 当然，我们也可以通过切点表达式直接指定需要拦截的package,需要拦截的class 以及 method
     * 切点表达式:   execution(...)
     */
    @Pointcut("@annotation(com.airclub.anno.SysLog)")
    public void logPointCut() {
        logger.info("=====logPointCut");
    }


    /***
     * 前置通知
     */
    @Before("logPointCut()")
    public void before() {
//        logger.info("=====这是前置通知哦！！！！！！！在执行目标对象之前执行");
    }

    /***
     * 后置通知
     */
    @AfterReturning("logPointCut()")
    public void afterReturning() {
//        logger.info("=====这是后置通知哦！！！！！！！在执行目标对象之前执行");
    }

    /***
     * 异常通知
     */
    @AfterThrowing("logPointCut()")
    public void afterThrowing() {
//        logger.error("=====这是异常通知哦！！！！！！！在执行目标对象之前执行");
    }

    /**
     * 最终通知
     */
    @After("logPointCut()")
    public void after() {
//        logger.info("=====这是最终通知哦！！！！！！！在执行目标对象之前执行");
    }

    /**
     * 环绕通知 @Around
     * 当然也可以使用 @Before (前置通知)  @After (后置通知)
     * @param point
     * @return
     * @throws Throwable
     */
    @Around("logPointCut()")
    public Object around(ProceedingJoinPoint point) {
        long beginTime = System.currentTimeMillis();
        Object result = null;
        try {
            result = point.proceed();
        }
        catch (Throwable throwable) {
            logger.error("Throwable:{}", throwable.getMessage());
        }
        long time = System.currentTimeMillis() - beginTime;
        try {
            saveLog(point, time);
        }
        catch (Exception ex) {
            logger.error("Exception:{}", ex.getMessage());
        }
        return result;
    }

    /**
     * 保存日志
     * @param joinPoint
     * @param time
     */
    private void saveLog(ProceedingJoinPoint joinPoint, long time) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        SysLogBO sysLogBO = new SysLogBO();
        sysLogBO.setExeuTime(time);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sysLogBO.setCreateDate(dateFormat.format(new Date()));
        SysLog sysLog = method.getAnnotation(SysLog.class);
        if (sysLog != null) {
            //注解上的描述
            sysLogBO.setRemark(sysLog.value());
        }
        //请求的 类名、方法名
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = signature.getName();
        sysLogBO.setClassName(className);
        sysLogBO.setMethodName(methodName);
        //请求的参数
        Object[] args = joinPoint.getArgs();
        try {
            List<String> list = new ArrayList();
            for (Object o : args) {
                list.add(JSON.toJSONString(o));
            }
            sysLogBO.setParams(list.toString());
        }
        catch (Exception ex) {
            logger.error("Exception:{}", ex.getMessage());
        }
        sysLogService.save(sysLogBO);
    }
}
