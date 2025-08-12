package com.taakey.fts.event;

import com.taakey.fts.rocket.Source;
import com.taakey.fts.model.MessagePayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeTypeUtils;

/**
 * 测试事件
 */
@Component
@Slf4j
public class TestEvent implements Event {

    @Autowired
    private Source source;

    @Override
    public void handle() {

        log.info("handle test event.");

        MessagePayload messagePayload = new MessagePayload();
        messagePayload.setChannel("test");
        messagePayload.setBody("test data");

        source.subscribeGroupOutput()
                .send(
                        MessageBuilder
                                .withPayload(messagePayload)
                                .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.APPLICATION_JSON).build()
                );

    }
}
