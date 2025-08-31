package com.airclub.service;

import com.airclub.pendant.ApplicationTests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RedisSingletonServiceTest {
    Logger logger = LoggerFactory.getLogger(RedisSingletonServiceTest.class);

    @Resource(name = "redisSingletonServiceA")
    private RedisSingletonService redisService;

    static RedisSingletonService staticRedisService;

    @PostConstruct
    public void init() {
        staticRedisService = redisService;
    }

    @Test
    public void setValueTest(){
        String keyValue = redisService.setValue("name", "liminzhi");
        logger.info("==setValueTest:{}", keyValue);
    }

    @Test
    public void getValueTest(){
        logger.info("==redisService:{}", redisService == null ? "null" : redisService.getClass());
        logger.info("==staticRedisService:{}", staticRedisService == null ? "null" : staticRedisService.getClass());
        if (redisService != null && redisService.getValue("name") != null) {
            String keyValue = redisService.getValue("name");
            logger.info("==getValueTest:{}", keyValue);
        }
    }
}
