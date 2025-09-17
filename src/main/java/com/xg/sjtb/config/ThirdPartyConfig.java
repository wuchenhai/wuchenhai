package com.xg.sjtb.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "third-party.api")
public class ThirdPartyConfig {
    /**
     * 第三方接口地址
     */
    private String url;
    
    /**
     * 连接超时时间(毫秒)
     */
    private int connectTimeout;
    
    /**
     * 读取超时时间(毫秒)
     */
    private int readTimeout;
}
