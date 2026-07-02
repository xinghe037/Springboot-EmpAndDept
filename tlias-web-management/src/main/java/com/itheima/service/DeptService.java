package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

//接口只写方法名，方法体实现写在类里
public interface DeptService {

//    一、查询所有的部门数据
//    findAll（）方法 查询所有的部门数据
    List<Dept> findAll();


//    二、根据id进行删除部门操作
//    deletById（）方法，根据id进行删除部门操作
    void deletById(Integer id);


//    三、新增部门
//    add()方法，新增部门，部门名称已经封装到dept对象里了
    void add(Dept dept);


//    四、修改部门（先查后改）
//    4.1根据id 查询部门数据
//    Controller 里用 Dept类对象 接收，这里的返回值也设置成 Dept类
    Dept getById(Integer id);

//    4.2修改部门
    void update(Dept dept);
}
