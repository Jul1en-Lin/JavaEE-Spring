package com.bite.springioc.v3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    // 使用容器管理与spring注入字段的方式管理
    public static void main3(String[] args) {
        /*/不要手动new
        Car car = new Car();*/

        // 使用spring容器
//        ApplicationContext context =
//                new AnnotationConfigApplicationContext("com.bite.springioc.v3");
//
//        Car car = context.getBean(Car.class);
//        car.run();
    }
}
