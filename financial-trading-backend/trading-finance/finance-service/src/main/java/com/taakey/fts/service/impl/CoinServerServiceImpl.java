package com.taakey.fts.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taakey.fts.mapper.CoinServerMapper;
import com.taakey.fts.domain.CoinServer;
import com.taakey.fts.service.CoinServerService;

@Service
public class CoinServerServiceImpl extends ServiceImpl<CoinServerMapper, CoinServer> implements CoinServerService {

}

