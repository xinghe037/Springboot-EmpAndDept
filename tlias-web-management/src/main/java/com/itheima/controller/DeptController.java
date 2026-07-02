package com.itheima.controller;


import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//部门管理的的Controller


//写了@Slf4j注解， 这个就不用写private static final Logger log = LoggerFactory.getLogger(CourseController.class);
@Slf4j
@RequestMapping("/depts") //把方法的公共路径("/depts") 统一 抽取到到了类上
@RestController //包括@Controller 和 @ResponseBody，将方法的返回值直接作为响应数据，响应给前端
//@RestController 它会自动把方法返回的 Java 对象，转为 JSON 字符串返回给前端；
//前端能拿到 Result，核心是 @RestController 自动序列化 JSON。

//DeptController类
public class DeptController {

    //使用logback记录日志
//    private static final Logger log = LoggerFactory.getLogger(CourseController.class);
    //在最上面写了@Slf4j注解， 这个就不用写private static final Logger log = LoggerFactory.getLogger(CourseController.class);

    @Autowired//自动注入DeptService deptService
    private DeptService deptService;

//一、获取所有部门的数据 findAll()
    //请求路径：“/depts” , 设置请求方法为GET请求类型
//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
//    @GetMapping("/depts")代替上面的注释， 请求方式必须得是GET
//    @GetMapping("/depts")//指定请求方式为 GET
    @GetMapping
    //前端通过 http://localhost:8080/depts 来请求，注意是GET请求方式

    public Result list(){
//        System.out.println("查询全部的部门数据");
        log.info("查询全部的部门数据");

        //调用deptService接口 的 findAll()查找方法
        //deptService 的 findAll() 又会去调用 deptMapper 的 findAll() 方法
        //deptMapper 的 findAll() 方法才会真正的去使用 sql 语句 ，从数据库查询数据
        //将 findAll() 方法查询到的 数据库的内容 放入 deptList集合
        List<Dept> deptList = deptService.findAll();
        //将deptList集合对象放入 Result包装类 的 success()方法
        //返回Result包装类的success(deptList)方法的结果 到前端
        return Result.success(deptList);
    }



//二、删除指定 ID 的部门 deletById(id)
//    @DeleteMapping("/depts")//指定请求方式为 DELET
    @DeleteMapping
    //前端通过 http://localhost:8080/depts?id=1 来请求， 注意是DELET请求方式

    //方式一：
        //地址携带的参数 id=1，会传递给 HttpServletRequest request
    //    public Result delet(HttpServletRequest request){
    //        String idStr = request.getParameter("id");//默认是String类型
    //        int id = Integer.parseInt(idStr);//转换数据类型
    //        System.out.println("根据ID删除部门："+id);
    //        return Result.success();
    //    }
    //}

    //方式二：使用@RequestParam注解
    //前端通过 http://localhost:8080/depts?id=1 来请求
    //注解@RequestParam("id") 指定要从前端接收的参数是 id，变量名是可以更改的
    //注解@RequestParam 可以将前端传递过来的请求参数 如id， 直接绑定给方法形参 deptId
    //一但声明了@RequestParam,该参数在请求时必须传递，如果不传递将会报错.(默认)
    //public Result delete(@RequestParam("id") Integer deptId){
//            System.out.println("根据ID删除部门："+deptId);
//            return Result.success();
//    }

    //方式三：省略@RequestParam
    // 如果前端请求参数名 id 与形参变量名 id 相同，直接定义方法形参即可接收。（省略@RequestParam）
    //前端通过 http://localhost:8080/depts?id=1 来请求
    public Result delete(Integer id){
//        System.out.println("根据ID删除部门："+id);
        log.info("根据ID删除部门："+id);
//        多个参数时的写法
//        log.info("根据ID删除部门：{}",id);
        deptService.deletById(id);//对于增删改查，没有特殊需要，就不用返回值
        return Result.success();
    }



    //三、添加 指定名字name 的部门
    //@PostMapping("/depts")//指定请求方式为 POST
    @PostMapping

    //注意区分 这里是 @RequestBody ，不是 之前 删除部分的 @RequestParam
    //@RequestBody 可以将一个 json 形式 的 请求体，直接封装到一个对象当中
    //这里封装到之前写好的 Dept类 当中，dept对象里面有一个name ，前端的 请求体 也是name
    public Result add(@RequestBody Dept dept){
//        System.out.println("新增部门："+dept);
        log.info("新增部门：{}",dept);
        deptService.add(dept);
        return Result.success();
    };



//    四、修改部门
//    4.1更根据id查询部门
//    @GetMapping("/depts/{id}") //指定请求方式为 GET
    @GetMapping("/{id}") //("/depts/{id}")公共路径部分已经被抽取到类上了，@RequestMapping("/depts")
//    用{id} 占位符，不把路径参数写死
//    使用 @PathVariable 注解，获取 路径参数。（和@RequestParam、@RequestBody 又是不一样的）
//    路径参数 id 会赋值给 deptId
//    实际使用的路径是： http://localhost:8080/depts/5      没有大括号{}，大括号只是写代码时候的占位符
//    public Result getInfo(@PathVariable("id") Integer deptId){
//        System.out.println("根据Id 查询部门："+deptId);
//        return Result.success();
//    }
//    @PathVariable 和@RequestParam注解（获取问号后的 请求参数）一样，当 路径参数id 和 方法形参id 名称一样的时候，可以省略路径形参。
//    不过@RequestParam注解是可以省略 @RequestParam注解 本身的
    public Result getInfo(@PathVariable Integer id){
//        System.out.println("根据Id 查询部门："+id);
        log.info("根据Id 查询部门：{}",id);
//        根据id查部门是有返回值的，需要返回给前端
//        需要用 dept 对象 装起来
//        调用的 deptService.getById（）方法也要有返回值了，和前面的情况不一样
        Dept dept = deptService.getById(id);
//        将根据id查询到的 数据 dept，传回前端，返回数据（查）
        return Result.success(dept);
    }


//    4.2修改部门
//    @PutMapping("/depts") //指定请求方式为 PUT
    @PutMapping
//    接收的又是 json 参数，直接用 dept 封装
//    @RequestBody注解， 还是使用这个注解 获取请求体数据
    public Result update(@RequestBody Dept dept){
//        System.out.println("修改部门："+dept);
        log.info("修改部门：{}",dept);
//        增删改 不用返回值
        deptService.update(dept);
        return Result.success();

    }
}
