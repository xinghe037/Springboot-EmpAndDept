package com.itheima;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;


//springboot项目要在启动类上面加@ServletComponentScan注解 开启Servlet组件支持。
@ServletComponentScan//开启了Springboot对Servlet组件的支持（过滤器filte才能生效）
@SpringBootApplication
public class TliasWebManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagementApplication.class, args);
    }

}
