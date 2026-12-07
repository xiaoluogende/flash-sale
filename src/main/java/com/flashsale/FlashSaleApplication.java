package com.flashsale;

import org.apache.ibatis.annotations.Delete;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * SpringBootApplication 是一个组合注解，包含
 * @Configuration,->告诉 Spring 这是一个配置类
 * @EnableAutoConfiguration,->启用自动配置。
 * @ComponentScan,->扫描当前包及其子包中的 Spring 组件
 *
 */
@SpringBootApplication
public class FlashSaleApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlashSaleApplication.class, args);
    }

}
