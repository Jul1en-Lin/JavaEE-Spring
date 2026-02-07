package com.bite.com.book.controller;

import com.bite.com.book.aspect.TimeRecordAnnotation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/test")
public class TestExceptionController {
    // 定位到Exception
    @RequestMapping("/t1")
    public String t1(){
        int[] aa = {1,2,3};
//        System.out.println(aa[3]);
        return "t1";
    }
    // 定位到ArithmeticException
    @TimeRecordAnnotation
    @RequestMapping("/t2")
    public Integer t2(){
        log.info("执行t2");
//        int a = 10/0;
        return 10;
    }
    // 定位到NullPointerException
    @RequestMapping("/t3")
    public Boolean t3(){
        String aa = null;
        System.out.println(aa.length());
        return true;
    }
}
