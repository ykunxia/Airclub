package com.airclub.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.airclub.bo.SysLogBO;

@Service
public class SysLogService {
    Logger logger = LoggerFactory.getLogger(SysLogService.class);
    public boolean save(SysLogBO sysLogBO){
        // 这里就不做具体实现了
        logger.info("====请求信息:{}", JSON.toJSONString(sysLogBO));
        return true;
    }
}
