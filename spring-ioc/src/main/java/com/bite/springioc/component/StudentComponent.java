package com.bite.springioc.component;

import entity.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class StudentComponent {
    // 作用是一样的
//    @Bean({"bbb","ccc"})
//    @Bean(value = {"bbb","ccc"})
    @Bean(name = {"bbb","ccc"})
    public Student s1 () {
        return new Student("lili",9);
    }

    @Bean("aaa")
    public Student s2 () {
        return new Student("Jack",25);
    }
}
