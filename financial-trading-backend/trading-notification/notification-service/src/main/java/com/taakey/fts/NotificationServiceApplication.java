package com.taakey.fts;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.tio.websocket.starter.EnableTioWebSocketServer;
import org.tio.websocket.starter.TioWebSocketServerBootstrap;

@SpringBootApplication
@EnableTioWebSocketServer // 开启tio的websocket
//@EnableScheduling // 定时任务
@MapperScan("com.taakey.fts.mapper")
public class NotificationServiceApplication {

    @Autowired
    private TioWebSocketServerBootstrap bootstrap;

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }

//    /**
//     * 基于定时任务：每 5s 向前端推送一次数据
//     */
//    @Scheduled(fixedRate = 5000)
//    public void pushData() {
//        long time = new Date().getTime();
//        Tio.sendToGroup(bootstrap.getServerTioConfig(), "test", WsResponse.fromText("现在是：" + time, "utf-8"));
//    }

}
