package com.plgrim.pca;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.plgrim.data.MessageRequest;
import com.plgrim.data.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessageType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.util.MimeTypeUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.net.http.WebSocket;
import java.security.Principal;

@RestController
@RequiredArgsConstructor
public class LogicController {

    private final SimpMessagingTemplate simpMessagingTemplate;
    private final LinkedQueueMessage linkedQueueMessage;

    //SOCKET
    @MessageMapping("/socket")
    public String qna(String msg) {
        MessageResponse response = linkedQueueMessage.send(MessageRequest.builder().payload(msg).build());
        if (ObjectUtils.isEmpty(response)) {
            return response.getPayload();
        } else {
            return null;
        }
    }


    //STOMP PUB/SUB
    @MessageMapping("/{id}")
    public void client(@DestinationVariable String id, @Payload String msg) {
        simpMessagingTemplate.convertAndSend("/broadcast", msg);
        simpMessagingTemplate.convertAndSendToUser( id ,  "private" , msg);
    }

}
