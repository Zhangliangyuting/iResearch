package com.lychee.enums;

import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.lychee.exception.BusinessException;

public enum StatusEnum implements IEnum<Integer> {
    NORMAL(1, "Normal"),
    DELETED(0, "Deleted"),
    DISABLED(2, "Disabled"),
    PENDING(3, "Pending"),
    APPROVED(4, "Approved"),
    REJECTED(5, "Rejected"),
    NULL(6, "NaN");

    private final Integer value;
    private final String description;

    StatusEnum(Integer value, String description) {
        this.value = value;
        this.description = description;
    }

    @JsonValue
    @Override
    public Integer getValue() {
        return value;
    }

    @JsonCreator
    public static StatusEnum fromValue(Integer value) {
        for (StatusEnum status : StatusEnum.values()) {
            if (status.getValue().equals(value)) {
                return status;
            }
        }
        throw new BusinessException(ResultCodeEnum.INVALID_STATUS_VALUE);
    }
}
