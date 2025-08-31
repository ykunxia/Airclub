package com.airclub.config;


import com.airclub.interceptor.LoginInterceptor;
import com.airclub.listener.MySessionListener;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import javax.servlet.MultipartConfigElement;
import javax.servlet.http.HttpSessionListener;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    static Logger logger = LoggerFactory.getLogger(WebConfig.class);

    @Value("${defalut.language}")
    private String defaultLang;

    @Value("${app.security.develop-mode:false}")
    private boolean isDevelopMode;

    /***
     * 判断登录信息的拦截器
     */
    @Autowired
    LoginInterceptor loginInterceptor;

    @Value("${attach.upload.max.file.size}")
    String attachMaxFileSize;

    @Value("${attach.upload.max.request.size}")
    String attachMaxRequestSize;

    /***
     * 国际化配置
     * 添加区域信息解析器
     * @return
     */
    @Bean("localeResolver")
    public LocaleResolver localeResolver() {
        Locale locale = Locale.CHINESE;
        if (StringUtils.isBlank(defaultLang)) {
            logger.warn("===未配置国际化默认语言");
            //默认语言
            Locale.setDefault(locale);
            return new MyLocaleResolver();
        }

        String[] split = defaultLang.split("_");
        if (split.length == 2) {
            locale = new Locale(split[0], split[1]);
        }
        else {
          logger.warn("===配置文件中设置的默认语言格式不对");
        }
        //默认语言
        Locale.setDefault(locale);
        return new MyLocaleResolver();
    }

    /***
     * 国际化配置
     * @return
     */
    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
        //参数名
        lci.setParamName("lang");
        return lci;
    }

    /**
     * 注册Listener
     * Session
     */
    @Bean
    public ServletListenerRegistrationBean<MySessionListener> getListenerRegistrationBean() {
        //完成SecondListener的注册
        ServletListenerRegistrationBean<MySessionListener> bean = new ServletListenerRegistrationBean<>(new MySessionListener());
        return bean;
    }

    /***
     * 默认首页(欢迎页)的设置
     * @param registry
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // login页面在 templates 文件夹下
        registry.addViewController("/").setViewName("404.html");
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
    }

    /**
     * 使用此方法, 以下 spring-boot: jackson时间格式化 配置 将会失效
     * spring.jackson.time-zone=GMT+8
     * spring.jackson.date-format=yyyy-MM-dd HH:mm:ss
     * 原因: 会覆盖 @EnableAutoConfiguration 关于 WebMvcAutoConfiguration 的配置
     * */
//    @Override
//    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
//        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
//        ObjectMapper objectMapper = converter.getObjectMapper();
//        // 生成JSON时,将所有Long转换成String
//        SimpleModule simpleModule = new SimpleModule();
//        simpleModule.addSerializer(Long.class, ToStringSerializer.instance);
////        simpleModule.addSerializer(Long.TYPE, ToStringSerializer.instance);
//        objectMapper.registerModule(simpleModule);
//        // 时间格式化
//        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//        objectMapper.setDateFormat(new SimpleDateFormat(ACDateUtils.PATTERN_TIME));
//        // 设置格式化内容
//        converter.setObjectMapper(objectMapper);
//        converters.add(0, converter);
//    }

    /**
     * 对上传文件的配置
     * @return MultipartConfigElement配置实例
     * @date 2018年6月29日 上午10:55:02
     */
    @Bean
    public MultipartConfigElement multipartConfigElement() {
        MultipartConfigFactory factory = new MultipartConfigFactory();
        // 设置单个附件大小上限值(默认为1M)
        // 选择字符串作为参数的话，单位可以用MB、KB;
        factory.setMaxFileSize(attachMaxFileSize);
        // 设置所有附件的总大小上限值
        factory.setMaxRequestSize(attachMaxRequestSize);
        return factory.createMultipartConfig();
    }


    /***
     * 登录消息检验拦截设置
     * @param registry
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(localeChangeInterceptor());
        // TODO Auto-generated method stub
        // addPathPatterns("/**") 表示拦截所有的请求，
        // excludePathPatterns("/login", "/register") 表示除了登陆与注册之外，因为登陆注册不需要登陆也可以访问
        if (!isDevelopMode) {
            registry.addInterceptor(loginInterceptor)
                    .addPathPatterns("/**")
                    .excludePathPatterns("/", "/*.*", "/css/*.*", "/img/*.*", "/js/*.*", "/session/*", "/user/login", "/version/get_latest_version", "/user/logout", "/user/register", "/demo/hello"
                            , "/user/account/change/pwd"
                            , "/user/send_verification_sms_by_module_code", "/sms/record/checkSmsIsOrNotDuration"
                            , "/tenant/register_show_tenant_list"
                            , "/contract/get", "/order/list_by_contract_code", "/order/get", "/order/state/record/list", "/order/qryCheckOutAmountSpOrderById", "/user/get_latest_login_record", "/daily/get"
                            , "/exam/config/examDateList", "/exam/config/list", "/exam/config/getByDateAndTime"
                            , "/exam/apply/add", "/exam/apply/delete", "/exam/apply/list", "/exam/apply/modify", "/exam/apply/get"
                            , "/generate/pdf/exam_ticket" ,"/upload/image/single_image_upLoad","/portal/thumb/up/record/list","/portal/thumb/up/record/add","/portal/thumb/up/record/delete"
                            ,"/portal/thumb/up/record/getList","/portal/thumb/up/record/delByVisitor","/portal/info/add","/portal/info/list", "/generate/pdf/student_info");
        }
    }
}
