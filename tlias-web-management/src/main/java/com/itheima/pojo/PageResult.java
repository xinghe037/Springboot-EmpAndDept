package com.itheima.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//封装分页结果 封装类
@Data
@NoArgsConstructor//无参构造
@AllArgsConstructor//全参构造
public class PageResult<T> {
//    根据接口文档设计
    private Long total;//总记录数
    private List<T> rows;//页面数据集合
}
