package com.taakey.fts.rocket;

import com.alibaba.fastjson.JSON;
import com.taakey.fts.model.MessagePayload;
import com.taakey.fts.vo.ResponseEntity;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.tio.core.Tio;
import org.tio.websocket.starter.TioWebSocketServerBootstrap;

@Component
@Slf4j
public class RocketMessageListener {

    @Autowired
    private TioWebSocketServerBootstrap tioWebSocketServerBootstrap;

    /**
     * 测试 MQ 通道功能
     * @param message
     */
//    @StreamListener("tio_group")
//    public void handleMessage(String message) {
//        log.info("接收到 rocketmq 的消息========>{}", message);
//        // 推送给前端的用户就可以了
//        Tio.sendToGroup(tioWebSocketServerBootstrap.getServerTioConfig(), "test",
//                WsResponse.fromText("从 rocketmq 那里得到了数据:"+message, "utf-8"));
//    }

    /**
     * 正式向前端推送消息
     */
    @StreamListener("tio_group")
    public void handlerMessage(MessagePayload message) {
        log.info("接收到 rocketmq 的消息========>{}", JSON.toJSONString(message));
        ResponseEntity responseEntity = new ResponseEntity();
        responseEntity.setCh(message.getChannel());
        responseEntity.put("result", message.getBody());
        // 推送给前端的用户就可以了
        if (StringUtils.hasText(message.getUserId())) {
            Tio.sendToUser(tioWebSocketServerBootstrap.getServerTioConfig(), message.getUserId(), responseEntity.build());
            return;
        }
        @NonNull String group = message.getChannel();
        Tio.sendToGroup(tioWebSocketServerBootstrap.getServerTioConfig(), group, responseEntity.build());
    }
}
