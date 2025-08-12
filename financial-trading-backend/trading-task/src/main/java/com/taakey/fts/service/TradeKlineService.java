package com.taakey.fts.service;

import com.taakey.fts.constant.Constants;
import com.taakey.fts.domain.KLine;
import com.taakey.fts.dto.CreateKLineDto;
import com.taakey.fts.enums.KlineType;
import com.taakey.fts.util.KlineTimeUtil;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;


@Component
public class TradeKlineService implements CommandLineRunner {

    // 当我们的交易完成(撮合)之后,就会触发 K 线的生成
    public static BlockingQueue<CreateKLineDto> queue = new LinkedBlockingDeque<>();

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void run(String... args) throws Exception {

        while (true) {
            CreateKLineDto createKLineDto = queue.poll(); // 从里面获取一个数据,若没有数据,则会阻塞
            if (createKLineDto != null) {
                for (KlineType klineType : KlineType.values()) {
                    this.generateKLine(createKLineDto, klineType);
                }
            }
        }

    }

    /**
     * 为当前的交易数据生成 K 线
     *
     * @param kLineData
     * @param kLineType
     */
    private void generateKLine(CreateKLineDto kLineData, KlineType kLineType) {

        // 1 获取之前该K 线的数据
        String redisKey = Constants.REDIS_KEY_TRADE_KLINE +
                kLineData.getSymbol().toLowerCase() +
                ":" +
                kLineType.getValue().toLowerCase();
        Long size = redisTemplate.opsForList().size(redisKey);
        DateTime dateTime = KlineTimeUtil.getKLineTime(kLineType);

        // 2 之前没有该 K 线的数据
        if (size == 0) {
            KLine KLine = new KLine(dateTime, kLineData.getPrice(), kLineData.getVolume());
            // 放在 Redis 里面
            redisTemplate.opsForList().leftPush(redisKey, KLine.toKline());
            return;
        }

        // 3 之前有数据 ,获取最近的一个数据
        String historyKLineData = redisTemplate.opsForList().range(redisKey, 0, 1).get(0);
        KLine historyKLine = new KLine(historyKLineData);
        // 4 若当前的时间: 是否还在上一个时间的区间内
        if (dateTime.compareTo(historyKLine.getTime()) == 1) {

            // redis的容量是否超
            if (size > Constants.REDIS_MAX_CACHE_KLINE_SIZE) {
                redisTemplate.opsForList().rightPop(redisKey);
            }

            KLine kLine = new KLine();
            kLine.setTime(dateTime);

            // 如果我们当前的交易量为 0
            if (kLineData.getVolume().compareTo(BigDecimal.ZERO) == 0) {
                kLine.setHigh(historyKLine.getClose());
                kLine.setLow(historyKLine.getClose());
                kLine.setOpen(historyKLine.getClose());
                kLine.setClose(historyKLine.getClose());
                kLine.setVolume(BigDecimal.ZERO) ; // 设置交易量为0
                // 放在Redis 里面
                redisTemplate.opsForList().leftPush(redisKey, kLine.toKline());
                return;
            }

            kLine.setOpen(kLineData.getPrice());
            kLine.setClose(kLineData.getPrice());

            // 最高价 ,最低价
            if (kLineData.getPrice().compareTo(historyKLine.getHigh()) == 1) {
                kLine.setHigh(kLineData.getPrice());
                kLine.setLow(historyKLine.getClose());
            }
            if (kLineData.getPrice().compareTo(historyKLine.getLow()) == 1) {
                kLine.setLow(kLineData.getPrice());
                kLine.setHigh(historyKLine.getClose());
            }

            historyKLine.setClose(kLineData.getPrice());
            redisTemplate.opsForList().set(redisKey, 0, historyKLine.toKline());
            // 放最新的进入
            // 放在 Redis 里面
            redisTemplate.opsForList().leftPush(redisKey, kLine.toKline());
            return;
        }

        if (kLineData.getVolume().compareTo(BigDecimal.ZERO) == 0) {
            return;
        }

        historyKLine.setClose(kLineData.getPrice());

        if (kLineData.getPrice().compareTo(historyKLine.getHigh()) == 1) {
            historyKLine.setHigh(kLineData.getPrice());
        }

        if (kLineData.getPrice().compareTo(historyKLine.getLow()) == 1) {
            historyKLine.setLow(kLineData.getPrice());
        }
        historyKLine.setVolume(historyKLine.getVolume().add(kLineData.getVolume()));
        redisTemplate.opsForList().set(redisKey, 0, historyKLine.toKline());
    }


}
