package com.taakey.fts.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taakey.fts.domain.UserLoginLog;
import com.taakey.fts.mapper.UserLoginLogMapper;
import com.taakey.fts.service.UserLoginLogService;
import org.springframework.stereotype.Service;
@Service
public class UserLoginLogServiceImpl extends ServiceImpl<UserLoginLogMapper, UserLoginLog> implements UserLoginLogService{

}
