package com.taakey.fts.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taakey.fts.mapper.ForexCoinMapper;
import com.taakey.fts.domain.ForexCoin;
import com.taakey.fts.service.ForexCoinService;

@Service
public class ForexCoinServiceImpl extends ServiceImpl<ForexCoinMapper, ForexCoin> implements ForexCoinService {

}

