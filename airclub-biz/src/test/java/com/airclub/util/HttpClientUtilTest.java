package com.airclub.util;

import com.alibaba.fastjson.JSONObject;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpClientUtilTest {
    Logger logger = LoggerFactory.getLogger(HttpClientUtilTest.class);

    @Test
    public void testInvoke(){
        String requestAtion = "xxaction";
        JSONObject requestjson = new JSONObject();
        JSONObject reqHead = new JSONObject();
        JSONObject reqBody = new JSONObject();
        reqHead.put("action", requestAtion);
        reqBody.put("pageno", "1");
        reqBody.put("pagesize", "10");
        requestjson.put("head", reqHead);
        requestjson.put("body", reqBody);
        JSONObject paramJson = requestjson;
        String INTERFACE_URL = "http://xxx.xxx.cn/wsmp/interface";
        String requestMethod = "GET";
        logger.info("paramJson:{}", paramJson);
        JSONObject returnJson = HttpClientUtil.invoke(INTERFACE_URL,requestMethod, paramJson);
        logger.info("returnJson:{}", returnJson);

    }
}
