package com.kernel.springboot.starter.common;

import com.kernel.springboot.starter.common.interceptor.ContextServerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @program: kernel-parent
 * @description:
 * @author: YuKai Fan
 * @create: 2022/12/6 16:17
 **/
@Configuration
public class GlobalServerInterceptorConfigurer implements WebMvcConfigurer {

    @Bean
    public ContextServerInterceptor contextServerInterceptor() {
        return new ContextServerInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(contextServerInterceptor());
    }
}
