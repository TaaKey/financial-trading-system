package com.taakey.fts.util;

import com.taakey.fts.domain.EntrustOrder;
import com.taakey.fts.enums.OrderDirection;
import com.taakey.fts.model.Order;

public class BeanUtils {


    /**
     * 将EntrustOrder 转化为我们的Order
     *
     * @param entrustOrder
     * @return
     */
    public static Order entrustOrder2Order(EntrustOrder entrustOrder) {

        Order order = new Order();

        order.setOrderId(entrustOrder.getId().toString());

        order.setPrice(entrustOrder.getPrice());

        // 交易的数量= 总数量- 已经成交的数量
        order.setAmount(entrustOrder.getVolume().subtract(entrustOrder.getDeal()));

        order.setSymbol(entrustOrder.getSymbol());
        order.setOrderDirection(OrderDirection.getOrderDirection(entrustOrder.getType().intValue()));
        order.setTime(entrustOrder.getCreated().getTime());

        return order;

    }
}
