package com.airclub.core.ret;

import com.airclub.result.obj.RetResult;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.io.Serializable;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhaleclouc.om
 * Date:2020/7/19 21:29
 * Description:异常处理
 ***/
@Transactional(rollbackFor = Exception.class)
public class BaseException extends Exception implements Serializable {
    Logger logger = LoggerFactory.getLogger(BaseException.class);

    RetResult retResult;

    ThreadI18NMessage threadI18NMessage;

    String i18nMessage;

    public BaseException(String messageCode) {
        threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
        i18nMessage = threadI18NMessage.getMessage(messageCode);
        logger.error("====BaseException:[{}]", i18nMessage);
    }

    public BaseException(Long stateCode, String message) {
        i18nMessage = stateCode + ">errCode<" + message;
        logger.error("====BaseException:[{}]", i18nMessage);
    }

    public BaseException(Integer stateCode, String message) {
        i18nMessage = stateCode + ">errCode<" + message;
        logger.error("====BaseException:[{}]", i18nMessage);
    }

    public BaseException(String messageCode, String args) {
        String[] argsArr = {args};
        threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
        i18nMessage = threadI18NMessage.getMessage(messageCode, argsArr);
        logger.error("====BaseException:[{}]", i18nMessage);
    }

    public BaseException(String messageCode, String[] args) {
        threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
        i18nMessage = threadI18NMessage.getMessage(messageCode, args);
        logger.error("====BaseException:[{}]", i18nMessage);
    }

    public String toString() {
        // 手动回滚
        try {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        }
        catch (Exception exception) {
            logger.error("==========Exception:", exception);
        }
        return i18nMessage;
    }
}
