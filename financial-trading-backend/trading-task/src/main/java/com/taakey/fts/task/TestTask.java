package com.taakey.fts.task;

import com.taakey.fts.event.TestEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestTask {

    /**
     * 测试事件
     */
    @Autowired
    private TestEvent testEvent;

    /**
     * 0. 运行测试事件
     * 1s 触发一次
     */
    //@Scheduled(fixedRate = 1000)
    public void runTestEvent() {
        testEvent.handle();
    }
}
