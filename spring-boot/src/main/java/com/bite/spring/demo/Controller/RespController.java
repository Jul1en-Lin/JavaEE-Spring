package com.bite.spring.demo.Controller;

import com.bite.spring.demo.Student;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

// @RestController = @Controller + @ResponseBody
@Controller
@RequestMapping("/resp")
public class RespController {

    // 返回页面
    @RequestMapping("/r1")
    public String returnPage() {
        return "/index.html";// 返回文件时需要在前面加 ‘/’ ，否则是字符串
    }

    /**
     * 返回数据
     */
    @RequestMapping("/r2")
    @ResponseBody // 如果是@Controller注解则需要在返回数据的方法加上@ResponseBody
    public String returnData() {
        return "前端需要的数据";
    }

    @ResponseBody
    @RequestMapping("/r3")
    // 默认服务器响应的 Content-Type 是 text/html，所以遇到html格式的会自动转换为html
    public String returnHTML(){
        return "<h1>我是一级标题</h1>";
    }

    @ResponseBody
    // 可以修改解析格式，取消转换成html格式
    @RequestMapping(value = "/r4", produces = "text/plain") // 解析为纯文本
    public String returnText(){
        return "<h1>我是一级标题</h1>";
    }

    // Spring 自动将对象解析返回Json格式
    @ResponseBody
    @RequestMapping(value = "/r5")
    public Student returnJson() {
        Student student = new Student("小美",15,1);
        return student;
    }

    /*// HttpServletResponse
    @ResponseBody
    @RequestMapping("/r6")
    public String getResp(HttpServletResponse response) {
        // response.getStatus();
        return response.getHeader("Date");
        // 拿不了 因为在方法执行期间响应还没被真正写出或提交、响应头也没生成
        // 涉及到 SpringMVC 的执行顺序
    }*/ // error

    // 通过 HttpServletResponse 拿到http响应
    @ResponseBody
    @RequestMapping("/r6")
    public String setResp(HttpServletResponse response) {
        response.setHeader("My-Header","man!");
        return "自定义响应header设置成功";
    }

    // 还能根据拿到的响应设置状态码
    // 但状态码不影响返回的内容 eg: 你设置404不会影响原本正常的返回结果 / 页面展示
    @ResponseBody
    @RequestMapping("/r7")
    public String setResp2(HttpServletResponse response) {
        response.setStatus(404);
        return "自定义响应状态码设置成功";
    }
}
