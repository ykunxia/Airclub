package com.airclub.service;

import com.airclub.constant.SmsInfoEnum;
import com.airclub.core.ret.BaseException;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/1/28 下午1:12
 * Description: 手机短信服务
 ***/
public interface SmsService {

    /***
     * 发送手机短信，手机验证码
     * @param accNbr
     * @param paramArray
     * @param smsInfoEnum
     * @return
     */
    boolean sendVerificationCodeSms(String accNbr, String[] paramArray, SmsInfoEnum smsInfoEnum) throws BaseException;
}
