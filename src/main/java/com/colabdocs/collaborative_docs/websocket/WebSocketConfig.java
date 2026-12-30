package com.colabdocs.collaborative_docs.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final EchoWebSocketHandler echoHandler;
    private final BroadcastWebSocketHandler broadcastHandler;

    // write the constructor (same injection pattern as DocumentService)
    public WebSocketConfig(EchoWebSocketHandler echoHandler, BroadcastWebSocketHandler broadcastHandler){
        this.echoHandler = echoHandler;
        this.broadcastHandler = broadcastHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(echoHandler, "/ws/echo");
        registry.addHandler(broadcastHandler, "/ws/broadcast");
    }

}
