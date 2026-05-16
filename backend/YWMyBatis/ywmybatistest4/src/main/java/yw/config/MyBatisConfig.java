package yw.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis核心配置类
 */
@Configuration
@MapperScan("yw.mapper")
public class MyBatisConfig {
    // 这里可以添加分页插件等其他MyBatis相关配置
}
