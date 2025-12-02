package com.bite.springioc;

import com.bite.springioc.component.StudentComponent;
import com.bite.springioc.component.UserComponent;
import com.bite.springioc.config.UserConfig;
import com.bite.springioc.controller.UserController;
import com.bite.springioc.rep.UserRepository;
import com.bite.springioc.service.UserService;
import entity.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;


// @SpringBootApplication Spring启动类默认扫描所在的路径以及子孙路径的代码
@SpringBootApplication
public class SpringIocApplication {

    public static void main(String[] args) {
        ApplicationContext text = SpringApplication.run(SpringIocApplication.class, args);


        // 获取对象（bean）的几种方式
//        UserController bean = text.getBean(UserController.class);
//        bean.print();
//        /**
//         * 获取 bean 的命名方式
//         * 首字母需变小写
//         * 如果连续两个大写字母开头则直接写
//         */
//        UserService bean2 = (UserService) text.getBean("userService");
//        bean2.print();
//        UserRepository bean3 = text.getBean("userRepository", UserRepository.class);
//        bean3.print();
//        // UserConfig bean4 = (UserConfig) text.getBean("UserConfig");
//        UserConfig bean4 = (UserConfig) text.getBean("userConfig");
//        bean4.print();
//        UserComponent bean5 = text.getBean(UserComponent.class);
//        bean5.print();

//        /**
//         * 管理创建对象只有一次 即 bean 与 bean2 都指向同一个UserController地址
//         */
//        UserController bean = text.getBean(UserController.class);
//        bean.print();
//        UserController bean2 = text.getBean(UserController.class);
//        bean.print();
//        System.out.println(bean == bean2);

//        StudentComponent bean4 = text.getBean(StudentComponent.class);
//        System.out.println(bean4.s1());

//        /**
//         * 用@Bean把方法也交给Spring管理
//         * 在StudentComponent中@Bean了两个返回值都为Student的方法
//         * Spring直接报错：NoUniqueBeanDefinitionException
//         * Spring无法管理同一类型的多个对象
//         */
//        Student bean = text.getBean(Student.class);
//        System.out.println(bean);

//        /**
//         * 在创建多个对象中如果@Bean方法返回的对象不是唯一的则会出现报错
//         * 在getBean方法中传入方法名则解决这个问题
//         */
//        Student s1 = (Student)text.getBean("s1");
//        Student s2 = (Student)text.getBean("s2");
//        System.out.println(s1);
//        System.out.println(s2);


//        /**
//         * 同时在注解中也能对类 / 方法进行重命名
//         * 包括 @Controller @Service @Configuration @Repository @Component @Bean
//         * 注解后对应的类名 / 方法名则无效
//         * 只能填重命名后的
//         * @Bean("aaa")
//         *     public Student s2 () {
//         *         return new Student("Jack",25);
//         *     }
//         * 如果是run.getBean("s2") 报错：NoSuchBeanDefinitionException
//         * Spring不能识别
//         */
//        Student s = (Student)text.getBean("aaa");
//        System.out.println(s);


//        /**
//         * 同时注解也能有多个重命名，以@Bean源码举例
//         * @AliasFor("name")
//         *     String[] value() default {};
//         *
//         *     @AliasFor("value")
//         *     String[] name() default {};
//         * 可见是用String数组接收的，且value 和 name 是一样的 且value能省略
//         * 故可以传String数组
//         */
//        Student ss = (Student)text.getBean("aaa");

//        UserController bean = text.getBean(UserController.class);
//        bean.print();

        UserService bean = text.getBean(UserService.class);
        bean.print();

    }

}
