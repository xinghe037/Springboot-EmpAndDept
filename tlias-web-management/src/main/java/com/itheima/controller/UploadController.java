package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;


//存储上传的文件到本地或阿里云的的Controller
@Slf4j
@RestController
public class UploadController {

    //方案一、本地磁盘存储方案（不推荐）
    @PostMapping("/upload")
    //使用 MultipartFile类对象file 接收前端上传的文件。
    public Result upload(String name,Integer age,MultipartFile file) throws IOException {
        log.info("接收的参数：{},{},{}",name,age,file);
        //获取file文件原始文件名
        String originalFilename = file.getOriginalFilename();

        //截取上传文件的 原始名称 的 后缀（文件拓展名）
        //substring()方法截取
        //lastIndexOf(".")，设置截取位置为 原始名originalFilename 的最后一个 . 之后。
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));

        //使用UUID的newFileName（）方法 生成一个新的文件名（不重复且唯一）
        //并与刚刚截取的 拓展名extension 进行拼接。
        String newFileName = UUID.randomUUID().toString() + extension;

        //将文件file保存到本地的D:/images，不写死文件名（后缀）
        //使用OriginalFilename表示文件原始名称
        file.transferTo(new File("D:/images/"+newFileName));
        return Result.success();
    }




    //方案二、存储到阿里云
//    @Autowired
//    private AliyunOSSOperator  aliyunOSSOperator;
//
//    @PostMapping("/upload")
//    public Result upload(MultipartFile file) throws Exception {
//        //file.getOriginalFilename() 获取文件file的原始名称
//        log.info("文件上传：{}",file.getOriginalFilename());
//        //将文件交给OSS存储
//        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
//        log.info("文件上传到OSS，url:{}",url);
//        return Result.success(url);
//    }
}
