package com.lychee.vo.user;

import com.lychee.vo.comment.CommentVO;
import com.lychee.vo.post.SimpleDiscussPostVO;
import lombok.Data;

@Data
public class UserCommentsItemVO {

    private SimpleDiscussPostVO postInfo;

    private CommentVO commentInfo;

}
