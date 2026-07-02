package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//登录功能的Controller
@Slf4j
//@RequestMapping("/login")//存放公共路径("login")前缀
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;

    //登录
    @PostMapping("/login")
    //用@RequestBody注解接受 json格式 的请求
    public Result login(@RequestBody Emp emp) {
        log.info("登录：{}",emp);

        //用LoginInfo封装类 接收结果，返回给前端
        LoginInfo info = empService.login(emp);
        if(info!=null){
            return Result.success(info);
        }else{
            return Result.error("用户名或密码错误");
        }


    }
}

