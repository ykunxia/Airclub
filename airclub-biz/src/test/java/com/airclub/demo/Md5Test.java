package com.airclub.demo;

import com.airclub.util.AesUtil;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/4/7 16:02
 * Description:
 ***/
public class Md5Test {
    public static void main(String[] args) throws Exception {
        // 密码解密
        String jmString = AesUtil.aesDecrypt("8iwxvbrgOQFzWakW9cPUoQ==", "abcdefgabcdefg12");
        System.out.println(jmString);
    }
}
