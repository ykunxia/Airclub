package com.airclub.service;

public interface RandomValueService {

    /***
     * 生成随机数字字符串，不能以0开头
     * @param length
     * @return
     */
    String getRandomString(int length);

    /***
     * 生成一个中国人习惯的姓名
     * @return
     */
    String getRandomChineseName();

    /***
     * 生成随机年龄
     * @param minAge
     * @param maxAge
     * @return
     */
    int getRandomAge(int minAge, int maxAge);

    /****
     * 一定范围内的随机生成一个Long
     * @param maxLong
     * @return
     */
    long nextLong(long maxLong);

    /***
     * 返回Email
     * @param lMin 最小长度
     * @param lMax 最大长度
     */
    String getRandomEmail(int lMin, int lMax);

    /***
     * 返回随机手机号码
     * @return
     */
    String getRandomTel();

    /****
     * 根据[索引]生成总长度为16的数字串
     * 时间戳截取指定长度，保留后面，长度：（16 - seqValue字符长 - 2位随机字符长度）
     * getTime().+orderId+2  = 16
     * @param seqValue
     * @return
     */
    String getSeqNbr(Long seqValue);
}
