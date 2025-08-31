package com.airclub.listener;

import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Formatter;
import java.util.Locale;

import com.airclub.common.SpringBootContent;
import com.airclub.util.ACDateUtils;
import com.alibaba.fastjson.JSON;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;
import redis.clients.jedis.Jedis;

@Component
public class ApplicationListenerCustom implements ApplicationListener<ContextRefreshedEvent> {

    Logger logger = LoggerFactory.getLogger(ApplicationListenerCustom.class);

    @Value("${load.environment}")
    private String environment;

    @Autowired(required = false)
    private Jedis jedis;

    /***
     * 当Spring容器初始化完成后就会执行该方法
     * @param event
     */
    @SneakyThrows
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        logger.info("===初始化...");
        logger.info("===加载的环境:{}", environment);
        logger.info("===加载的默认语言:{}", Locale.getDefault());
        logger.info("===加载的默认国家编码:{}", Locale.getDefault().getISO3Country());

        InetAddress address = InetAddress.getLocalHost(); // 获得当前主机地址
        String sIP = address.getHostAddress(); // 获得IP地址
        if (StringUtils.isNotBlank(sIP)) {
            logger.info("===加载的服务器IP地址:{}", sIP);
        }
        Enumeration<NetworkInterface> networkInterfaceEnumeration = NetworkInterface.getNetworkInterfaces();
        logger.info("===networkInterfaceEnumeration:{}", JSON.toJSONString(networkInterfaceEnumeration));
        while (networkInterfaceEnumeration.hasMoreElements()) {
            NetworkInterface networkInterface = networkInterfaceEnumeration.nextElement();
            logger.info("===networkInterface:{}", JSON.toJSONString(networkInterface));
        }
        // 获得网络接口
        NetworkInterface ni = NetworkInterface.getByInetAddress(address);
        // 获得硬件的MAC地址
        byte[] mac = ni.getHardwareAddress();
        String sMAC = "";
        if (null != mac) {
            Formatter formatter = new Formatter();
            for (int i = 0; i < mac.length; i++) {
                // 组合成MAC的字符串
                sMAC = formatter.format(Locale.getDefault(), "%02X%s", mac[i], (i < mac.length - 1) ? "-" : "").toString();
            }
            logger.info("===加载的服务器MAC地址:{}", sMAC);
        }
        else {
            logger.info("===加载的服务器MAC地址:{}", "null");
        }

        if (jedis != null) {
            String redisKey = "SERVER:START-TIME:" + (null != sMAC ? sMAC : sIP);
            String redisKeyValue = "服务启动时间：" + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME);
            // 过期时间，单位秒 - 24小时
            int expireSecond = 86400;

            String redisSetReturn;
            redisSetReturn = jedis.set(redisKey, redisKeyValue);
            logger.info("===jedis.set:{}", redisSetReturn);
            // 设置session的过期时间 时间单位是秒
            long setExpire = jedis.expire(redisKey, expireSecond);
            logger.info("===jedis.expire:{}", setExpire);

            redisKeyValue = "中华人民共和国";
            // NX是不存在时才set， XX是存在时才set， EX是秒，PX是毫秒
            redisSetReturn = jedis.set(redisKey, redisKeyValue, "NX", "EX", expireSecond);
            logger.info("===jedis.set2:{}", redisSetReturn);
            redisSetReturn = jedis.get(redisKey);
            logger.info("===jedis.get:{}", redisSetReturn);

        }
        try {
            SpringBootContent.rootPath = ResourceUtils.getURL("").getPath();
            File path = new File(SpringBootContent.rootPath);
            SpringBootContent.rootPath = path.getAbsolutePath();
            if (path.exists()) {
                logger.info("===根目录存在,{}", SpringBootContent.rootPath);
            }
            else {
                logger.info("===根目录不存在,根目录:{}", SpringBootContent.rootPath);
            }
        }
        catch (Exception ex) {
            logger.error("系统初始化操作失败：{}", ex.getMessage());
        }
    }
}
