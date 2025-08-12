package com.hmall.api.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;



public class DefaultFeignConfig {
    /**
     * feign.Logger日志等级配置
     * @return
     */
    @Bean
    public Logger.Level feignLogLevel(){
        return Logger.Level.FULL;
    }
}
