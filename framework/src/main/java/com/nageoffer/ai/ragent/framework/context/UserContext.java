package com.nageoffer.ai.ragent.framework.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.nageoffer.ai.ragent.framework.exception.ClientException;

/**
 * 用户的上下文容器-提供 requireUser/getUser/clear
 */
public final class UserContext {

    // 关键：TransmittableThreadLocal（TTL），不是普通的 ThreadLocal
    private static final TransmittableThreadLocal<LoginUser> CONTEXT = new TransmittableThreadLocal<>();

    // 设置用户
    public static void set(LoginUser user) { CONTEXT.set(user); }

    // 获取用户
    public static LoginUser get() { return CONTEXT.get(); }

    // 取不到就抛异常(需要强制登录的场景用)
    public static LoginUser requireUser() {
        LoginUser user = CONTEXT.get();
        if (user == null) {
            throw new ClientException("未获取到当前登录用户");
        }
        return user;
    }

    /**
     * getUserId
     * @return
     */
    public static String getUserId() {
        LoginUser user = CONTEXT.get();
        return user == null ? null : user.getUserId(); // 取不到返回 null (不强制登录的场景)
    }

    /**
     * getUsername
     * @return
     */
    public static String getUsername() {
        LoginUser user = CONTEXT.get();
        return user == null ? null : user.getUsername();
    }

    /**
     * getRole
     * @return
     */
    public static String getRole() {
        LoginUser user = CONTEXT.get();
        return user == null ? null : user.getRole();
    }

    /**
     * getAvatar
     * @return
     */
    public static String getAvatar() {
        LoginUser user = CONTEXT.get();
        return user == null ? null : user.getAvatar();
    }

    /**
     * 清理，必须做
     */
    public static void clear() { CONTEXT.remove(); }

    /**
     * 判断当前线程是否已设置用户
      * @return
     */
    public static boolean hasUser() { return CONTEXT.get() != null; }

}
