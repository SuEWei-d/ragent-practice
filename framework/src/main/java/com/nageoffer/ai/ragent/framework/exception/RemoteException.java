package com.nageoffer.ai.ragent.framework.exception;

import com.nageoffer.ai.ragent.framework.errorcode.IErrorCode;

/**
 * 远程调用异常
 */
public class RemoteException extends AbstractException{

    public RemoteException(String message){
        this(message, null, null);
    }

    public RemoteException(String message, IErrorCode errorCode){
        this(message, null, errorCode);
    }

    public RemoteException(String message, Throwable throwable, IErrorCode errorCode) {
        super(message, throwable, errorCode);
    }

    @Override
    public String toString() {
        return "RemoteException{" +
                "code='" + errorCode + "'," +
                "message='" + errorMessage + "'" +
                '}';
    }
}
