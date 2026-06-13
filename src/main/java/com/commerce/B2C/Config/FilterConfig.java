package com.commerce.B2C.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.commerce.B2C.Filter.JwtValidationFilter;

@Configuration
public class FilterConfig {
    
    @Autowired
    private JwtUtil jwtUtil;

    @Bean
        public FilterRegistrationBean<JwtValidationFilter> registerJwtFilter() {
        FilterRegistrationBean<JwtValidationFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new JwtValidationFilter(jwtUtil));
        bean.addUrlPatterns("/*");
        bean.setOrder(1);
        return bean;
    }
}
