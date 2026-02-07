package com.bite.com.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestExceptionController {
    // 定位到Exception
    @RequestMapping("/t1")
    public String t1(){
        int[] aa = {1,2,3};
        System.out.println(aa[3]);
        return "t1";
    }
    // 定位到ArithmeticException
    @RequestMapping("/t2")
    public Integer t2(){
        int a = 10/0;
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
