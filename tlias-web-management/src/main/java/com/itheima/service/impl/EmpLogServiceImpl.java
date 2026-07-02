package com.itheima.service.impl;

import com.itheima.mapper.EmpLogMapper;
import com.itheima.pojo.EmpLog;
import com.itheima.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

//记录操作日志
@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    //REQUIRES_NEW ：需要在一个新的事务中运行
    @Override
//    记录操作日志的方法
//    要单独开一个事务
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
