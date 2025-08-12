package com.taakey.fts.disruptor;

import com.lmax.disruptor.EventHandler;
import com.taakey.fts.match.MatchServiceFactory;
import com.taakey.fts.match.MatchStrategy;
import com.taakey.fts.model.Order;
import com.taakey.fts.model.OrderBooks;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * 该对象 有多个，和 Symbol 的数据对应
 * 针对某一个 OrderEventHandler, 只会同一时间有一个线程来执行它
 */
@Data
@Slf4j
public class OrderEventHandler implements EventHandler<OrderEvent> {

    private OrderBooks orderBooks;

    private String symbol;

    public OrderEventHandler(OrderBooks orderBooks) {
        this.orderBooks = orderBooks;
        this.symbol = this.orderBooks.getSymbol();
    }

    /**
     * 接收到了某个消息
     *
     * @param event
     * @param sequence
     * @param endOfBatch
     * @throws Exception
     */
    @Override
    public void onEvent(OrderEvent event, long sequence, boolean endOfBatch) throws Exception {

        // 从 ringbuffer 里面接收了某个数据
        Order order = (Order) event.getSource();
        if (!order.getSymbol().equals(symbol)) { // 我们接收到了一个不属于我们处理的数据,我们不处理
            return;
        }

        log.info("开始接收订单事件 ============> {}", event);

        // 处理逻辑
        MatchServiceFactory.getMatchService(MatchStrategy.LIMIT_PRICE).match(orderBooks, order);

        log.info("处理完成我们的订单事件 ===================> {}", event);
    }
}
