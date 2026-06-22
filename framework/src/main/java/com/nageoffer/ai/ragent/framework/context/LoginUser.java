package com.nageoffer.ai.ragent.framework.context;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录用户快照-存 userId/username/role/avatar 四个字段
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginUser {
    private String userId;
    private String username;
    private String role; // 角色: admin/user
    private String avatar; // 头像
}
