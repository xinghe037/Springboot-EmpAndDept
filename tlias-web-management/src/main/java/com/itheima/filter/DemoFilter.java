package com.itheima.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;


//练习过滤器DemoFilter



// Filter类上加@WebFilter注解，配置拦截路径
//@WebFilter(urlPatterns = "/*") //urlPatterns = “/*”：所有请求都要拦截
//注释掉@WebFilter，这个过滤器就不生效了
@Slf4j
public class DemoFilter implements Filter {

    //init（）方法：过滤器初始化方法，在web服务器启动，创建Filter实例时调用，只调用一次。
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init 初始化方法运行了");
    }


    //doFilter（）拦截到请求时，调用该方法，可以调用多次。（核心方法）
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("doFilter 拦截到请求了");

        //拦截到请求后，放行（重要操作）去访问资源
        //filterChain的doFilter（请求对象，响应对象）方法就是实现放行操作的
        filterChain.doFilter(servletRequest,servletResponse);
    }


    //destroy（）销毁方法，web服务器关闭时调用，只调用一次
    @Override
    public void destroy() {
        log.info("destroy 销毁方法运行了");
    }
}
