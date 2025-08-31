package com.airclub.mapper.test;

import java.text.SimpleDateFormat;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.alibaba.fastjson.JSON;
import com.airclub.domain.TestUserDO;
import com.airclub.mapper.TestUserMapper;
import com.airclub.mapper.main.Application;
import com.airclub.model.TestUserQueryDO;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestUserMapperTestMysql {
    static Logger logger = LoggerFactory.getLogger(TestUserMapperTestMysql.class);

    /***
     * 日期形式字符串数据解析
     */
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Autowired
    TestUserMapper testUserMapper;


    @Test
    public void getObjTest(){
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();
        testUserQueryDO.setUserId(1L);
        TestUserDO testUserDO = testUserMapper.getObj(testUserQueryDO);
        logger.info("=====testUserDO:{}", JSON.toJSONString(testUserDO));
    }
}
