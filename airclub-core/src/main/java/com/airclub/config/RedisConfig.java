package com.airclub.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/6/8 下午2:11
 * Description:
 ***/

@Configuration
@ConditionalOnProperty(prefix = "redis.config", value = "enabled", matchIfMissing = true, havingValue = "true")
public class RedisConfig {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired(required = false)
    RedisPropertiesConfig redisPropertiesConfig;

    /***
     * redis 连接池
     */
    JedisPool jedisPool;

    /**
     * 获取Jedis实例
     */
    @Bean
    public Jedis getJedis() {
        Jedis resource = null;
        try {
            if (null == jedisPool) {
                jedisPool = getRedisPool();
            }
            if (jedisPool != null) {
                resource = jedisPool.getResource();
            }
        } catch (Exception e) {
            logger.error("====RedisConExceptin=={}", e.getMessage());
            return null;
        }
        return resource;
    }

    /**
     * redis配置
     * @return
     */
    @Bean("redisPool")
    public JedisPool getRedisPool() {
        if (null != jedisPool) {
            return jedisPool;
        }
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(redisPropertiesConfig.getRedisMaxActive());
        config.setMaxIdle(redisPropertiesConfig.getRedisMaxIdle());
        config.setMaxWaitMillis(redisPropertiesConfig.getRedisMaxWait());
        config.setTestOnBorrow(redisPropertiesConfig.isRedisTestOnBorrow());
        jedisPool = new JedisPool(config, redisPropertiesConfig.getRedisServerAddress(), redisPropertiesConfig.getRedisServerPort(), redisPropertiesConfig.getRedisTimeOut(), redisPropertiesConfig.getRedisServerPwd());
        return jedisPool;
    }

    /**
     * 自定义缓存管理器
     */
    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory factory) {
        RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig();
        // 设置缓存的默认过期时间，也是使用Duration设置
        config = config.entryTtl(Duration.ofMinutes(2))
                // 不缓存空值
                .disableCachingNullValues();
        // 设置一个初始化的缓存空间set集合
        Set<String> cacheNames = new HashSet<>();
        cacheNames.add("car");
        cacheNames.add("distributor");

        // 对每个缓存空间应用不同的配置
        ConcurrentHashMap<String, RedisCacheConfiguration> configMap = new ConcurrentHashMap<>();
        //有效期6分钟自定义缓存时间
        configMap.put("car", config.entryTtl(Duration.ofMinutes(6L)));
        //永久 key1 的有效期是永久的
        configMap.put("distributor", config);
        // 使用自定义的缓存配置初始化一个cacheManager
        RedisCacheManager cacheManager = RedisCacheManager.builder(factory)
                //注意这两句的调用顺序，需要先初始化缓存名称，再初始化其它的配置。
                .initialCacheNames(cacheNames)
                .withInitialCacheConfigurations(configMap)
                .build();
        return cacheManager;
    }
}
