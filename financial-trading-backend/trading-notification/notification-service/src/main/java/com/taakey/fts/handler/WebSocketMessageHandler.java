package com.taakey.fts.handler;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taakey.fts.vo.ResponseEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.jwt.Jwt;
import org.springframework.security.jwt.JwtHelper;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.tio.core.ChannelContext;
import org.tio.core.Tio;
import org.tio.http.common.HttpRequest;
import org.tio.http.common.HttpResponse;
import org.tio.websocket.common.WsRequest;
import org.tio.websocket.server.handler.IWsMsgHandler;

import java.util.Objects;

@Component
@Slf4j
public class WebSocketMessageHandler implements IWsMsgHandler {


    /**
     * 处理握手
     *
     * @param httpRequest
     * @param httpResponse
     * @param channelContext
     * @return
     * @throws Exception
     */
    @Override
    public HttpResponse handshake(HttpRequest httpRequest, HttpResponse httpResponse, ChannelContext channelContext) throws Exception {
        String clientIp = httpRequest.getClientIp();
        log.info("开始和{}客户端建立连接", clientIp);
        return httpResponse;
    }

    @Override
    public void onAfterHandshaked(HttpRequest httpRequest, HttpResponse httpResponse, ChannelContext channelContext) throws Exception {
        log.info("和客户端握手成功");
    }

    /**
     * 当前websocket 前端发送一个Bytes 时,我们要做的处理
     *
     * @param wsRequest
     * @param bytes
     * @param channelContext
     * @return
     * @throws Exception
     */
    @Override
    public Object onBytes(WsRequest wsRequest, byte[] bytes, ChannelContext channelContext) throws Exception {
        return null;
    }

    /**
     * 当前端发一个 close 消息时,我们怎么处理
     *
     * @param wsRequest
     * @param bytes
     * @param channelContext
     * @return
     * @throws Exception
     */
    @Override
    public Object onClose(WsRequest wsRequest, byte[] bytes, ChannelContext channelContext) throws Exception {
        Tio.remove(channelContext, "remove channelContext");
        return null;
    }


    /**
     * 当前端发送文本过来
     *
     * @param wsRequest
     * @param text
     * @param channelContext
     * @return
     * @throws Exception
     */
    @Override
    public Object onText(WsRequest wsRequest, String text, ChannelContext channelContext) throws Exception {

        log.info("前端发送数据: {}", text);
        if (text != null && Objects.equals("ping", text.trim())) {
            return "pong";
        }

        // 1.1 简单测试功能
//        // 订阅消息推送频道
//        Tio.bindGroup(channelContext,"test");
//        // 返回消息
//        return WsResponse.fromText("OK", "utf-8");

        // 1.2 正式响应前端请求
        JSONObject payload = JSON.parseObject(text);

        String sub = payload.getString("sub"); // 要订阅的组
        String req = payload.getString("req"); // 当前的request(预留字段)
        String cancel = payload.getString("cancel");// 要取消订阅的组
        String id = payload.getString("id"); // 订阅的id(预留字段)
        String authorization = payload.getString("authorization");

        // 处理订阅的组
        if (StringUtils.hasText(sub)) { // 订阅的组有内容
            Tio.bindGroup(channelContext, sub);
        }

        // 处理取消的组
        if (StringUtils.hasText(cancel)) {
            Tio.unbindGroup(cancel, channelContext);
        }

        // 处理token
        if (StringUtils.hasText(authorization) && authorization.startsWith("bearer ")) {
            String token = authorization.replaceAll("bearer ", "");
            // 2 查询我们的菜单数据
            Jwt jwt = JwtHelper.decode(token);
            String jwtJsonStr = jwt.getClaims();
            JSONObject jwtJson = JSON.parseObject(jwtJsonStr);
            String userId = jwtJson.getString("user_name");
            // 有用户时绑定用户
            // Jeff Taakey: 临时调整
            //Tio.unbindUser(channelContext.getTioConfig(), userId);
            Tio.bindUser(channelContext, userId);
        }

        ResponseEntity responseEntity = new ResponseEntity();
        responseEntity.setCanceled(cancel);
        responseEntity.setSubbed(sub);
        responseEntity.setId(id);
        responseEntity.setStatus("OK");
        responseEntity.setCh(sub);
        responseEntity.setEvent(req);

        return responseEntity.build();

    }
}
