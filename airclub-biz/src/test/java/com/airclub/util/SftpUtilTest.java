package com.airclub.util;

import com.airclub.pendant.ApplicationTests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SftpUtilTest {

    @Autowired
    SftpUtil sftpUtil;

    @Test
    public void testUpload(){
        sftpUtil.init();
        sftpUtil.uploadFile("E://20190607224200723_139_410782_286653122_013.ezip", "/dd");
    }

}
