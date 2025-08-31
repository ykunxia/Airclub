package com.airclub.constant;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/8/29 下午7:55
 * Description:
 ***/
public enum DisplayEnum {

    Y("Y", "显示"),
    N("N", "不显示");

    DisplayEnum(String code, String describe) {
        this.code = code;
        this.describe = describe;
    }

    private String code;

    private String describe;

    public String getCode() {
        return code;
    }

    public String getDescribe() {
        return describe;
    }
}
