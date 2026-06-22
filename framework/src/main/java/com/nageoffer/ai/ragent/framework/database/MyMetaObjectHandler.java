package com.nageoffer.ai.ragent.framework.database;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;

import java.util.Date;

/**
 * 实现 MetaObjectHandler, insertFill / updateFill 自动填充
 * createTime / updateTime / deleted
 */
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入时自动填充
     * @param metaObject
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // strictInsertFill：严格填充--只在字段为空时填，不覆盖已有值
        // Date::now：方法引用，等价于 () -> new Date()，每次填充取当前时间
        strictInsertFill(metaObject, "createTime", Date::new, Date.class);
        strictInsertFill(metaObject, "updateTime", Date::new, Date.class);
        strictInsertFill(metaObject, "deleted", () -> 0, Integer.class); // 默认未删除

    }

    /**
     * update 时自动填充
     * @param metaObject
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        this.setFieldValByName("updateTime", new Date(), metaObject); // 只更新update
    }
}
