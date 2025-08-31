package com.airclub.job;

import com.airclub.service.RedisSingletonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@PropertySource("classpath:application.properties")
@Component
public class ScheduledJob {
    Logger logger = LoggerFactory.getLogger(ScheduledJob.class);

    @Autowired
    private RedisSingletonService redisService;

    /***
     * 加载的环境
     */
    @Value("${load.environment}")
    private String environment;


    String pattern = "yyyy-MM-dd HH:mm:ss";
    SimpleDateFormat sdf = new SimpleDateFormat(pattern);


    /***
     * 每5分钟执行一次
     */
    @Scheduled(cron = "${scheduled.job.cron.demo}")
    public void scheduled() {
        logger.info("=====>>>>>Time:{}", sdf.format(new Date()));
        logger.info("=====>>>>>使用environment:{}", environment);
    }
}
