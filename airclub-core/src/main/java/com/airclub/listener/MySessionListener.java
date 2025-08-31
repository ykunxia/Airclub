package com.airclub.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/7/15 12:21
 * Description:Session监听
 ***/
public class MySessionListener implements HttpSessionListener {
    Logger logger = LoggerFactory.getLogger(MySessionListener.class);
    public void sessionCreated(HttpSessionEvent httpSessionEvent) {
        logger.info("===========sessionCreated:[{}]", httpSessionEvent.getSession().getId());
        MySessionContext.AddSession(httpSessionEvent.getSession());
    }
    public void sessionDestroyed(HttpSessionEvent httpSessionEvent) {
        logger.info("===========sessionDestroyed:[{}]", httpSessionEvent.getSession().getId());
        HttpSession session = httpSessionEvent.getSession();
        MySessionContext.DelSession(session);
    }
}
