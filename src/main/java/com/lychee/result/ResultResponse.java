package com.lychee.result;

import com.lychee.enums.ResultCodeEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * ResponseEntity<Result> Utils
 */
public class ResultResponse {

    // 成功返回（带数据）
    public static ResponseEntity<Result> success(Object data) {
        return ResponseEntity.ok(Result.success(data));
    }

    // 错误返回
    public static ResponseEntity<Result> error(ResultCodeEnum resultCodeEnum) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Result.error(resultCodeEnum));
    }
}


