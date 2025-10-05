package com.lychee.service.data.chat;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lychee.domain.chat.PrivateChatSession;

public interface PrivateChatSessionService extends IService<PrivateChatSession> {

    PrivateChatSession getSession(Long userAId, Long userBId);

    PrivateChatSession createSession(Long userAId, Long userBId);
}
