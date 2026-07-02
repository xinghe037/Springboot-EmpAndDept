package com.itheima.filter;


import com.itheima.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//令牌token校验过滤器TokenFilter


@Slf4j
// Filter类上加@WebFilter注解，配置拦截路径
@WebFilter(urlPatterns = "/*") //urlPatterns = “/*”：所有请求都要拦截
public class TokenFilter implements Filter {

    //doFilter（）拦截到请求时，调用该方法，可以调用多次。（核心方法）
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest; //把 请求对象servletRequest 强转成 HttpServletRequest类型
        HttpServletResponse response = (HttpServletResponse) servletResponse; //把 响应对象servletRequest 强转成 HttpServletResponse类型

        //1.获取 请求路径。 从 请求对象HttpServletRequest request 中获取
        String requestURI = request.getRequestURI(); //URI不包含协议、ip和端口，只有包括后面的路径

        //2.判断是否是 登录请求。 如果路径中包含 /login，说明是登录操作，放行
        if(requestURI.contains("/login")){ //contains("/login") 判断 requestURI 是否包含"/login"
            log.info("登录请求，放行");
            filterChain.doFilter(request, response); //是登录，放行doFilter(请求对象request, 响应对象response)
            return; //不再往下执行
        }

        //3.不是登录请求，则获取请求头中的token，进行JWT令牌校验
        String token = request.getHeader("token"); //getHeader（）获取请求头，请求头的名字就叫"token"

        //4.判断这个token是否存在，如果令牌不存在。说明用户没有登录，返回错误信息（响应401状态码）
        if(token == null||token.isEmpty()){//如果token为空，或者空串isEmpty()
            log.info("令牌为空，用户未登录，请先登录，响应401状态码。");

            //请求对象response，设置状态码为401，setStatus(401);
            response.setStatus(401);
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //SC_UNAUTHORIZED = 401,两种写法都行
            return;//不再往下执行
        }

        //5、令牌token存在，校验令牌，如果检验失败，回错误信息（响应401状态码）
        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) { //如果校验token令牌时出错，抛出异常
            log.info("令牌非法，响应401状态码。");
            response.setStatus(401);
            return;//不再往下执行//不再往下执行
        }

        //6.校验通过，放行
        log.info("令牌合法，直接放行");
        //filterChain的doFilter（请求对象，响应对象）方法就是实现放行操作的
        filterChain.doFilter(request,response);
    }







}
