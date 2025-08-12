package com.taakey.fts.rocket;

import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

/**
 * 使用 Source 发送数据
 */
public interface Source {

    @Output("group_message_out")
    MessageChannel subscribeGroupOutput() ;
}
