package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

//    findAll()方法 查询所有的部门数据
//    对于 实体类属性名 和 数据库表查询返回的字段名 一致，mybatis会自动封装。
//    如果 实体类属性名 和 数据库表查询返回的字段名不一致，不能自动封装。如实体类的 createTime 和 数据库的create_time
//    三种解决方法

//    方法三:启动驼峰命名
    @Select("select id,name,create_time,update_time from dept order by update_time desc")
//    查询到的数据会放入List集合中的 dept类
    List<Dept> findAll();


//    方式一：手动结果映射        手动封装@Results @Result
//    @Results ({
//            @Result(column = "create_time",property = "createTime"),
//            @Result(column = "update_time",property = "updateTime")
//    })

//    方式二：起别名，在字段后加别名
//    @Select("select id,name,create_time createTime ,update_time updateTime from dept order by update_time desc")



//    deletById（）方法
//    根据id进行删除部门操作
    @Delete("delete from dept where id = #{id}")
//    #{id}会自动提取 deletById（）方法 传递的 id 值
    void deletById(Integer id);


//    insert（）方法
//    插入新的部门数据到数据库中
    @Insert("insert into dept(name,create_time,update_time) values (#{name},#{createTime},#{updateTime})")
//    id是主键自增的,不用赋值
//    #{name},#{createTime},#{updateTime}会自动从dept对象赋值
    void insert(Dept dept);



//    getById()方法
//    根据id查询部门数据，需要返回值
//    @Select("select * from dept where id = #{id}")
    @Select("select id,name,create_time,update_time  from dept where id = #{id}")
//    #{id}会自动提取 getById（）方法 传递的 id值
    Dept getById(Integer id);



//    update() 方法
//    修改部门数据：姓名 和 更新时间
    @Update("update dept set name=#{name},update_time=#{updateTime} where id = #{id}" )
    void update(Dept dept);
}
