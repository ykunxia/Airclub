package com.airclub.service.impl;

import com.airclub.service.RedisSingletonService;
import com.airclub.util.RedisUtil;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Service(value = "RedisSingletonServiceA")
public class RedisSingletonServiceImpl implements RedisSingletonService {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    private Jedis jedis;

    /**
     * 连接redis服务器
     */
    public void connectRedis() {
        jedis = RedisUtil.getJedis();
    }

    @Override
    public String setValue(String key, String keyValue) {
        connectRedis();
        if (jedis != null) {
            return jedis.set(key, keyValue);
        }
        else {
            return "null";
        }
    }

    @Override
    public String getValue(String key) {
        connectRedis();
        if (jedis != null) {
            return jedis.get(key);
        }
        else {
            return "null";
        }
    }

    @Override
    public Boolean del(String key) {
        connectRedis();
        return jedis.del(key) > 0;
    }

    @Test
    /**
     * redis操作字符串
     */
    public void testString() {
        connectRedis();
        //添加数据
        jedis.set("name", "youcong");
        logger.info(jedis.get("name"));
        //拼接字符串
        jedis.append("name", ".com");
        logger.info(jedis.get("name"));
        //删除数据
        Long ll = jedis.del("names");
        logger.info(jedis.get("name") + ",==ll:" + ll);
        //设置多个键值对
        jedis.mset("name", "liminzhi", "age", "22", "sex", "man");
        //加1操作
        jedis.incr("age");
        logger.info(jedis.get("name") + "-" + jedis.get("age") + "-" + jedis.get("sex"));
    }
    /**
     * redis操作map集合
     */
    public void testMap() {
        //添加数据
        Map<String, String> map = new HashMap<String, String>();
        map.put("name", "yc");
        map.put("age", "22");
        map.put("sex", "man");
        jedis.hmset("user", map);
        //取出users中的Name,执行结果:[minxr]-->注意结果是一个泛型的List
        //第一个参数是存入redis中map对象的key,后面跟的是放入map中对象的key,后面的key可以是多个，是可变的
        List<String> rsmap = jedis.hmget("user", "name", "age", "sex");
        logger.info("rsmap:{}", rsmap);
        //删除map中的某个键值
        jedis.hdel("user", "age");
        //因为删除了，所以返回的是Null
        logger.info("jedis.hmget:{}", jedis.hmget("user", "age"));
        //返回key为user的键中存放的值的个数2
        logger.info("jedis.hlen:{}", jedis.hlen("user"));
        //是否存在key为user的记录，返回true
        logger.info("jedis.exists:{}", jedis.exists("user"));
        //返回map对象中的所有key
        logger.info("jedis.hkeys:{}", jedis.hkeys("user"));
        //返回map对象中的所有value
        logger.info("jedis.hvals:{}", jedis.hvals("user"));

        Iterator<String> iter = jedis.hkeys("user").iterator();
        while (iter.hasNext()) {
            String key = iter.next();
            logger.info(key + ":" + jedis.hmget("user", key));
        }

    }
    /**
     * redis操作List集合
     */
    public void testList() {
        //开始前，先移除所有的内容
        jedis.del("java framework");
        logger.info("jedis.lrange:{}", jedis.lrange("java framework", 0, -1));

        //先向key java framework 中存放三条数据
        jedis.lpush("java framework", "spring");
        jedis.lpush("java framework", "struts");
        jedis.lpush("java framework", "hibernate");

        //再取出所有数据jedis.lrange是按范围取出
        //第一个是key,第二个是起始位置，第三个是结束位置，jedis.llen获取长度 -1表示取得所有
        logger.info("jedis.lrange:{}", jedis.lrange("java framework", 0, -1));

        jedis.del("java framework");
        jedis.rpush("java framework", "spring");
        jedis.rpush("java framework", "struts");
        jedis.rpush("java framework", "hibernate");
        logger.info("jedis.lrange:{}", jedis.lrange("java framework", 0, -1));


    }
    /**
     * redis操作set集合
     */
    public void testSet() {
        //添加
        jedis.sadd("user", "liuling");
        jedis.sadd("user", "xinxin");
        jedis.sadd("user", "ling");
        jedis.sadd("user", "zhangxinxin");
        jedis.sadd("user", "who");

        //删除
        jedis.srem("user", "who");
        //获取所有加入的value
        logger.info("jedis.smembers:{}", jedis.smembers("user"));
        //判断who是否是user集合的元素
        logger.info("jedis.sismember:{}", jedis.sismember("user", "who"));
        logger.info(jedis.srandmember("user"));
        //返回集合的元素个数
        logger.info("jedis.scard:{}", jedis.scard("user"));
    }
    /**
     * redis排序
     */
    public void testSort() {
        //jedis 排序
        //注意，此处的rpush和lpush是List的操作。是一个双向链表（但从表现来看的)
        //先清除数据，再加入数据进行测试
        jedis.del("a");
        jedis.rpush("a", "1");
        jedis.lpush("a", "6");
        jedis.lpush("a", "3");
        jedis.lpush("a", "9");
        logger.info("jedis.lrange:{}", jedis.lrange("a", 0, -1));
        //[1,3,6,9] //输入排序后结果
        logger.info("jedis.sort:{}", jedis.sort("a"));
        logger.info("jedis.lrange:{}", jedis.lrange("a", 0, -1));
    }

    /**
     * redis连接池
     */
    public void testRedisPool() {
        RedisUtil.getJedis().set("newname", "test");
        logger.info(RedisUtil.getJedis().get("newname"));
    }

    @Test
    public void tt() {
        connectRedis();
        testSort();
    }
}
