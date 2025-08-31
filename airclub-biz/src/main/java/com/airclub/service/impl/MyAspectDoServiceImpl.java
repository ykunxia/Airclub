package com.airclub.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.airclub.service.MyAspectDoService;

@Service
public class MyAspectDoServiceImpl implements MyAspectDoService {
    Logger logger = LoggerFactory.getLogger(MyAspectDoServiceImpl.class);

    @Override
    public String doTransaction() {
        logger.info("开启事务");
        return "doTransaction";
    }
}
