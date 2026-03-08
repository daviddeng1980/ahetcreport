package com.etc.daily;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.etc.daily.mapper")
public class EtcDailyApplication {
    public static void main(String[] args) {
        SpringApplication.run(EtcDailyApplication.class, args);
    }
}
