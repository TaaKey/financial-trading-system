package com.taakey.fts.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taakey.fts.mapper.ForexAccountMapper;
import com.taakey.fts.domain.ForexAccount;
import com.taakey.fts.service.ForexAccountService;

@Service
public class ForexAccountServiceImpl extends ServiceImpl<ForexAccountMapper, ForexAccount> implements ForexAccountService {

}

