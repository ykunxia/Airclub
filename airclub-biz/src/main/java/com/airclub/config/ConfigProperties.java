package com.airclub.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/***
 * 统一读取配置
 * Author:liminzhi
 * E-mail:
 * Date:2021/1/10 17:00
 * Description:
 ***/
@Configuration
public class ConfigProperties {

    // session过期时间，单位是秒，默认600秒（10分钟）
    @Value("${app.server.session.max.inactive.interval.timeout:600}")
    int sessionMaxInactiveInterval;

    @Value("${aes.encrypt.keyword:abcdefgabcdefg12}")
    String aesKeyWorld;

    @Value("${default.password:1234567}")
    String defaultPassWord;

    /****
     * 保存（处理）精度
     */
    @Value("${currency.save.precision:4}")
    Long currencySavePrecision;

    /***
     * 显示精度
     */
    @Value("${currency.show.precision:2}")
    Long currencyShowPrecision;

    /***
     * 精度处理方式
     * 1- 四舍五入
     * 2- 截位
     * 3- 智能截位
     * 4- 向上取整
     */
    @Value("${transfer.model:2}")
    Long transferModel;

    public Long getTransferModel() {
        return transferModel;
    }

    public Long getCurrencySavePrecision() {
        return currencySavePrecision;
    }

    public Long getCurrencyShowPrecision() {
        return currencyShowPrecision;
    }

    public int getSessionMaxInactiveInterval() {
        return sessionMaxInactiveInterval;
    }

    public void setSessionMaxInactiveInterval(int sessionMaxInactiveInterval) {
        this.sessionMaxInactiveInterval = sessionMaxInactiveInterval;
    }

    public String getAesKeyWorld() {
        return aesKeyWorld;
    }

    public void setAesKeyWorld(String aesKeyWorld) {
        this.aesKeyWorld = aesKeyWorld;
    }

    public String getDefaultPassWord() {
        return defaultPassWord;
    }

    public void setDefaultPassWord(String defaultPassWord) {
        this.defaultPassWord = defaultPassWord;
    }
}
