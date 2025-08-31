package com.airclub.util;

import com.alibaba.fastjson.JSONObject;
import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpClientUtil {

    /***
     * 调用http接口，对传过的参数没有特别的要求
     * @param url
     * @param requestMethod
     * @param json
     * @return
     */
    public static JSONObject invoke(String url, String requestMethod,
                                    JSONObject json) {
        HttpURLConnection http = null;
        JSONObject retJsonObject = new JSONObject();
        JSONObject head = new JSONObject();
        retJsonObject.put("HEAD", head);
        head.put("retFlag", "-1");
        try {
            System.setProperty("jsse.enableSNIExtension", "false");

            URL urlGet = new URL(url);
            http = (HttpURLConnection) urlGet.openConnection();
            http.setRequestMethod(requestMethod); // 必须是get方式请求
            // http.setRequestProperty("Content-Type",
            // "application/x-www-form-urlencoded");
            http.setRequestProperty("Content-type", "text/html");
            http.setRequestProperty("Accept-Charset", "utf-8");
            http.setRequestProperty("contentType", "utf-8");
            http.setDoOutput(true);
            http.setDoInput(true);
            System.setProperty("sun.net.client.defaultConnectTimeout", "30000"); // 连接超时30秒
            System.setProperty("sun.net.client.defaultReadTimeout", "30000"); // 读取超时30秒
            // post信息
            if (json != null) {
                OutputStream os = http.getOutputStream();
                os.write(json.toString().getBytes("utf-8"));
                os.close();
            }
            http.connect();
            InputStream is = http.getInputStream();
            String message = IOUtils.toString(is, "utf-8");
            return JSONObject.parseObject(message);
        }
        catch (Exception e) {
            retJsonObject.put("error", e.getMessage() + e.getLocalizedMessage()
                    + e.getCause().toString());
        }
        finally {
            if (http != null) {
                http.disconnect();
            }
        }
        return retJsonObject;
    }

}
