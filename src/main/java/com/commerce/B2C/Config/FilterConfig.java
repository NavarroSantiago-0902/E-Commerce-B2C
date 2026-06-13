package com.commerce.B2C.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.commerce.B2C.Filter.JwtValidationFilter;

@Configuration
public class FilterConfig {
    
    @Autowired
    private JwtValidationFilter jwtValidationFilter;

    @Bean
        public FilterRegistrationBean<JwtValidationFilter> registerJwtFilter() {
        FilterRegistrationBean<JwtValidationFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(jwtValidationFilter);
        bean.addUrlPatterns("/api/v1/commerce/wishlist/*");
        bean.setOrder(1);
        return bean;
    }
}
