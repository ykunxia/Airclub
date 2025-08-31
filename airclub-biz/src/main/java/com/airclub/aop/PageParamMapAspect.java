package com.airclub.aop;

import org.apache.commons.collections.MapUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/3/14 下午7:08
 * Description:
 ***/
@Aspect
@Component
public class PageParamMapAspect {
    Logger logger = LoggerFactory.getLogger(PageParamMapAspect.class);

    //前置通知
    @Before(value = "execution(* com.airclub.service.impl.*.*(..))")
    public void myBefore(JoinPoint point) {
        logger.info("==ImplParamMapAspect==Before");
        // 获取方法的参数值数组。
        if (point == null) {
            return;
        }
        Object[] methodArgs = point.getArgs();
        for (int i = 0; i < methodArgs.length; i++) {
            //参数值
            if (methodArgs[i] instanceof Map) {
                Map paramMap = (Map) methodArgs[i];
                if (paramMap.containsKey("currentPage") && paramMap.containsKey("pageSize")) {
                    int currentPage = MapUtils.getIntValue(paramMap, "currentPage");
                    int pageSize = MapUtils.getIntValue(paramMap, "pageSize");
                    int offset = (currentPage - 1) * pageSize;
                    paramMap.put("offset", offset);
                }
                methodArgs[i] = paramMap;
            }
        }

    }

}
