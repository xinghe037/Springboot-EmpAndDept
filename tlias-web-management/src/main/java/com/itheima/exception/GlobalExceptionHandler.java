package com.itheima.exception;


import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



//全局异常处理器GlobalExceptionHandler
//异常匹配机制：按照继承关系，从下往上匹配异常类型
@Slf4j
//@RestControllerAdvice注解声明全局异常处理器
//@RestControllerAdvice = @ControllerAdvice + @ResponseBody
//@ResponseBody将方法的返回值直接响应给前端，如果方法的返回值是一个集合或者对象，会先将结果的返回值变成json，再响应给前端。
@RestControllerAdvice
public class GlobalExceptionHandler {

    //@ExceptionHandler注解 声明 这是一个异常处理的方法
    @ExceptionHandler
    //返回值是 Result类
    //要捕获 所有类型的异常，形参用 Exception类型
    public Result handleException(Exception e) {
        //日志记录 异常e
        log.error("程序出错了,Exception异常",e);
        return Result.error("出错了，请联系管理员");
    }



    //任何有唯一约束的字段，重复输入报错。包括手机号、用户名等
    //@ExceptionHandler注解 声明 这是一个异常处理的方法
    @ExceptionHandler
    //只捕获 DuplicateKeyException类型 的异常，形参用 DuplicateKeyException类型
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("程序出错了,DuplicateKeyException异常",e);

        //获取 异常e 的 错误提示信息
        String message = e.getMessage();
        //截取 错误提示信息 中的 手机号（用户名等任何有唯一约束的）
        //先获取 Duplicate entry的位置，因为电话号码（用户名等任何有唯一约束的）在Duplicate entry的后面
        int i = message.indexOf("Duplicate entry");
        //errMsg是包括Duplicate entry的，以Duplicate entry开头，之后的内容也在errMsg中
        String errMsg = message.substring(i);

        //根据空格，将errMsg进行切割,然后放入数组arr
        String [] arr = errMsg.split(" ");
        //arr数组 的 第三个元素 就是手机号码（用户名等任何有唯一约束的）
        return Result.error(arr[2]+"已经存在");
    }
}
