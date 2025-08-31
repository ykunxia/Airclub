package com.airclub.service;

import javax.servlet.http.HttpServletRequest;

public interface HttpGrabService {

    /***
     * 根据正则表达式抓取内容
     * @param urlString
     * @param regex
     * @return
     * @throws Exception
     */
    String grabString(String urlString, String regex) throws Exception;

    /***
     * 查询服务器IP
     * @return
     */
    String getServerIPAddress();

    /***
     * 获取公网IP
     * @return
     */
    String getCip();

    /***
     * 查询客服端IP
     * @param request
     * @return
     */
    String getClientIpAddress(HttpServletRequest request);

    /***
     * 判断终端类型
     * @param request
     * @return
     */
    String getClientType(HttpServletRequest request);
}
