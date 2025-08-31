package com.airclub.service;

import com.airclub.core.ret.BaseException;

public interface CommonService {
    /***
     * 取登录（认证）用户ID
     * @return
     * @throws BaseException
     */
    Long getAuthUserId() throws BaseException;

    /***
     * 取登录（认证）用户名
     * @return
     * @throws BaseException
     */
    String getAuthUserName() throws BaseException;
}
