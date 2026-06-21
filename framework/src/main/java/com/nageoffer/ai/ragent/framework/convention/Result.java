package com.nageoffer.ai.ragent.framework.convention;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一返回结果
 * @param <T>
 */
@Data
@Accessors(chain = true) // 链式调用; setter 方法返回 this, 支持 new
// Result().setCode().setData() 链式
public class Result<T> implements Serializable {

    @Serial // 序列化
    private static final long serialVersionUID = 5679018624309023727L; // 序列化版本号

    public static final String SUCCESS_CODE = "0"; // 成功码定义为字符串"0"

    private String code; // 状态码："0" 是成功，其他=各类错误
    private String message; // 文字描述：成功可空，失败时错误原因
    private T data; // 业务数据，泛型，失败可能为 null
    private String requestId; // 请求追踪 ID：用于排查问题

    public boolean isSuccess(){
        return SUCCESS_CODE.equals(code); // 判断是否成功
    }


}
