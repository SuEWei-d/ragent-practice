package com.nageoffer.ai.ragent.framework.web;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.nageoffer.ai.ragent.framework.convention.Result;
import com.nageoffer.ai.ragent.framework.errorcode.BaseErrorCode;
import com.nageoffer.ai.ragent.framework.exception.AbstractException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.http.fileupload.impl.FileSizeLimitExceededException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.util.Optional;

/**
 * 全局异常处理器
 * 拦截指定异常并通过优雅构建方式返回前端信息
 */
@Slf4j
@RestControllerAdvice // 全局增强：拦截所有 @RestController 抛出的异常
public class GlobalExceptionHandler {

    @Value("50MB")
    private String maxFileSize;

    @Value("100MB")
    private String maxRequestSize;

    /**
     * 参数校验异常
     * @param request
     * @param ex
     * @return
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Result<Void> validExceptionHandler(HttpServletRequest request,
                                              MethodArgumentNotValidException ex){
        BindingResult bindingResult = ex.getBindingResult(); // 获取校验结果
        FieldError firstFieldError = CollectionUtil.getFirst(bindingResult.getFieldErrors()); // 获取第一个错误信息
        String exceptionStr = Optional.ofNullable(firstFieldError)
                .map(FieldError::getDefaultMessage) // 获取第一个错误信息
                .orElse(StrUtil.EMPTY);
        // 错误信息打印
        log.error("[{}] {} [ex] {}",request.getMethod(), getUrl(request), exceptionStr);
        return Results.failure(BaseErrorCode.CLIENT_ERROR.code(), exceptionStr); // 转成 A 类错误
    }

    /**
     * 拦截应用内自定义异常（核心）
     * @param request
     * @param ex
     * @return
     */
    @ExceptionHandler(value = {AbstractException.class})
    public Result<Void> abstractException(HttpServletRequest request, AbstractException ex){
        if (ex.getCause() != null) { // 由根因，打完整堆栈信息
            log.error("[{}] {} [ex] {}", request.getMethod(), request.getRequestURL().toString(), ex, ex.getCause());
            return Results.failure(ex);
        }
        // 没根因，只打前 5 行堆栈防止日志爆炸
        StringBuilder sb = new StringBuilder();
        sb.append(ex.getClass().getName()).append(":")
                .append(ex.getErrorMessage())
                .append("\n");

        StackTraceElement[] stackTrace = ex.getStackTrace();
        for (int i = 0; i < Math.min(5, stackTrace.length); i++) {
            sb.append("\tat ").append(stackTrace[i]).append("\n");
        }
        log.error("[{}] {} [ex] \n\n{}", request.getMethod(), request.getRequestURL().toString(), ex, sb);
        return Results.failure(ex);
    }

    /**
     * 拦截 Sa-Token 未登录异常
     * @param request
     * @param ex
     * @return
     */
    @ExceptionHandler(value = NotLoginException.class)
    public Result<Void> notLoginException(HttpServletRequest request, NotLoginException ex){
        log.warn("[] {} [auth] not-login: {}", request.getMethod(),
                getUrl(request), ex.getMessage());
        return Results.failure(BaseErrorCode.CLIENT_ERROR.code(), "权限不足");
    }

    /**
     * 拦截无角色权限异常
     * @param request
     * @param ex
     * @return
     */
    @ExceptionHandler(value = NotRoleException.class)
    public Result<Void> notRoleException(HttpServletRequest request, NotRoleException ex){
        log.warn("[{}] {} [auth] no-role: {}", request.getMethod(), getUrl(request), ex.getMessage());
        return Results.failure(BaseErrorCode.CLIENT_ERROR.code(), "权限不足");
    }

    /**
     * 拦截文件上传大小超限异常
     * @param request
     * @param ex
     * @return
     */
    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    public Result<Void> maxUploadSizeExceededException(HttpServletRequest request, MaxUploadSizeExceededException ex){
        log.warn("[{}] {} [upload] 文件上传大小超限: {}", request.getMethod(), getUrl(request), ex.getMessage());
        String message;
        if (ex.getCause() instanceof IllegalStateException
                && ex.getCause().getCause() instanceof FileSizeLimitExceededException) { // 获取根因
            message = "上传文件大小超过限制，单个文件最大允许 " + maxFileSize;
        }else{
            message = "上传请求大小超过限制，单次请求最大允许 " + maxRequestSize;
        }
        return Results.failure(BaseErrorCode.CLIENT_ERROR.code(), message);
    }

    /**
     * 拦截未捕获异常
     * @param request
     * @param throwable
     * @return
     */
    @ExceptionHandler(value = Throwable.class)
    public Result<Void> defaultErrorHandler(HttpServletRequest request, Throwable throwable){
        log.error("[{}] {} ", request.getMethod(), getUrl(request), throwable);
        return Results.failure();
    }

    /**
     * 获取请求地址
     * @param request
     * @return
     */
    private String getUrl(HttpServletRequest request){
        // 获取请求地址
        if (StrUtil.isBlank(request.getQueryString())) {
            // 无参数
            return request.getRequestURL().toString();
        }
        return request.getRequestURL().toString() + "?" + request.getQueryString();
    }
}
