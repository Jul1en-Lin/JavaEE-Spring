package com.bite.springioc.controller;

import com.bite.springioc.entity.DataProp;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/prop")
// 由于DataProp是以构造器注入获得配置类数据，显式激活 DataProp 配置类
// 则使用 @EnableConfigurationProperties 注解
@EnableConfigurationProperties(DataProp.class)
public class ReadPropController {

    /**通过 @Value 获得配置文件内的变量*/
//    @Value("${my.key}")
//    private String myKey;
//
//    @RequestMapping("/read")
//    public String readProp() {
//        System.out.println(myKey);
//        return null;
//    }

    /**获得配置类内的参数*/
    @Autowired
    private DataProp prop;
    @PostConstruct
    public void read() {
        System.out.println("prop: " + prop.getPassword());
        System.out.println("prop: " + prop.getUrl());
        System.out.println("prop: " + prop.getUsername());
    }

}
