package com.interview.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.BeanNameViewResolver;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

@Configuration
public class BeanConfig {

//    @Bean
//    public ViewResolver jsonViewResolver() {
//        BeanNameViewResolver resolver = new BeanNameViewResolver();
//        resolver.setOrder(1); // HIGH priority
//        return resolver;
//    }
//    @Bean("vaibhavBean")
//    public View jsonView() {
//        return new MappingJackson2JsonView();
//    }
}
