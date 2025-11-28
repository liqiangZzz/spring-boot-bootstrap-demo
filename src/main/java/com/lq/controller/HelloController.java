package com.lq.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName HelloController
 * @Description
 * @Author liqiang
 * @Date 2025/11/20 16:17
 */
@RestController
public class HelloController {
    @Value("${user.lq.name}")
    private String userName;

    @Value("${user.lq.age}")
    private Integer age;

    @GetMapping("hello")
    public String hello() {
        return "-->" + userName + " --" + age;
    }
}
