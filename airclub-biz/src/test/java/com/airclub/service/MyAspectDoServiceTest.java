package com.airclub.service;

import com.airclub.pendant.ApplicationTests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class MyAspectDoServiceTest {

    Logger logger = LoggerFactory.getLogger(MyAspectDoServiceTest.class);

    @Autowired
    MyAspectDoService myAspectDoService;

    @Test
    public void testDoTransaction(){
        String result = myAspectDoService.doTransaction();
        logger.info("======result:{}", result);
    }
}
