package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.JobOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;


    //统计员工职位人数
    @Override
    public JobOption getEmpJobData() {
        //1.调用maper接口，获取统计数据
        //map:pos=职位,num=人数
        List<Map<String,Object>> list = empMapper.countEmpJobDatta();

        //2.组装结果，并返回。把map中的key和value拆开，放入 JobOption封装类 的两个集合属性中。
        //遍历出来的dataMap ，就是上面 list里面 的一个个 map。
        //遍历获取 list中 的 每一个map 的 pos职位名称，toList（）转换到集合中
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        //遍历获取 list中 的 每一个map 的 num人数，toList（）转换到集合中
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();

        //返回数据JobOption封装类型
        return new JobOption(jobList,dataList);

    }


    //统计员工性别人数
    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }
}
