package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//封装日志的信息
@Data
@NoArgsConstructor//无参构造
@AllArgsConstructor//全参构造
public class EmpLog {
    private Integer id; //ID
    private LocalDateTime operateTime; //日志操作时间
    private String info; //日志的详细信息
}
