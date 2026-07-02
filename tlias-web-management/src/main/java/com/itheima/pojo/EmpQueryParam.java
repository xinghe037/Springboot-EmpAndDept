package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

//封装 emps前端传回的 页码 和 每页记录数 请求参数
@Data
public class EmpQueryParam {
    private Integer page = 1;  //页码，默认值：1
    private Integer pageSize = 10;  //每页记录数，默认值：10
    private String name;
    private Integer gender;

    //@DateTimeFormat注解 的pattern值 表示前端传过来的日期数据的格式为 yyyy-MM-dd
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;

}
