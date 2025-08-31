package com.airclub.mapper.test;

import com.airclub.domain.PortalUserDO;
import com.airclub.mapper.PortalUserMapper;
import com.airclub.mapper.main.Application;
import com.alibaba.fastjson.JSON;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.HashMap;
import java.util.Map;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestPortalUserMapper {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    PortalUserMapper portalUserMapper;

    @Test
    public void loginTest(){
        PortalUserDO portalUserDO = new PortalUserDO();
        portalUserDO.setUserCode("lmz");
        portalUserDO.setUserPwd("bbb");
        portalUserDO = portalUserMapper.selectOne(portalUserDO);
//        portalUserDO = portalUserMapper.selectByPrimaryKey(233L);
        logger.info("=====portalUserDO:{}", JSON.toJSONString(portalUserDO));
    }

    @Test
    public void getObjTest(){
        Map params = new HashMap();
        params.put("userId", 10);
        Map userMapperObj = portalUserMapper.getObj(params);
        logger.info("=====userMapperObj:{}", JSON.toJSONString(userMapperObj));
        PortalUserDO portalUserDO = portalUserMapper.selectByPrimaryKey(10);
        logger.info("=====portalUserDO:{}", JSON.toJSONString(portalUserDO));
    }
    @Test
    public void getJavaTest(){
        int xxx  = ~5;
        logger.info("=====xxx:{}", xxx);
    }
}
