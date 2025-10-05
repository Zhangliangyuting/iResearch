package com.lychee.vo.board;

import com.lychee.vo.post.CurrentPageItemVO;
import lombok.Data;

@Data
public class BoardInfosItemVO {

    private Long id;

    private String name;

    private String description;

    private String iconUrl;

    private Long postCount; // total count

    private Long commentCount;

    private CurrentPageItemVO latestPost; // latest post
}
