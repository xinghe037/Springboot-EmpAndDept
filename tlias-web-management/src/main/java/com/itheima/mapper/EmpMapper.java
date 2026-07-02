package com.itheima.mapper;


import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;
import com.itheima.pojo.Emp;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//操作员工信息的 Mapper
@Mapper
public interface EmpMapper {



//    一、分页展示员工信息
//    ----------分页查询的 原始方式--------------
    //查询符合条件的 总记录数 方法count（）
    //左查询
//    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
//    public Long count();

    //查询指定的集合列表，分页查询方法list（）
    //start：起始索引，起始索引=（页码-1） * 每页的记录数
    //pageSize：每页的记录数
//    @Select("select e.* d.name from emp e left join dept d on e.dept_id=d.id order by e.update_time desc limit #{start},#{pageSize}")order by e.update_time desc:根据 创建时间 倒序排序

    //d.name deptName：给d.name 起别名 deptName
//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id"+" order by e.update_time desc limit #{start},#{pageSize}")

    //返回值是 List<Emp>,查找到的数据放到 List集合 的 Emp员工封装类 中
//    public List<Emp> list(Integer start, Integer pageSize);



//------------使用PageHelper分页插件--------------
    //去掉 limit #{start},#{pageSize}
    //不再需要考虑和 分页操作 有关的部分
//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id"+" order by e.update_time desc ")

    //去掉 Integer start, Integer pageSize
    //传入条件查询地方参数：String name, Integer gender, LocalDate begin, LocalDate end
//    public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    //封装类 empQueryParam 包含了多个数据
    //使用 EmpMapper.xml 文件 执行sql语句
    public List<Emp> list(EmpQueryParam empQueryParam);




//    二、新增员工（1.员工基本信息 2.员工经历）
    @Options(useGeneratedKeys = true,keyProperty = "id")//获取到生成的主键--主键返回
    //2.1.保存员工基本信息insert（）方法
    @Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) " +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime}) ")
    void insert(Emp emp);



//    三、删除员工信息
    //3.1根据id批量删除员工基本信息
    //id数量是动态的，使用动态SQL，到xml中写SQL语句
    void deleteByIds(List<Integer> ids);



//    四、修改员工信息
    //4.1根据id查询员工信息（基本信息、工作经历）
    //过长，定义在xml文件中
    //@Select("select * from emp e left join emp_expr ee on e.id=ee.emp_id where  e.id=？")
    Emp getById(Integer id);

    //4.2修改员工信息（基本信息、工作经历）
    //4.2.1根据员工id，更新修改员工的基本信息
    //SQL写在xml文件中
//    @Select("update emp set")
    void updatById(Emp emp);



//    五、统计员工信息
    //5.1员工职位统计
    //每一条数据（职位 人数）都要封装到一个Map中
    //SQL写在xml中
    @MapKey("pos")//指定pos(sql起别名)作为每一个Map的key，不写这条注解也行
    List<Map<String,Object>> countEmpJobDatta();


    //5.2统计员工性别人数
//    @Select("select if(gender=1,'男员工','女员工') name,count(*) value from emp group by gender")
    //SQL写在xml中
    @MapKey("name")//指定name(sql起别名)作为每一个Map的key，不写这条注解也行
    List<Map<String, Object>> countEmpGenderData();



//    六、员工登录功能
    //根据 用户名 和 密码 查询员工信息
    @Select("select id,username,name from emp where username=#{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
