package com.lychee.vo.report;

import com.lychee.enums.EntityTypeEnum;
import com.lychee.enums.StatusEnum;
import com.lychee.vo.comment.SimpleCommentVO;
import com.lychee.vo.post.SimpleDiscussPostVO;
import com.lychee.vo.user.SimpleUserVO;
import lombok.Data;

import java.util.Date;

@Data
public class ReportInfoVO {

    private Long id; // 举报ID
    private SimpleUserVO reporterInfo; // 举报人信息
    private EntityTypeEnum entityType;
    private SimpleDiscussPostVO post;
    private SimpleCommentVO comment;
    private String reason; // 举报详细说明
    private StatusEnum status; // 举报状态
    private Date createTime;

}
