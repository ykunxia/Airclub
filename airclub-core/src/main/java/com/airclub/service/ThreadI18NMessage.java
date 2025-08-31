package com.airclub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

/***
 * 国际化类，
 * 根据线程读取国际化-待扩展
 */
@Component
public class ThreadI18NMessage {

    @Autowired
    MessageSource messageSource;

    public String getMessage(String code){
        return messageSource.getMessage(code, null, LocaleContextHolder.getLocale());
    }

    public String getMessage(String code, @Nullable Object[] args){
        return messageSource.getMessage(code, args, LocaleContextHolder.getLocale());
    }

}
