package com.gautam.intreptorDemo.config;

import com.gautam.intreptorDemo.interceptor.AuthenticationInterceptor;
import com.gautam.intreptorDemo.interceptor.AuthorizationInterceptor;
import com.gautam.intreptorDemo.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public AuthorizationInterceptor authorizationInterceptor;

    public WebConfig(LoggingInterceptor loggingInterceptor,
                     AuthenticationInterceptor authenticationInterceptor,
                     AuthorizationInterceptor authorizationInterceptor) {
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry interceptorRegistry) {
        interceptorRegistry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/login", "/api/auth/logout")
                .order(1);

        interceptorRegistry.addInterceptor(loggingInterceptor).order(3);
        interceptorRegistry.addInterceptor(authorizationInterceptor).order(2);

        // *  (in spring)-> means /api/student and not work for /api/students/add
        // ** (in spring)-> means work for nested like /api/student/..../..
    }
}
