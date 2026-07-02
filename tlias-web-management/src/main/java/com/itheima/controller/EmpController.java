package com.itheima.controller;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;



//员工管理的Controller
@Slf4j
@RequestMapping("/emps")//存放公共路径("/emps")前缀
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

//    一、分页查询展示员工信息
//    @GetMapping
    //请求地址:/emps? page=1 & pagesize=10
    //请求地址:/emps?name=张&gender=1&begin=2007-09-01&end=2022-09-01
    //2个请求参数：page=1  pagesize=10
    //之前接收请求参数，用到过 注解@RequestParam
    //现在为数据设置默认值，也用 注解@RequestParam（defaultValue="默认值"）
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize,
//                       String name, Integer gender,
//
//                       //@DateTimeFormat注解 的pattern值 表示前段穿过来的日期数据的格式
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
//    参数过多，不便于维护，下面是优化方案

//    一、分页查询展示员工信息
    @GetMapping
    //请求地址:http://localhost:8080/emps?page=1&pageSize=5&name=阮&gender=1&begin=2010-01-01&end=2020-01-01
    //将 多个请求 参数 封装 到指定 EmpQueryParam类型的对象中，便于后期维护开发
    public Result page(EmpQueryParam  empQueryParam) {
        log.info("分页查询:{}",empQueryParam);//写入logger，记录日志

        //有返回值，封装到分页结果对象 PageResult中
        PageResult<Emp> pageResult = empService.page(empQueryParam);
    //        分页封装结果 又传递给 封装结果，调用success（）方法输出到控制台
        return Result.success(pageResult);
    }



//    二、新增员工（1.员工基本信息 2.员工经历）
    //2.1.新增员工基本信息
    //2.2员工的工作经历也一起赋值到了emp的List<EmpExpr> exprList集合中了
    //依旧使用 @RequestBody注解 接收请求体
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工:{}",emp);
        empService.save(emp);
        return Result.success();

    }



//    三、删除员工信息
    //@DeleteMapping//省略公共路径 /emps
    //方法1、使用数组 Integer[] ids接收前端请求中的 多个id
//    public Result delete(Integer[] ids){
//        log.info("删除员工：{}", Arrays.toString(ids));
//        return Result.success();
//    }

//    三、删除员工信息
    @DeleteMapping//省略公共路径 /emps
    //方法2、使用集合 List<Integer> ids 接收前端请求中的 多个id。要使用 注解@RequestParam
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工id：{}", ids);
        empService.delete(ids);
        return Result.success();
    }



//  四、修改员工信息
    //4.1查询回显，根据id查询员工信息（基本信息、工作经历）
    @GetMapping("/{id}")//省略公共路径 /emps
    //{id}是路径形参，使用 注解@PathVariable 进行绑定
    public Result getInfo(@PathVariable Integer id){
        log.info("要修改的员工id：{}",id);
        //Emp 类 的emp对象可以封装 员工基本信息 和 工作经历
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    //4.2修改员工信息（基本信息、工作经历）
    @PutMapping//省略公共路径 /emps
    //jason格式的请求参数要用 注解@RequestBody
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息：{}",emp);
        empService.update(emp);
        return Result.success();
    }

}