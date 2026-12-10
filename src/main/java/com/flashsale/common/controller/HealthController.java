package com.flashsale.common.controller;


import com.flashsale.common.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class HealthController {
    private final JdbcTemplate jdbcTemplate;
    private final StringRedisTemplate redisTemplate;

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("app","flash-sale");
        info.put("stage","阶段1：项目基础环境");
        info.put("time", LocalDateTime.now().toString());
        return Result.success(info);
    }

    @GetMapping("/headlth/deps")
    public Result<Map<String,String>> deps() {
        Map<String,String> status = new LinkedHashMap<>();
        try {
            jdbcTemplate.queryForObject("select 1", Integer.class);
            status.put("mysql","up");
        }catch (Exception e){
            log.warn("MYSQL 健康检查失败",e);
            status.put("mysql","down:"+e.getMessage());
        }

        try {
            redisTemplate.opsForValue().set("health:ping","1");
            status.put("redis","up");
        }catch (Exception e){
            log.warn("Redis 健康检查失败",e);
            status.put("redis","down:"+e.getMessage());
        }
        return Result.success(status);
    }

}
