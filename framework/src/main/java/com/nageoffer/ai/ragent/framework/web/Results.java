package com.nageoffer.ai.ragent.framework.web;

import com.nageoffer.ai.ragent.framework.convention.Result;
import com.nageoffer.ai.ragent.framework.errorcode.BaseErrorCode;
import com.nageoffer.ai.ragent.framework.exception.AbstractException;

import java.util.Optional;

/**
 * 创建 Result 的工厂类
 */
public final class Results {

    // 成功，无数据
    public static Result<Void> success(){
        return new Result<Void>().setCode(Result.SUCCESS_CODE);
    }

    // 成功，带数据（常用）
    public static <T> Result<T> success(T data){
        return new Result<T>()
                .setCode(Result.SUCCESS_CODE)
                .setData(data);
    }

    // 失败，默认系统错误
    static Result<Void> failure(){
        return new Result<Void>()
                .setCode(BaseErrorCode.SERVICE_ERROR.code())
                .setMessage(BaseErrorCode.SERVICE_ERROR.message());
    }

    // 失败，从异常构建（注意：包级私有 static，没有 public）
    static Result<Void> failure(AbstractException abstractException){
        String errorCode = Optional.ofNullable(abstractException.getErrorCode())
                .orElse(BaseErrorCode.SERVICE_ERROR.code());
        // 异常没带码就兜底为系统错误
        String errorMessage = Optional.ofNullable(abstractException.getErrorMessage())
                .orElse(BaseErrorCode.SERVICE_ERROR.message());

        return new Result<Void>().setCode(errorCode).setMessage(errorMessage);
    }

    // 失败，自定义码和消息（也是包装私有）
    static Result<Void> failure(String errorCode, String errorMessage){
        return new Result<Void>().setCode(errorCode).setMessage(errorMessage);
    }

}
