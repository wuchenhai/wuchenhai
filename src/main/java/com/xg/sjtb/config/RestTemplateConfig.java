package com.xg.sjtb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Configuration
public class RestTemplateConfig {
    
    @Resource
    private ThirdPartyConfig thirdPartyConfig;
    
    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        // 设置超时时间
        requestFactory.setConnectTimeout(thirdPartyConfig.getConnectTimeout());
        requestFactory.setReadTimeout(thirdPartyConfig.getReadTimeout());
        
        return new RestTemplate(requestFactory);
    }
}
