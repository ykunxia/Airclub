package com.airclub.util;

import com.airclub.pendant.ApplicationTests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FtpUtilTest {

    Logger logger = LoggerFactory.getLogger(FtpUtilTest.class);

    @Autowired
    FtpUtil ftpUtil;

    @Value("${defalut.language:unknow}")
    private String language;

    @Value("${sms.isCgProxy:true}")
    private Boolean isCgPorxy;

    @Test
    public void testUpload(){
        ftpUtil.init();
        ftpUtil.uploadFile("E://20190607224200723_139_410782_286653122_013.ezip", "");
    }

    @Test
    public void testLanguage() {
        logger.info("===language==={}", language);
        logger.info("===isCgPorxy==={}", isCgPorxy);
    }
}
