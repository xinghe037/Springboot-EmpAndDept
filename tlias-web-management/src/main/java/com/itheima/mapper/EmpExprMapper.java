package com.itheima.mapper;


import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

//员工工作经历的 Mapper


@Mapper
public interface EmpExprMapper {
// 二、新增员工（1.员工基本信息 2.员工经历）
    //2.2.批量保存一个员工的多段工作经历
    //sql动态语句在 EmpExprMapper.xml 中书写
    void insertBatch(List<EmpExpr> exprList);



//三、批量删除员工信息
    //3.2删除员工的多个工作经历信息
    void deleteByEmpIds(List<Integer> empIds);



//四、 修改员工信息
    //4.2.2根据id，要修改员工的工作经历信息（先删除原来的经历，再添加新工作经历）
    //4.2.2.1先根据员工id，删除原来的工作信息
    //四复用了三的deleteByEmpIds方法
//    void deleteByEmpIds(List<Integer> empIds);

    //4.2.2.2再添加这个id员工的新工作经历
    //复用二中批量保存员工工作经历冬爱数据库的方法
//    void insertBatch(List<EmpExpr> exprList);

}
