package com.nageoffer.ai.ragent.framework.exception;

import com.nageoffer.ai.ragent.framework.errorcode.BaseErrorCode;
import com.nageoffer.ai.ragent.framework.errorcode.IErrorCode;

/**
 * 客户端异常
 */
public class ClientException extends AbstractException{

    // 只给错误码枚举（用枚举自带的文案）
    public ClientException(IErrorCode errorCode){
        this(null, null, errorCode);
    }

    // 只给一句话（用默认的 CLENT_ERROR码）-- 最常用
    public ClientException (String message){
        this(message, null, BaseErrorCode.CLIENT_ERROR);
    }

    // 给文案 + 错误码
    public ClientException(String message, IErrorCode errorCode){
        this(message, null, errorCode);
    }

    // 全参：文案 + 根因 + 错误码（最底层，其他构造器都委托它）
    public ClientException(String message, Throwable throwable, IErrorCode errorCode) {
        super(message, throwable, errorCode);
    }

    @Override
    public String toString(){
        // 重写 toString() 方便日志打印
        return "ClientException{code='" + errorCode + "',message='" + errorMessage + "'}";
    }
}
