package com.airclub.config;


import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
@ConditionalOnClass(value = {RestTemplate.class, HttpClient.class})
public class RestTemplateConfiguration {
    /**
     * 连接池的最大连接数默认为200
     * 单JVM进程Http连接池的最大连接数
     */
    @Value("${restclient.maxTotalConnect:200}")
    private int maxTotalConnect;
    /**
     * 单个主机的最大连接数
     * 连接池中，针对某请求URL的域名（主机）的最大连接数；MaxConnPerRoute <= MaxConnTotal
     * 当以上任一个连接数超过，等待ConnectionRequestTimeout后，报如下错误：
     * org.apache.http.conn.ConnectionPoolTimeoutException：Timeout waiting for connection from pool
     */
    @Value("${restclient.maxConnectPerRoute:100}")
    private int maxConnectPerRoute;
    /**
     * 连接超时默认10s
     * 指客户端和服务器建立连接的timeout，就是TCP连接的建立连接阶段超时
     */
    @Value("${restclient.connectTimeout:4000}")
    private int connectTimeout;
    /***
     * 是否缓存
     * 默认true-适用大内存
     * false-小内存
     */
    @Value("${spi.rest.client.bufferRequestBody:true}")
    private boolean bufferRequestBody;
    /**
     * 读取超时默认30s
     * 指客户端从服务器读取数据的timeout，根据实际业务场景设置，不能设置过大
     */
    @Value("${restclient.readTimeout:5000}")
    private int readTimeout;
    /**
     * 指从连接池获取连接的超时时间
     */
    @Value("${spi.rest.client.connectRequest.Timeout:2000}")
    private int connectRequestTimeout;

    //创建HTTP客户端工厂
    private ClientHttpRequestFactory createFactory() {
        if (this.maxTotalConnect <= 0) {
            SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
            factory.setBufferRequestBody(bufferRequestBody);
            factory.setConnectTimeout(this.connectTimeout);
            factory.setReadTimeout(this.readTimeout);
            return factory;
        }
        CloseableHttpClient build = HttpClientBuilder.create().setMaxConnTotal(this.maxTotalConnect)
                .setMaxConnPerRoute(this.maxConnectPerRoute).build();
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(build);
        factory.setConnectTimeout(this.connectTimeout);
        factory.setReadTimeout(this.readTimeout);
        factory.setConnectionRequestTimeout(connectRequestTimeout);
        return factory;
    }

    //初始化RestTemplate,并加入spring的Bean工厂，由spring统一管理
    @Bean("Air-Club-RestTemplate")
    @ConditionalOnMissingBean(name = "Air-Club-RestTemplate")
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate(this.createFactory());
        List<HttpMessageConverter<?>> converterList = restTemplate.getMessageConverters();

        //重新设置StringHttpMessageConverter字符集为UTF-8，解决中文乱码问题
        HttpMessageConverter<?> converterTarget = null;
        for (HttpMessageConverter<?> item : converterList) {
            if (StringHttpMessageConverter.class == item.getClass()) {
                converterTarget = item;
                break;
            }
        }
        if (null != converterTarget) {
            converterList.remove(converterTarget);
        }
        converterList.add(1, new StringHttpMessageConverter(StandardCharsets.UTF_8));

        //加入FastJson转换器
        converterList.add(new MappingJackson2HttpMessageConverter());
        return restTemplate;
    }
}
