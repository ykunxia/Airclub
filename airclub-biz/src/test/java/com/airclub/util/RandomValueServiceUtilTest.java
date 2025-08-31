package com.airclub.util;

import com.airclub.pendant.ApplicationTests;
import com.airclub.service.RandomValueService;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RandomValueServiceUtilTest {

    static Logger logger = LoggerFactory.getLogger(RandomValueServiceUtilTest.class);

    @Autowired
    private RandomValueService randomValue;

    @Before
    public void bebore(){
        logger.info("===============before===========");
    }
    @After
    public void after(){
        logger.info("===============after===========");
    }

    @BeforeClass
    public static void beforeClass(){
        logger.info("===============beforeClass===========");
    }

    @AfterClass
    public static void afterClass(){
        logger.info("===============afterClass===========");
    }

    @Ignore
    public void ignore(){
        logger.info("===============ignore===========");
    }


    @Test
    public void testGetEmail() {
        for (int i = 0; i < 100; i++) {
            String email = randomValue.getRandomEmail(5, 10);
            logger.info("=====Email:{}", email);
        }
    }

    @Test
    public void testGetPersonalData1(){
        for (int i = 0; i < 10; i++){
            logger.info("===1=======================");
            logger.info("====随机个人信息：{}", randomValue.getRandomChineseName());
            logger.info("===1=======================");
            assertEquals(1,1);
        }
    }

    @Test
    public void testGetPersonalData2(){
        for (int i = 0; i < 1; i++){
            logger.info("===2=======================");
            logger.info("====随机个人信息：{}", randomValue.getRandomChineseName());
            logger.info("===2=======================");
            assertThat("nanjing", is("nanjing"));
        }
    }
}
