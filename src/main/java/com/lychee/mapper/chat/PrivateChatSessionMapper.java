package com.lychee.mapper.chat;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lychee.domain.chat.PrivateChatSession;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PrivateChatSessionMapper extends BaseMapper<PrivateChatSession> {
}
