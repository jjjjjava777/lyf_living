package com.lyf.lyfliving.commodity.exception;

import com.lyf.common.exception.LivingCodeEnum;
import com.lyf.common.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;

@ControllerAdvice
@ResponseBody
@Slf4j
public class LivingExceptionControllerAdvice {
    @ExceptionHandler({MethodArgumentNotValidException.class})
    public R handleValidException(MethodArgumentNotValidException e) {
        BindingResult result = e.getBindingResult();
        HashMap<String, String> map = new HashMap<>();
        result.getFieldErrors().forEach(item->{map.put(item.getField(), item.getDefaultMessage());});
        return R.error(LivingCodeEnum.INVALID_EXCEPTION.getCode(),LivingCodeEnum.INVALID_EXCEPTION.getMsg()).put("data", map);
    }

    /**
     * 处理其他异常
     * @param e
     * @return
     */
    @ExceptionHandler({Throwable.class})
    public R handleOtherException(Throwable e) {
        log.info("异常类型{}",e.getMessage());
        return R.error(LivingCodeEnum.UNKNOWN_EXCEPTION.getCode(), LivingCodeEnum.UNKNOWN_EXCEPTION.getMsg());
    }
}
