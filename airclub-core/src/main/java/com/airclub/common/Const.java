package com.airclub.common;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecould.com
 * Date:2020/8/10 10:15
 * Description:共用的常量
 ***/
public class Const {
    public static final String SUCCESS = "success";
    public static final String FAILED = "failed";

    /***
     * 公共错误码
     */
    public enum ErrorCodeEnum {
        PARAM_ERROR("参数错误", "400"),
        UNKNOWN("丢失", "U");
        // 描述
        private String describe;

        private String errorCode;

        // 构造方法
        ErrorCodeEnum(String describe, String errorCode) {
            this.describe = describe;
            this.errorCode = errorCode;
        }

        // 普通方法
        public static ErrorCodeEnum getErrorCodeEnum(String errorCode) {
            for (ErrorCodeEnum errorCodeEnum : ErrorCodeEnum.values()) {
                if (errorCodeEnum.getErrorCode().equalsIgnoreCase(errorCode)) {
                    return errorCodeEnum;
                }
            }
            return ErrorCodeEnum.UNKNOWN;
        }

        // 普通方法
        public static String getName(String errorCode) {
            for (ErrorCodeEnum errorCodeEnum : ErrorCodeEnum.values()) {
                if (errorCodeEnum.getErrorCode().equalsIgnoreCase(errorCode)) {
                    return errorCodeEnum.describe;
                }
            }
            return ErrorCodeEnum.UNKNOWN.describe;
        }

        public String getDescribe() {
            return describe;
        }

        public String getErrorCode() {
            return errorCode;
        }
    }

    public Const() {
    }
}