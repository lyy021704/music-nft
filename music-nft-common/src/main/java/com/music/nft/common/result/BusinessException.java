package com.music.nft.common.result;
import lombok.Getter;
/**
 * 自定义业务异常（业务逻辑错误时抛出）
 */
@Getter
public class BusinessException extends RuntimeException {
    // 异常对应的状态码
    private Integer code;
    public BusinessException(String message) {super(message);this.code = 500; // 默认服务器异常码
    }
    public BusinessException(Integer code, String message) {super(message);this.code = code;}
}