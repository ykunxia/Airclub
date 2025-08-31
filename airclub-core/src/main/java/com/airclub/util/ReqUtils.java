package com.airclub.util;


import com.airclub.spring.SpringContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import java.util.regex.Pattern;

/***
 * Request 工具类
 */
public class ReqUtils {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    private static ReqUtils reqUtils;

    /***
     * 单例模式
     * @return
     */
    public static ReqUtils getInstance() {
        if (null == reqUtils) {
            reqUtils = new ReqUtils();
        }
        return reqUtils;
    }

    /***
     * Rest请求
     */
    RestTemplate restTemplate;

    @PostConstruct
    private void init() {
        restTemplate = SpringContext.getBean(RestTemplate.class);
    }

    /***
     * 通过网络获取提供服务的真实IP
     * @return
     */
    public String getIPAddress() {
        String getIpServerUrl = "http://ip.cip.cc";
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(getIpServerUrl, String.class);
        String ipAddress = responseEntity.getBody();
        ipAddress = Pattern.compile("[^0-9][.]").matcher(ipAddress).replaceAll("").trim();
        return ipAddress;
    }
}
