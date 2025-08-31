package com.airclub.pendant;


import com.airclub.service.HttpGrabService;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.context.support.WebApplicationContextUtils;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@EnableSwagger2
@EnableScheduling
@SpringBootApplication(scanBasePackages = {"com.airclub", "com.airclub"}
        ,exclude = {})
//@ComponentScan(basePackages = {"com.airclub", "com.airclub"})
@MapperScan(basePackages = {"com.airclub.mapper"})
@ServletComponentScan(basePackages = {"com.airclub"})
public class TestApplication extends SpringBootServletInitializer {
    static Logger logger = LoggerFactory.getLogger(TestApplication.class);

    // HTTP工具服务
    @Autowired
    HttpGrabService httpGrabService;

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder springApplicationBuilder) {
        return springApplicationBuilder.sources(TestApplication.class);
    }
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(TestApplication.class, args);
        logger.info("===context:{}", context.getEnvironment().getPropertySources());
    }
    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        super.onStartup(servletContext);
        SpringContext.setApplicationContext(WebApplicationContextUtils.getRequiredWebApplicationContext(servletContext));

        // 触发定时任务
        cronTask();
    }

    /***
     * 每30秒执行一次
     */
    public void cronTask() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                logger.info("=====>>>>>getCip=Time:{}", ACDateUtils.getInstance().getCurrentDate());
                httpGrabService = SpringContext.getBean("httpGrabService", HttpGrabService.class);
                logger.info("=====>>>>>getCip:{}", httpGrabService.getCip());
            }
        };
        ScheduledExecutorService service = Executors.newSingleThreadScheduledExecutor();
        service.scheduleAtFixedRate(runnable, 0, 30, TimeUnit.MINUTES);
    }
}