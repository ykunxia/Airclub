//package com.airclub.pendant;
//
//import com.airclub.spring.SpringContext;
//import org.mybatis.spring.annotation.MapperScan;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.web.servlet.ServletComponentScan;
//import org.springframework.context.ConfigurableApplicationContext;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.scheduling.annotation.EnableScheduling;
//
//@EnableScheduling
//@SpringBootApplication
//@ComponentScan(basePackages = {"com.airclub", "com.airclub"})
//@MapperScan(basePackages = {"com.airclub.mapper"})
//@ServletComponentScan(basePackages = {"com.airclub"})
//public class Application {
//
//    static Logger logger = LoggerFactory.getLogger(Application.class);
//
//    public static void main(String[] args) {
//        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
//        SpringContext.setApplicationContext(context);
//        logger.info("===context:{}", context.getEnvironment().getPropertySources());
//    }
//}
