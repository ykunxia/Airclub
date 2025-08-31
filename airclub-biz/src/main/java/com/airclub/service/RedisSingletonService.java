package com.airclub.service;

public interface RedisSingletonService {

    /***
     * 设值
     * @param key
     * @param keyValue
     * @return
     */
    String setValue(String key, String keyValue);

    /***
     * 取值
     * @param key
     * @return
     */
    String getValue(String key);

    /***
     * 删除
     * @param key
     * @return
     */
    Boolean del(String key);
}
