package com.itheima.controller;


import com.itheima.pojo.JobOption;
import com.itheima.pojo.Result;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

//图形报表统计员工信息的Controller
@Slf4j
@RequestMapping("/report")//存放公共路径("report")前缀
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    //统计员工职位人数。查询职位  ，以及 对应人数
    //Get请求，路径"/empJobData"
    @GetMapping("/report/empJobData")
    public Result getEmpJobData(){
        log.info("统计员工职位人数");
        //将查询的部门名称，以及对应的人数，封装到JobOption类型的JobOption对象中
        JobOption JobOption = reportService.getEmpJobData();
        return Result.success(JobOption);
    }



    //统计员工性别人数
    //Get请求，路径"/empGenderData"
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别人数");
        List<Map<String,Object>> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);

    }
}
