package com.xg.sjtb.service;

import com.alibaba.fastjson.JSON;
import com.xg.sjtb.config.ThirdPartyConfig;
import com.xg.sjtb.dto.PushDataDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Service
public class ThirdPartyService {
    private static final Logger logger = LoggerFactory.getLogger(ThirdPartyService.class);
    
    @Resource
    private ThirdPartyConfig thirdPartyConfig;
    
    @Resource
    private RestTemplate restTemplate;
    
    /**
     * 推送数据到第三方接口
     */
    public boolean pushDataToThirdParty(PushDataDTO pushData) {
        try {
            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            // 转换数据为JSON
            String jsonData = JSON.toJSONString(pushData);
            logger.info("准备推送数据到第三方接口: {}", jsonData);
            
            // 创建请求实体
            HttpEntity<String> request = new HttpEntity<>(jsonData, headers);
            
            // 发送POST请求
            ResponseEntity<String> response = restTemplate.postForEntity(
                    thirdPartyConfig.getUrl(), 
                    request, 
                    String.class
            );
            
            // 处理响应
            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("数据推送成功，响应: {}", response.getBody());
                return true;
            } else {
                logger.error("数据推送失败，状态码: {}", response.getStatusCodeValue());
                return false;
            }
        } catch (Exception e) {
            logger.error("推送数据到第三方接口时发生异常", e);
            return false;
        }
    }
}
