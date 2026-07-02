package com.itheima.utils;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component//将AliyunOSSProperties交给IOC容器管理
@ConfigurationProperties(prefix = "aliyun.oss")//配置项的前缀是：aliyun.oss
public class AliyunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
}
