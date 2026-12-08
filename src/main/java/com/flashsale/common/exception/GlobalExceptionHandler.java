package com.flashsale.common.exception;


import com.flashsale.common.result.Result;
import com.flashsale.common.result.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusiness(BusinessException e) {
        log.warn("业务异常：code={},message={}",e.getCode(),e.getMessage());
        return Result.fail(e.getCode(),e.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleVaild(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(f ->f.getField()+": " + f.getDefaultMessage())
                .collect(Collectors.joining(";"));
        log.warn("参数检验失败：{}",msg);
        return Result.fail(ResultCode.PARAM_ERROR,msg);
    }
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("系统异常",e);
        return Result.fail(ResultCode.SYSTEM_ERROR);
    }

}
