package com.bite.springioc.controller;

import com.bite.springioc.entity.DataYml;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/yml")
public class ReadYmlController {
    // @Value 获得配置文件内参数
    @Value("${String.value1}")
    private String value1;

    @Value("${String.value2}")
    private String value2;

    @Value("${String.value3}")
    private String value3;

    /**
     * 注解 @PostConstruct: 在Spring启动前实现这个类 / 方法
     * 可以在Run终端上查看，无需繁琐地在浏览器访问端口测试
     */


    @PostConstruct
    public void read() {
        System.out.println("value1: " + value1);
        System.out.println("value2: " + value2);
        System.out.println("value3: " + value3);
    }

    // 以对象的方式获取配置类参数
    /** 读取yml集合*/
    @Autowired
    private DataYml types;
    /** 读取yml Map*/
    @Autowired
    private DataYml map;
    @Autowired
    /** 读取yml的Student对象*/
    private DataYml student;
    @PostConstruct
    public void read2() {
        System.out.println("type: " + types);
        System.out.println("map:" + map);
        System.out.println("student:" + student);
    }
}
