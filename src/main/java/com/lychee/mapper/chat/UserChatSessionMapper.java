package com.lychee.mapper.chat;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lychee.domain.chat.UserChatSession;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserChatSessionMapper extends BaseMapper<UserChatSession> {
}
