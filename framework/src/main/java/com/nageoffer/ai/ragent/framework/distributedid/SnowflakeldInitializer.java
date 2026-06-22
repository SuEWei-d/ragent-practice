package com.nageoffer.ai.ragent.framework.distributedid;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Singleton;
import cn.hutool.core.lang.Snowflake;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.scripting.support.ResourceScriptSource;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/***
 * 启动时初始化，将其注册到 Hutool 的 IdUtil 中
 */
@Slf4j
@Component
@RequiredArgsConstructor // Lombok 生成构造器注入
public class SnowflakeldInitializer {
    // 注入 Redis 操作模版
    private final StringRedisTemplate stringRedisTemplate;

    @PostConstruct // Bean 初始化后自动执行一次
    public void init() {
        // 1、加载 classpath 下的 Lua 脚本
        DefaultRedisScript<List> script = new DefaultRedisScript<>();
        script.setScriptSource(new ResourceScriptSource(
                new ClassPathResource("lua/snowflake_init.lua")
        ));
        script.setResultType(List.class); // 脚本返回结果类型

        try{
            // 2、加载脚本
            List<Long> result = stringRedisTemplate.execute(script, Collections.emptyList());
            if (CollUtil.isEmpty(result) || result.size() != 2) {
                throw new RuntimeException("从 Redis 获取 WorkId 和 DataCenterId 失败");
            }
            Long workerId = result.get(0);
            Long datacenterId = result.get(1);

            // 3、用领到的号 new 一个 Snowflake，注册到 Hutool 全局单例
            Snowflake snowflake = new Snowflake(workerId, datacenterId);
            Singleton.put(snowflake); // 关键：放进 Hutool 单例池

            log.info("分布式 Snowflake 初始化完成，workerId: {}, datacenterId: {}", workerId, datacenterId);
        }catch (Exception e){
            throw new RuntimeException("分布式 Snowflake 初始化失败", e);
        }
    }
}
