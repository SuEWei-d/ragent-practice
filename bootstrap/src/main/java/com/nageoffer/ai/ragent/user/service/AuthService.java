package com.nageoffer.ai.ragent.user.service;

import com.nageoffer.ai.ragent.user.controller.request.LoginRequest;
import com.nageoffer.ai.ragent.user.controller.vo.LoginVO;

/**
 * 认证服务
 */
public interface AuthService {

    LoginVO login(LoginRequest requestParam);

    void logout();
}
