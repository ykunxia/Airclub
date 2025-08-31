package com.airclub.util;

import java.util.regex.Pattern;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/1/31 16:14
 * Description:
 ***/
public class CoreUtils {
    /***
     * 判断是否是数字
     * 正、负数，可以带小数点
     * @param str
     * @return
     */
    public static boolean isNumeric(String str){
//        Pattern pattern = Pattern.compile("^[-\\+]?[.\\d]*$");
        Pattern pattern = Pattern.compile("-?[0-9]+.?[0-9]*");
        return pattern.matcher(str).matches();
    }
}
