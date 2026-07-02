package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import com.itheima.mapper.EmpExprMapper;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;


//    一、分页查询展示员工信息
//    --------------原始的 分页查询 方法
//分页查询方法page（）
    //page：页码
    //pageSize：每页记录数
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //业务逻辑
        //1.调用Mapper接口 count（）方法，查询总记录数 total
//        Long total = empMapper.count();

        //2.调用Mapper接口 list（）方法，查询列表结果 rows
        //page 只是页码，要转换成 起始索引。起始索引=（页码-1）*每页记录数
//        Integer start = (page - 1) * pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);

        //3.封装结果pageResult<Emp>
//        return new PageResult<Emp>(total,rows);


//    --------------使用分页PageHelper插件，实现分页查询---------------------
    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
    //参数过多，不便于维护

    //使用EmpQueryParam 封装好 再使用
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
    //1.设置分页参数PageHelper
    //Page是当前页数，PageSize是每页显示的数据数量
    //PageSize是分页插件
    PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());

    //2.执行查询，使用empMapper接口的list（）方法
    List<Emp> empList = empMapper.list(empQueryParam);//不需要传递和 分页 有关的参数

    //3.解析查询结果，并封装数据
    Page<Emp> p = (Page<Emp>) empList;//将 empList 强转 成 Page类型
    //PageResult 分页结果封装类有两个属性 total总记录数，rows页面数据集合
    return new PageResult<Emp>(p.getTotal(),p.getResult());
}



    //二、新增员工（1.员工基本信息 2.员工经历）方法save（）
    @Transactional //@Transactional注解 事务管理
    @Override
    public void save(Emp emp) {
        try {
            //2.1.保存员工基本信息insert（）方法
            //前端传递是数据没有创建时间和更新时间，手动补充一下数据
            emp.setCreateTime(LocalDateTime.now());//创建时间
            emp.setUpdateTime(LocalDateTime.now());//更新时间
            empMapper.insert(emp);


            //2.2.保存员工工作经历
            //员工的工作经历也一起赋值到了emp的List<EmpExpr> exprList集合中了
            //先获取前端传递回来的 工作经历exprList集合数据 放到 集合exprList 中
            List<EmpExpr> exprList = emp.getExprList();

            //工作经历 集合 可以为空
            if(!CollectionUtils.isEmpty(exprList)){//如果 集合exprList 不是空的，就执行方法体
                //遍历 exprList集合，为empId赋值
                exprList.forEach(empExpr->{
                    //emp.getId()获取员工id
                    //将 员工id 赋值给 经历id，使二者绑定
                    empExpr.setEmpId(emp.getId());
                });
                //调用empExprMapper 的 insertBatch（）方法 批量保存一个员工的多段工作经历
                empExprMapper.insertBatch(exprList);
            }

        } finally {//finally:一定会运行，因为一般写法，前面报错可能导致后面的代码不运行，所以这里用到try...finally
            //记录操作日志，调用empLogService中的insertLog（）方法
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工："+emp);
            empLogService.insertLog(empLog);
        }


    }



//    三、批量删除员工信息
    //使用 注解@Transactional 进行事务控制，两个删除方法要么同时成功，要么同时失败
    //rollbackFor = {Exception.class}，表示出现异常，都要回滚。不设置，默认只有出现运行时异常才回滚。
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        //3.1删除员工的基本信息
        empMapper.deleteByIds(ids);

        //3.2删除员工的工作经历信息
        empExprMapper.deleteByEmpIds(ids);


    }



//    四、修改员工信息
    //4.1根据id查询员工信息（基本信息、工作经历）
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    //4.2修改员工信息（基本信息、工作经历）
    //使用 注解@Transactional 进行事务管理，两个删除方法要么同时成功，要么同时失败
    //rollbackFor = {Exception.class}，表示出现异常，都要回滚。不设置，默认只有出现运行时异常才回滚。
    @Transactional(rollbackFor = {Exception.class})//事务管理
    @Override
    public void update(Emp emp) {
        //4.2.1根据员工id，修改员工的基本信息
        emp.setUpdateTime(LocalDateTime.now());//设置新的更新时间，当前系统时间
        empMapper.updatById(emp);

        //4.2.2根据id，要修改员工的工作经历信息（先删除原来的经历，再添加新工作经历）
        //4.2.2.1先根据员工id，删除原来的工作信息
        //复用 删除员工时 写的删除员工经历的方法
        //(Arrays.asList(emp.getId()))：把员工id转换成List集合
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));

        //4.2.2.2再添加这个id员工的新工作经历
        //先获取新传入的员工工作经历集合
        List<EmpExpr> exprList = emp.getExprList();
        //判断集合exprList是否为空，不是空的才执行新增工作经历
        if(!CollectionUtils.isEmpty(exprList)){
            //循环，为 工作经历的Empid 赋值为 对应员工的id
            exprList.forEach(empExpr-> empExpr.setEmpId(emp.getId()));
            //为 工作经历的Empid 赋值为 对应员工的id 后，就可以批量保存员工的工作经历到数据库了
            //复用 新增员工时 写的新增工作经历方法
            empExprMapper.insertBatch(exprList);
        }


    }



//    五、登录功能
    @Override
    public LoginInfo login(Emp emp) {
        //5.1.调用mapper接口，根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);//将查询到的数据放入 Emp e中

        //5.2.判断是否存在这个员工，如果存在，给予JWT令牌，组装登录成功信息
        if(e!=null){//存在。不为空
            log.info("登陆成功，员工信息：{}",e);

            //生成JWT令牌
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateToken(claims);//传入claims值，作为token的自定义信息

            //组装登录成功信息(id,username,name,token令牌)
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
        }

        //3.不存在，返回null
        return null;
    }


}
