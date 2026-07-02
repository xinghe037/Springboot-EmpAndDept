package com.itheima.service.impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
//这是接口 DeptService 的实现类 DeptServiceImpl

    @Autowired
    private DeptMapper deptMapper;//注入DeptMapper deptMapper

    @Override //重写接口方法，真正实现业务功能
    public List<Dept> findAll() {
        //调用 deptMappe 的 findAll方法
        //返回的数据就是所有的部门数据，类型是List集合数据
        return deptMapper.findAll();
    }



    @Override
    public void deletById(Integer id) {
        deptMapper.deletById(id);//mapper执行完DML（表操作）语句是有返回值的：操作影响的记录数
    }

    @Override
    public void add(Dept dept) {
//        在调用deptMapper.insert()方法前，先补齐数据，因为原始dept对象只用name赋值了
//        insert（）方法，在数据库插入数据
        dept.setCreateTime(LocalDateTime.now());//LocalDateTime.now()获取当前数据
        dept.setUpdateTime(LocalDateTime.now());//LocalDateTime.now()获取当前数据
        deptMapper.insert(dept);
    }

    @Override
    public Dept getById(Integer id) {
//        Controller 里用 Dept类对象 接收，这里的返回值也设置成 Dept类
        return deptMapper.getById(id);

    }

    @Override
    public void update(Dept dept) {
//        补全属性， 新的 更新时间
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);

    }
}
