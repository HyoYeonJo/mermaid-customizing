package com.plgrim.pca;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import jakarta.servlet.ServletContext;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.user.UserDestinationResult;
import org.springframework.stereotype.Component;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.socket.config.annotation.*;
import org.springframework.web.socket.server.HandshakeInterceptor;
import org.springframework.web.socket.server.RequestUpgradeStrategy;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

import java.security.Principal;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Component
@EnableWebSocketMessageBroker
public class WebSocketMessageBrokerConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/broadcast" , "/queue" , "/user");
        config.setApplicationDestinationPrefixes("/unicast");
        config.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(org.springframework.web.socket.config.annotation.StompEndpointRegistry registry) {
        // SockJS를 지원하는 WebSocket 엔드포인트를 등록합니다.
        // 프론트엔드에서는 이 엔드포인트로 WebSocket 연결을 시도합니다.
        // .withSockJS()를 호출하면 WebSocket을 지원하지 않는 브라우저에 대해 SockJS를 통해 폴백(대체) 연결을 시도합니다.
        registry.addEndpoint("/stomp").withSockJS(); // 엔드포인트 URL (예: ws://localhost:8080/client)

    }
}
