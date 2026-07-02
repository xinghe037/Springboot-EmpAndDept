package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {


//    一、分页查询展示员工信息
    //分页查询的方法page（）
    //page：页码
//    pageSize：每页记录数
//    PageResult<Emp> page(Integer page, Integer pageSize,String name, Integer gender, LocalDate begin, LocalDate end);

    //所有对象都封装到empQueryParam对象当中了
    PageResult<Emp> page(EmpQueryParam empQueryParam);


//    二、新增员工（1.员工基本信息 2.员工经历）save()方法
    void save(Emp emp);


//    三、批量删除员工信息
    void delete(List<Integer> ids);



//    四、修改员工信息
    //4.1根据id查询员工信息（基本信息、工作经历）
    Emp getInfo(Integer id);

    //4.2修改员工信息（基本信息、工作经历）
    void update(Emp emp);



//    五、登录方法
    LoginInfo login(Emp emp);
}
