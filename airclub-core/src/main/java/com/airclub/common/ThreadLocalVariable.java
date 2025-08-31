package com.airclub.common;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecould.com
 * Date:2020/8/10 10:15
 * Description:共用的常量
 ***/
public enum ThreadLocalVariable {
    USER_ID,
    USER_CODE,
    USER_NAME,
    LOGIN_IP,
    STAFF_ID,
    STAFF_CODE,
    STAFF_NAME,
    STAFF_JOB_ID,
    DEFAULT_ORG_ID,
    DEFAULT_ORG_CODE,
    ORG_ID,
    ORG_NAME,
    AREA_ID,
    AREA_NAME,
    JOB_ID,
    SP_ID,
    JOB_CODE,
    ORG_CODE,
    AREA_CODE,
    LOGIN_FAIL,
    LOGIN_DATE,
    EMAIL,
    PHONE,
    IS_ADMIN,
    ACCESS_TOKEN,
    REFRESH_TOKEN,
    AZURE_AD_TOKEN;

    private ThreadLocalVariable() {
    }
}