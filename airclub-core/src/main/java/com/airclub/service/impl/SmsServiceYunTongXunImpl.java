package com.airclub.service.impl;

import com.airclub.constant.SmsInfoEnum;
import com.airclub.core.ret.BaseException;
import com.airclub.service.SmsService;
import com.cloopen.rest.sdk.BodyType;
import com.cloopen.rest.sdk.CCPRestSmsSDK;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/1/28 下午1:15
 * Description:
 ***/
@Component("smsServiceYunTongXun")
public class SmsServiceYunTongXunImpl implements SmsService {
    Logger logger = LoggerFactory.getLogger(SmsServiceYunTongXunImpl.class);

    /***
     * 容联云
     */
    // 生产环境请求地址：app.cloopen.com
    final static String SERVER_ID = "app.cloopen.com";
    final static String SERVER_PORT = "8883";

    //主账号,登陆云通讯网站后,可在控制台首页看到开发者主账号ACCOUNT SID和主账号令牌AUTH TOKEN
    @Value("${sms.server.yun-tong-xun.account.sid:8aaf0708751c249f017521d4439d028b}")
    private String accountSid;
    @Value("${sms.server.yun-tong-xun.account.token:16c6328dfef94f948e88e6cf789ca5d8}")
    private String accountToken;

    @Override
    public boolean sendVerificationCodeSms(String accNbr, String[] paramArray, SmsInfoEnum smsInfoEnum) throws BaseException {
//        if (accNbr.length() > 8) {
////            throw new BaseException(400, "验证码超出同模板同号码天发送上限");
//            return true;
//        }
        CCPRestSmsSDK sdk = new CCPRestSmsSDK();
        sdk.init(SERVER_ID, SERVER_PORT);
        sdk.setAccount(accountSid, accountToken);
        sdk.setAppId(smsInfoEnum.getAppId());
        sdk.setBodyType(BodyType.Type_JSON);
        Map<String, Object> result = sdk.sendTemplateSMS(accNbr, smsInfoEnum.getTemplateId(), paramArray);
        if("000000".equals(result.get("statusCode"))){
            //正常返回输出data包体信息（map）
            Map<String,Object> data = (HashMap<String, Object>) result.get("data");
            Set<String> keySet = data.keySet();
            for(String key:keySet){
                Object object = data.get(key);
                if (logger.isInfoEnabled()) {
                    logger.info("======={}={}", key, object);
                }
            }
            return true;
        }
        else {
            //异常返回输出错误码和错误信息
            logger.error("错误码={} 错误信息={}", result.get("statusCode"), result.get("statusMsg"));
            throw new BaseException(MapUtils.getString(result, "statusMsg"));
        }
    }
}
