package com.lychee.result;

import com.lychee.enums.ResultCodeEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Result {

    private int code;
    private String message;
    private Object data = null;

    public Result() {
    }

    public Result(ResultCodeEnum resultCodeEnum, Object data) {
        this.code = resultCodeEnum.code();
        this.message = resultCodeEnum.getMessage();
        this.data = data;
    }

    // default success resultformat constructor
    public static Result success(Object data) {
        return new Result(ResultCodeEnum.SUCCESS, data);
    }

    public static Result error(ResultCodeEnum resultCodeEnum) {
        return new Result(resultCodeEnum, null);
    }
}
