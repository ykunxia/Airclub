package com.airclub.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspect {
    Logger logger = LoggerFactory.getLogger(MyAspect.class);

    //前置通知
    @Before(value = "execution(* com.airclub.service.impl.MyAspectDoServiceImpl.*(..)))")
    public void myBefore() {
        logger.info("==custom-Aspect==这是前置通知哦");
    }

    //后置通知
    @AfterReturning(value = "execution(* com.airclub.service.impl.MyAspectDoServiceImpl.*(..)))")
    public void myAfterReturning() {
        logger.info("==custom-Aspect==这是后置通知哦");
    }

    //环绕通知
    @Around(value = "execution(* com.airclub.service.impl.MyAspectDoServiceImpl.*(..)))")
    public Object myAround(ProceedingJoinPoint pjp) {
        logger.info("==custom-Aspect==这是环绕通知前哦");
        Object result = null;
        try {
            result = pjp.proceed();
            logger.info("==custom-Aspect==这是环绕通知后哦");
        }
        catch (Throwable e) {
            // TODO Auto-generated catch block
            logger.error("==Throwable=={}", e.getMessage());
        }
        return result;
    }

    //异常通知
    @AfterThrowing(value = "execution(* com.airclub.service.impl.MyAspectDoServiceImpl.*(..)))")
    public void myAfterThrowing() {
        logger.info("==custom-Aspect==这是异常通知哦,在执行目标对象之前执行");
    }
//
    //最终通知
    @After(value = "execution(* com.airclub.service.impl.MyAspectDoServiceImpl.*(..)))")
    public void myAfter() {
        logger.info("==custom-Aspect==这是最终通知哦");
    }
}