package com.airclub.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/6/8 下午2:18
 * Description:
 ***/
@Configuration
@ConditionalOnProperty(prefix = "redis.config", value = "enabled", matchIfMissing = true, havingValue = "true")
public class RedisPropertiesConfig {

    /***
     * 服务器IP地址
     */
    @Value("${redis.config.server.ip:}")
    private String redisServerAddress;

    /***
     * 端口
     */
    @Value("${redis.config.server.port:6379}")
    private int redisServerPort;

    /***
     * 密码
     */
    @Value("${redis.config.server.pwd:ztesoft}")
    private String redisServerPwd;

    /***
     * 连接实例的最大连接数
     */
    @Value("${redis.config.server.max.active:1024}")
    private int redisMaxActive;

    /***
     * 控制一个pool最多有多少个状态为idle(空闲的)的jedis实例，默认值也是8。
     */
    @Value("${redis.config.server.max.idle:200}")
    private int redisMaxIdle;

    /***
     * 等待可用连接的最大时间，单位毫秒，默认值为-1，表示永不超时。如果超过等待时间，则直接抛出JedisConnectionException
     */
    @Value("${redis.config.server.max.wait:1000}")
    private int redisMaxWait;

    /***
     * 连接超时的时间
     */
    @Value("${redis.config.server.timeout:1000}")
    private int redisTimeOut;

    /***
     * 在borrow一个jedis实例时，是否提前进行validate操作；如果为true，则得到的jedis实例均是可用的；
     */
    @Value("${redis.config.server.test.borrow:true}")
    private boolean redisTestOnBorrow;

    public String getRedisServerAddress() {
        return redisServerAddress;
    }

    public int getRedisServerPort() {
        return redisServerPort;
    }

    public String getRedisServerPwd() {
        return redisServerPwd;
    }

    public int getRedisMaxActive() {
        return redisMaxActive;
    }

    public int getRedisMaxIdle() {
        return redisMaxIdle;
    }

    public int getRedisMaxWait() {
        return redisMaxWait;
    }

    public int getRedisTimeOut() {
        return redisTimeOut;
    }

    public boolean isRedisTestOnBorrow() {
        return redisTestOnBorrow;
    }
}
