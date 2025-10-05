package com.lychee.mapper.chat;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lychee.domain.chat.PrivateMessage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PrivateMessageMapper extends BaseMapper<PrivateMessage> {
}
