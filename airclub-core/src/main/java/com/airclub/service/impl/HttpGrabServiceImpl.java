package com.airclub.service.impl;

import com.airclub.service.HttpGrabService;
import com.airclub.util.HTTPUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/***
 * 网络信息抓取工具
 */
@Component(value = "httpGrabService" )
public class HttpGrabServiceImpl implements HttpGrabService {
    Logger logger = LoggerFactory.getLogger(HttpGrabServiceImpl.class);

    @Autowired
    HTTPUtils httpUtils;

    Map<String, String> serverInfoMap = new HashMap<>();

    // 无效IP
    final String INVALID_IP = "0.0.0.0";



    /***
     * 根据正则表达式抓取内容
     * @param urlString
     * @param regex
     * @return
     * @throws Exception
     */
    public String grabString(String urlString, String regex) throws Exception {
        String array;
        StringBuffer sb = new StringBuffer();
        URL url = new URL(urlString);
        HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
        BufferedReader reader = new BufferedReader(new InputStreamReader(urlConnection
                .getInputStream(), "utf8"));
        String line;
        while ((line = reader.readLine()) != null) {
            //regex:class="wea">(.+?)</p>
            Pattern p = Pattern.compile(regex);
            Matcher m = p.matcher(line);
            while (m.find()) {
                array = m.group(1);
                // 符合正则的数据追加到sb,并以逗号分割
                sb.append(array + ",");
            }
        }
        //sb转为字符串
        String arr = sb.toString();
        //字符串转为数组，以逗号为标记
        String[] s = arr.split("\\,");
        if (s.length == 0) {
            return null;
        }
        //取数组中倒数第7个数
        return (s[0]);
    }

    public String getClientIpAddress(HttpServletRequest request) {
        String ip;
        try {
            ip = request.getHeader("x-forwarded-for");
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_CLIENT_IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_X_FORWARDED_FOR");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
        }
        catch (Exception ex) {
            logger.error("===获取IP地址失败", ex);
            ip = "0.0.0.0";
        }
        return ip;
    }

    /***
     * 通过网络获取真实IP
     * @return
     */
    public String getServerIPAddress() {
        String ipAddress = "";
        if (null != MapUtils.getString(serverInfoMap, "ipAddress")) {
            ipAddress = MapUtils.getString(serverInfoMap, "ipAddress");
            return ipAddress;
        }
        ipAddress = getCip();
        return ipAddress;
    }

    public String getCip() {
        String ipAddress;
        try {

            RestTemplate restTemplate = httpUtils.getRestTemplate();
            String getIpServerUrl = "http://ip.cip.cc";
            ResponseEntity<String> responseEntity = restTemplate.getForEntity(getIpServerUrl, String.class);
            ipAddress = responseEntity.getBody();
            ipAddress = Pattern.compile("[^0-9][.]").matcher(ipAddress).replaceAll("").trim();
            if (!INVALID_IP.equalsIgnoreCase(ipAddress)) {
                String []ipAddressArr = ipAddress.split("\\.");
                if (ipAddressArr.length == 4) {
                    ipAddress = ipAddressArr[0] + "." + ipAddressArr[1] + "." + "*" + "." + ipAddressArr[3];
                }
                serverInfoMap.put("ipAddress", ipAddress);
            }
        }
        catch (Exception ex) {
            logger.error("===获取IP地址失败", ex);
            ipAddress = "0.0.0.0";
        }
        return ipAddress;
    }

    @Override
    public String getClientType(HttpServletRequest request) {
        StringBuffer clientType = new StringBuffer();
        String userAgent = request.getHeader("User-Agent");
        if (userAgent.contains("Android") || userAgent.contains("Linux")) {
            clientType.append("Android");
        }
        else if (userAgent.contains("iPhone")) {
            clientType.append("iPhone");
        }
        else if (userAgent.contains("iPad")) {
            clientType.append("iPad");
        }
        else if (userAgent.contains("Mac")) {
            clientType.append("Mac");
        }
        else if (userAgent.contains("Windows")) {
            clientType.append("Windows");
        }
        else {
            clientType.append("未知终端");
            logger.info("==未知终端类型：{}，sessionId:{}", userAgent, request.getSession().getId());
        }

        if (userAgent.contains("MicroMessenger")) {
            clientType.append("-WeChat");
        }
        else if (userAgent.contains("Chrome")) {
            clientType.append("-Chrome");
        }
        else if (userAgent.contains("Firefox")) {
            clientType.append("-Firefox");
        }
        else if (userAgent.contains("Postman")) {
            clientType.append("-Postman");
        }
        else if (userAgent.contains("ApiPOST")) {
            clientType.append("-ApiPOST");
        }
        else {
            clientType.append("未知平台");
            logger.info("==未知平台，sessionId:{}", request.getSession().getId());
        }
        return clientType.toString();
    }
}
