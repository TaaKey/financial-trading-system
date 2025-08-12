package com.taakey.fts.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taakey.fts.domain.CoinBalance;
import com.taakey.fts.mapper.CoinBalanceMapper;
import com.taakey.fts.service.CoinBalanceService;

@Service
public class CoinBalanceServiceImpl extends ServiceImpl<CoinBalanceMapper, CoinBalance> implements CoinBalanceService {

}

