package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

//部门实体类Dept

//这三个注解都是 Lombok 提供的，用来省去写样板代码的麻烦
@Data //一次性帮你生成：所有字段的 getter/setter方法, toString() 方法, equals() 和 hashCode() 方法
@NoArgsConstructor //作用：帮你生成一个无参构造方法。
@AllArgsConstructor //作用：帮你生成一个全参构造方法，参数顺序和你定义的字段顺序一致

public class Dept {
    private Integer id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
