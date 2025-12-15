package com.noodles.community;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Noodles Community 主启动类
 * 
 * @author Noodles Community Team
 * @since 2025-12-15
 */
@SpringBootApplication
@MapperScan("com.noodles.community.infrastructure.persistence.mapper")
public class NoodlesCommunityApplication {

    public static void main(String[] args) {
        SpringApplication.run(NoodlesCommunityApplication.class, args);
    }

}
