package com.airclub.util;

import com.cloopen.rest.sdk.BodyType;
import com.cloopen.rest.sdk.CCPRestSmsSDK;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2020/10/13 20:23
 * Description:
 ***/
public class SmsUtils {



    /***
     * 容联云
     */
    // 生产环境请求地址：app.cloopen.com
    final static String SERVER_ID = "app.cloopen.com";
    final static String SERVER_PORT = "8883";
    //主账号,登陆云通讯网站后,可在控制台首页看到开发者主账号ACCOUNT SID和主账号令牌AUTH TOKEN
    final static String ACCOUNT_SID = "8aaf0708751c249f017521d4439d028b";
    final static String ACCOUNT_TOKEN = "16c6328dfef94f948e88e6cf789ca5d8";
    //请使用管理控制台中已创建应用的APPID
    final static String APP_ID = "8aaf07087e7b9872017e9556ccad04d6";

    public static boolean sendSms(String mobile, String templateId, String[] datas) {
        CCPRestSmsSDK sdk = new CCPRestSmsSDK();
        sdk.init(SERVER_ID, SERVER_PORT);
        sdk.setAccount(ACCOUNT_SID, ACCOUNT_TOKEN);
        sdk.setAppId(APP_ID);
        sdk.setBodyType(BodyType.Type_JSON);
        Map<String, Object> result = sdk.sendTemplateSMS(mobile, templateId, datas);
        if("000000".equals(result.get("statusCode"))){
            //正常返回输出data包体信息（map）
            Map<String,Object> data = (HashMap<String, Object>) result.get("data");
            Set<String> keySet = data.keySet();
            for(String key:keySet){
                Object object = data.get(key);
                System.out.println(key +" = "+object);
            }
            return true;
        }
        else {
            //异常返回输出错误码和错误信息
            System.out.println("错误码=" + result.get("statusCode") +" 错误信息= "+result.get("statusMsg"));
        }
        return false;
    }
    public static void main(String []args) {
//        String[] datas = {"变量1","变量2"};
        String[] datas = {"123456"};
        sendSms("18625175905", "1160165", datas);
//        //生产环境请求地址：app.cloopen.com
//        String serverIp = "app.cloopen.com";
//        //请求端口
//        String serverPort = "8883";
//        //主账号,登陆云通讯网站后,可在控制台首页看到开发者主账号ACCOUNT SID和主账号令牌AUTH TOKEN
//        String accountSId = "8aaf0708751c249f017521d4439d028b";
//        String accountToken = "16c6328dfef94f948e88e6cf789ca5d8";
//        //请使用管理控制台中已创建应用的APPID
//        String appId = "8aaf0708751c249f017521d4447e0291";
//        CCPRestSmsSDK sdk = new CCPRestSmsSDK();
//        sdk.init(serverIp, serverPort);
//        sdk.setAccount(accountSId, accountToken);
//        sdk.setAppId(appId);
//        sdk.setBodyType(BodyType.Type_JSON);
//        String to = "18625175905";
//        String templateId= "1";
//        String[] datas = {"变量1","变量2"};
//        String subAppend="1234";  //可选 扩展码，四位数字 0~9999
//        String reqId="fadfafas";  //可选 第三方自定义消息id，最大支持32位英文数字，同账号下同一自然天内不允许重复
//        //HashMap<String, Object> result = sdk.sendTemplateSMS(to,templateId,datas);
//        try {
//            HashMap<String, Object> result = sdk.sendTemplateSMS(to,templateId,datas);
//            if("000000".equals(result.get("statusCode"))){
//                //正常返回输出data包体信息（map）
//                Map<String,Object> data = (HashMap<String, Object>) result.get("data");
//                Set<String> keySet = data.keySet();
//                for(String key:keySet){
//                    Object object = data.get(key);
//                    System.out.println(key +" = "+object);
//                }
//            }else {
//                //异常返回输出错误码和错误信息
//                System.out.println("错误码=" + result.get("statusCode") +" 错误信息= "+result.get("statusMsg"));
//            }
//        }
//        catch (Exception ex) {
//            System.out.println("=========ex:" + ex.getMessage());
//        }
    }
}
