package com.lychee.vo.admin;

import com.lychee.enums.StatusEnum;
import com.lychee.vo.auth.AccessControlVO;
import lombok.Data;

import java.util.Date;

@Data
public class DetailedUserInfoVO {

    private Long id;

    private String username;

    private String email;

    private String headerUrl;

    private String bio;

    private Integer type;

    private StatusEnum status;

    private Date createTime;

    private Long postCount;

    private Long commentCount;

    private String nickname;

    private Date lastUsernameUpdateTime;

    private Date lastEmailUpdateTime;

    private AccessControlVO accessControl;

}
