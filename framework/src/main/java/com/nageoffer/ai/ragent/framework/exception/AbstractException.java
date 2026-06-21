package com.nageoffer.ai.ragent.framework.exception;

import com.nageoffer.ai.ragent.framework.errorcode.IErrorCode;
import lombok.Getter;
import org.springframework.util.StringUtils;


import java.util.Optional;

/**
 * 异常根基，抽象项目中三类异常体系，客户端异常，服务端异常以及远程服务调用异常
 */
@Getter // Lombok 提供 getter 方法
public abstract class AbstractException extends RuntimeException {

    public final String errorCode; // 错误码来自（IErrorCode.code()）
    public final String errorMessage; // 错误消息

    public AbstractException(String message, Throwable throwable, IErrorCode errorCode){
        super(message, throwable); // 把 message 和根因 cause 交给 RuntimeException
        this.errorCode = errorCode.code(); // 从错误码枚举取出 code

        // 如果传了 message 就用 message，否则用错误码自带的默认 message
        this.errorMessage = Optional
                .ofNullable(StringUtils.hasLength(message) ? message : null)
                .orElse(errorCode.message());
    }

}
