package com.lychee.vo.auth;

import com.lychee.enums.StatusEnum;
import lombok.Data;

@Data
public class SimplePermissionVO {

    private Long id;

    private String name;

    private String description;

    private StatusEnum status;

    private Integer level;

}
