package com.lychee.vo.post;

import com.lychee.vo.user.SimpleUserVO;
import lombok.Data;

@Data
public class CurrentPageItemVO {

    private SimpleDiscussPostVO discussPosts;

    private SimpleUserVO user;

    private Integer likeCount;

    private Long commentCount;
}
