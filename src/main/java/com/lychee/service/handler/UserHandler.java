package com.lychee.service.handler;

import com.lychee.constants.RedisKeyConstants;
import com.lychee.domain.user.User;
import com.lychee.service.base.RedisService;
import com.lychee.service.data.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserHandler {

    private final RedisService redisService;
    private final UserService userService;

    public User getUser(Long userId){
        String key = RedisKeyConstants.buildUserCacheKey(userId);
        User obj;
        if (!redisService.hasKey(key)){
            obj = userService.getUserById(userId);
            if (obj == null)
                return null;

            redisService.setObjectTemporarilyByMinutes(key, obj, 3);
            return obj;
        }
        obj = redisService.getObject(key, User.class);
        redisService.setObjectTemporarilyByMinutes(key, obj, 3);
        return obj;
    }

    public void updateUserCache(Long userId){
        User user = userService.getUserById(userId);
        String key = RedisKeyConstants.buildUserCacheKey(userId);
        redisService.setObjectTemporarilyByMinutes(key, user, 3);
    }

    public void deleteUserCache(Long userId){
        String key = RedisKeyConstants.buildUserCacheKey(userId);
        redisService.delete(key);
    }
}
