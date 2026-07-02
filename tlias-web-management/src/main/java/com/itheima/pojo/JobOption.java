package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//员工职位统计
//封装部门名以及对应人数
@Data
@NoArgsConstructor//无参构造
@AllArgsConstructor//全参构造
public class JobOption {
    private List jobList;//职位列表，List集合存放多个部门名
    private List dataList;//数据列表，存放部门名对应的人数

    //select (case job when 1 then '班主任' when 2 then '讲师' when 3 then '学生主管' when 4 then '校验主管' when 5 then '咨询师' else '其他' end) pos,
    // count(*) num from emp groud by job order by num asc;

}
