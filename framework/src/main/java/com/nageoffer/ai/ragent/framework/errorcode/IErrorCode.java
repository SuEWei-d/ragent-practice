package com.nageoffer.ai.ragent.framework.errorcode;

/**
 * 错误码接口
 *
 * 把错误模版和错误码分开；面向接口
 */
public interface IErrorCode {
    String code(); // 错误码
    String message(); // 错误信息
}
