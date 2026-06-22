package com.nageoffer.ai.ragent.framework.distributedid;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;

/**
 * 实现 Mybatis-plus 的 IdentifierGenerator 接口
 * 把生成逻辑接到 Hutool
 */
public class CustomIdentifierGenerator implements IdentifierGenerator {

    /**
     * 生成 long 雪花 ID
     * @param entity
     * @return
     */
    @Override
    public Number nextId(Object entity) {
        return IdUtil.getSnowflakeNextId(); // long 型雪花 ID
    }

    /**
     * 生成字符串型雪花 ID
     * @param entity
     * @return
     */
    @Override
    public String nextUUID(Object entity) {
        return IdUtil.getSnowflakeNextIdStr(); // 字符串型
    }
}
