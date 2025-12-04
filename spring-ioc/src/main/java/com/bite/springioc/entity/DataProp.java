package com.bite.springioc.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * 失去了 @Data 就失去了 @Setter，Spring 找不到 set 方法，就无法把数据传进去
 * 故 @ConfigurationProperties 默认搭配setter方法
 */
// @Data
// 不用@Data也可以替换为 @Setter @Getter
// 将配置文件的属性注入值 名字需跟配置名一样

/**
 * 如使用构造器注入的方式则去掉@Component 和 @Setter
 * 改变注册 Bean 的方式。去掉 @Component，改用 @EnableConfigurationProperties
 * @Setter：由于构造注入的方式，且字段是final，不需要set方法
 */
@Getter
@ConfigurationProperties(prefix = "spring.datasource")
public class DataProp {
//    private String url;
//    private String username;
//    private String password;

    // 使用构造器注入的方式
    private final String url;
    private final String username;
    private final String password;

    /**
     * @ConstructorBinding: 加上这个注解，告诉 Spring：请用配置文件的数据来填充这个构造器
     */
    @ConstructorBinding
    public DataProp(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

}
