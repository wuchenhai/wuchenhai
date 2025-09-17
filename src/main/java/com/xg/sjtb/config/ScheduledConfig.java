package com.xg.sjtb.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "scheduled")
public class ScheduledConfig {
    /**
     * 是否启用定时任务
     */
    private boolean enabled;
    
    /**
     * 定时任务执行频率的cron表达式
     */
    private String cron;
}
