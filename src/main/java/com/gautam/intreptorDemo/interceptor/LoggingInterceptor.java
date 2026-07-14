package com.gautam.intreptorDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest httpServletRequest,
                             HttpServletResponse httpServletResponse,
                             Object handler
    ) {
        System.out.println("Incoming request -----------");
        System.out.println("HTTP Method: " + httpServletRequest.getMethod());
        System.out.println("REQUEST URI: " + httpServletRequest.getRequestURI());
        System.out.println("REQUEST URL: " + httpServletRequest.getRequestURL());
        System.out.println("REQUEST PARAMS: " + httpServletRequest.getQueryString());
        System.out.println("CLIENT IP: " + httpServletRequest.getRemoteAddr());
        System.out.println("CLIENT PORT: " + httpServletRequest.getRemotePort());
        System.out.println("CLIENT USER: " + httpServletRequest.getRemoteUser());
        System.out.println("TOKEN HEADER: " + httpServletRequest.getHeader("token"));

        if (handler instanceof HandlerMethod handlerMethod) {
            System.out.println("Controller name: " + handlerMethod.getBeanType().getName());
            System.out.println("Controller method name: " + handlerMethod.getMethod().getName());
        }
        return true;
    }

//    @Override
//    public void postHandle(HttpServletRequest httpServletRequest,
//                           HttpServletResponse httpServletResponse,
//                           Object handler,
//                           ModelAndView modelAndView
//
//    ) {
//        System.out.println("postHandle called");
//    }

    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {
        System.out.println("RESPONSE STATUS: " + response.getStatus());
    }
}
