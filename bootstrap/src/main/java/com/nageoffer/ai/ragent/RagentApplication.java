/*
 * Ragent 练习工程启动类
 *
 * 这是目前唯一的业务代码——一个能让 Spring Boot 启动起来的最小壳。
 *
 * 跟着教学文档敲的过程中，你会逐步给它加东西：
 *   - 学到「01 环境搭建」：理解 @SpringBootApplication，把配置文件填好
 *   - 学到「02 数据库设计 / 08 知识库CRUD」：有了 Mapper 后，加回 @MapperScan
 *   - 学到「14 定时刷新」：加 @EnableScheduling
 *
 * 原项目的完整启动类长这样（现在先不要全抄，等你写到对应模块再加）：
 *   @SpringBootApplication
 *   @EnableScheduling
 *   @MapperScan(basePackages = {
 *       "com.nageoffer.ai.ragent.rag.dao.mapper",
 *       "com.nageoffer.ai.ragent.ingestion.dao.mapper",
 *       "com.nageoffer.ai.ragent.knowledge.dao.mapper",
 *       "com.nageoffer.ai.ragent.user.dao.mapper"
 *   })
 */
package com.nageoffer.ai.ragent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RagentApplication {

    public static void main(String[] args) {
        SpringApplication.run(RagentApplication.class, args);
    }
}
