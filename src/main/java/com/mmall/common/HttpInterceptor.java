package com.mmall.common;

import com.mmall.util.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * @Author j
 * @Date 2021/4/26 22:08
 * @Version 1.0
 */

@Slf4j
public class HttpInterceptor extends HandlerInterceptorAdapter {
    private static final String STRING_TIME ="requestStartTime";
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String url = request.getRequestURL().toString();
        Map parameterMap = request.getParameterMap();

        log.info("request start. url:{},params:{}",url,JsonMapper.obj2String(parameterMap));
        long start = System.currentTimeMillis();
        request.setAttribute(STRING_TIME,start);
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
//        String url = request.getRequestURL().toString();
//        Map parameterMap = request.getParameterMap();
//        long start = (Long) request.getAttribute(STRING_TIME);
//        long end = System.currentTimeMillis();
//        log.info("request finished. url:{},cost:{}",url,end - start);
//        log.info("request finished. url:{},params:{}",url,JsonMapper.obj2String(parameterMap));
        removeThreadLocalInfo();
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
//        String url = request.getRequestURL().toString();
//        Map parameterMap = request.getParameterMap();
//        log.info("request complete. url:{},params:{}",url,JsonMapper.obj2String(parameterMap));
        String url = request.getRequestURL().toString();
        long start = (Long) request.getAttribute(STRING_TIME);
        long end = System.currentTimeMillis();
        log.info("request completed. url:{},cost:{}",url,end - start);
        removeThreadLocalInfo();
    }

    public void removeThreadLocalInfo(){
        RequestHolder.remove();
    }
}
