package com.airclub.service;

// An highlighted block
import com.airclub.pendant.ApplicationTests;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.text.SimpleDateFormat;
import java.util.Date;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FTPSTest {
    static Logger logger = LoggerFactory.getLogger(FTPSTest.class);

    @Autowired
    UpLoadService upLoadService;

    @Test
    public void putFileTest() {
        String localFilename = "C:\\Users\\lenovo\\Desktop\\temp\\20190603155000143_139_410782_286653122_013.ezip";
        String remoteFilename = "20190603155000143_139_410782_286653122_013.ezip";
        //示例：/RZSJ/20190603/21/32/
        String remoteDirectory;
        //Time Regex:yyyy-MM-dd HH:mm:ss
        String pattern;
        SimpleDateFormat sdf;
        Date dateNow = new Date();
        StringBuilder remoteDirSBuilder = new StringBuilder();
        remoteDirSBuilder.append("/RZSJ/");
        pattern = "yyyyMMdd/";
        sdf = new SimpleDateFormat(pattern);
        remoteDirSBuilder.append(sdf.format(dateNow));
        pattern = "HH/";
        sdf = new SimpleDateFormat(pattern);
        remoteDirSBuilder.append(sdf.format(dateNow));
        pattern = "mm/";
        sdf = new SimpleDateFormat(pattern);
        remoteDirSBuilder.append(sdf.format(dateNow));
        remoteDirectory = remoteDirSBuilder.toString();

        upLoadService.ftpsAuthDataUpLoad2(localFilename,remoteFilename,remoteDirectory);
        logger.info("==remoteDirectory==>{},==remoteFilename==>{}", remoteDirectory, remoteFilename);
    }

    @Test
    public void ftpsRemoteFileReName(){
        String remoteFilename = "20190603155000143_139_410782_286653122_013.log";
        String newFileName = "20190603155000143_139_410782_286653122_013.log.tmp";
        String remoteDirectory = "/RZSJ/20190603/18/14/";
        Boolean bl = upLoadService.ftpsRemoteFileReName(remoteFilename, newFileName, remoteDirectory);
        logger.info("=================ftpsRemoteFileReName=={}", bl);
    }
}