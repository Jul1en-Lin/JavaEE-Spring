package com.bite.spring.demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

public class JsonTest {
    // 测试类与普通的Java项目一样写，只多了@Test注解
    // 可以一次执行多个测试方法，也能单元测试

    @Test// Java对象转 Json
    public void testObjectJson() throws JsonProcessingException {
        Student student = new Student("小帅",22,1);
//        student.setAge(11);
//        student.setName("xiaomei");
//        student.setGender(0);
        // 使用 ObjectMapper 转 Json
        ObjectMapper objectMapper = new ObjectMapper();
        String s = objectMapper.writeValueAsString(student);

        System.out.println(s);
    }

    @Test// Json 转 Java 对象
    public void testObjectJson2() throws JsonProcessingException, InterruptedException {
        ObjectMapper objectMapper = new ObjectMapper();
        Student student1 = new Student("测试",100,2);
        // 构造 Json 字符串
        String s = "{\"age\":22,\"name\":\"小美\",\"gender\":1}";
        Student student = objectMapper.readValue(s, Student.class);
        // Student student = objectMapper.readValue(s, student1.getClass()); // 另种方式
        // Spring先构造一个空的student对象，所以默认要有个空的构造方法
        // 然后再根据 Json 内的值赋值到student对象中
        // 即使顺序跟对象方法对不上也能赋值

        // Thread thread = Thread.currentThread();
        // thread.sleep(3000);// 测试方法不是从上往下执行的吗？？？
        System.out.println(student.toString());
        System.out.println(student1.toString());
    }
}
