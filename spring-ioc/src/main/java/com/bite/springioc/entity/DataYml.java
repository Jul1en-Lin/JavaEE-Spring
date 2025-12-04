package com.bite.springioc.entity;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Data
// 将配置文件的属性赋值到当前类内的成员变量 名字需跟配置名一样
@ConfigurationProperties(prefix = "dbtypes")
public class DataYml {
    private List<String> name;
    private Map<String,String> map;
    private Student student;
}
