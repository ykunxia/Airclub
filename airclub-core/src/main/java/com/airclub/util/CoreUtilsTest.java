package com.airclub.util;

import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/12/29 上午10:17
 * Description:
 ***/
public class CoreUtilsTest {

    static Logger logger = LoggerFactory.getLogger(CoreUtilsTest.class);

    public static void main(String[] args) {
        try {
            String filePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-biz/target/准考证2021123090.pdf";
            List<String> imagePathList = PDFUtils.pdf2Pic(filePath, "/Users/liminzhi/tmp/test/11/", "12857584447386337291_", 3F, 0F);
            logger.info("========imagePathList:{}", JSON.toJSONString(imagePathList));
        }
        catch (Exception exception) {
            logger.error("======Exception=======", exception);
        }
    }
}
