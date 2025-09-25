package com.music.nft.common.result;
import ch.qos.logback.core.net.SocketConnector;
import com.music.nft.common.result.BusinessException;
import com.music.nft.common.result.R;import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.asm.Advice;
import org.springframework.validation.BindingResult;import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
/**
 * 全局异常处理器（拦截所有 Controller 层异常）*/
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    // 捕获自定义业务异常
    @SocketConnector.ExceptionHandler(BusinessException.class)public R<Void> handleBusinessException(BusinessException e) {
        log.error("业务异常：{}", e.getMessage());return R.fail(e.getCode(), e.getMessage());
    }
    // 捕获参数校验异常（如 @NotBlank、@Length 注解触发）
    @org.assertj.core.internal.bytebuddy.asm.Advice.ExceptionHandler(MethodArgumentNotValidException.class)public R<Void>handleValidException(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();// 获取第一个校验失败的字段和消息
        FieldError fieldError = bindingResult.getFieldError();String msg = fieldError != null ?
                fieldError.getDefaultMessage() : "参数校验失败";log.error("参数校验异常：{}", msg);return R.fail(400, msg);
    }
    // 捕获其他所有未定义异常（兜底）
    @Advice.ExceptionHandler(Exception.class)public R<Void> handleException(Exception e) {
        log.error("服务器异常：", e); // 打印完整堆栈，便于排查问题
        return R.fail("服务器内部异常，请联系管理员");}
}