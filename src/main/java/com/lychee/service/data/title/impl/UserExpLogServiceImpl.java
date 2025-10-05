package com.lychee.service.data.title.impl;

import com.lychee.domain.title.UserExpLog;
import com.lychee.mapper.title.UserExpLogMapper;
import com.lychee.service.data.title.UserExpLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserExpLogServiceImpl implements UserExpLogService {

    private final UserExpLogMapper userExpLogMapper;

    @Override
    public void addExpLog(UserExpLog userExpLog) {

        userExpLogMapper.insert(userExpLog);
    }
}
