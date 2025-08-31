package com.airclub.service;

import com.airclub.common.SpringBootContent;
import com.airclub.pendant.ApplicationTests;
import com.airclub.util.FileUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.File;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTests.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FileUtilTest {
    Logger logger = LoggerFactory.getLogger(FileUtil.class);



    @Autowired
    public FileUtil fileUtil;

    @Test
    public void getFileListTest(){
        List<File> fileList =  fileUtil.getFileList("D:\\dev_tool\\IdeaProjects\\template-project\\zip-file");
        for(File file : fileList){
//            Date createDate = new SimpleDateFormat("yyyy-MM-dd").parse(file.ti);
            logger.info("==file=={}=={}", file.getName());
        }
    }

    @Test
    public void encryptAndZipTest() throws Exception {

        String path = SpringBootContent.rootPath + "\\zip-file\\";
        String ezipFileName = "20190603081000281_139_410782_286653122_013.ezip";
        String fileNameUrl = path + ezipFileName;
        String[] args = new String[]{fileNameUrl, "Pk$@0134", "Th#$0134"};
        String src = args[0];   //源文件路径，如：C:\test.log
        String key = args[1];   //加密密钥，如：123@test
        String iv = args[2];    //加密向量，如：abc#2019
        fileUtil.encryptAndZip(src, key, iv);
    }
}
