package com.plgrim.pca;

import com.plgrim.data.MessageRequest;
import com.plgrim.data.MessageResponse;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.net.Socket;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class LinkedQueueMessage {

    @Data
    public class UserSocket {
        private String user;
        private Socket socket;
    }

    private final LinkedBlockingQueue<MessageRequest> requestQueue = new LinkedBlockingQueue<>(3);
    private final LinkedHashMap<String, UserSocket> loginPool = new LinkedHashMap<>();
    private final LinkedHashMap<UserSocket, UserSocket> socketPool = new LinkedHashMap<>();

    public MessageResponse send(MessageRequest messageRequest) {
        try {

            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss.sss");

            // 대기시간이후에도 큐에 등록하지 못하면 오류
            if (!requestQueue.offer(messageRequest, 20, TimeUnit.SECONDS)) {
                System.out.println("요청을 처리하지 못했습니다.");
                return null;
            }
            System.out.println("큐 등록 : " + messageRequest.getPayload());

            // TODO : 운영자 소켓 연결
            Duration s = Duration.of(new Random().nextInt(30) , ChronoUnit.SECONDS);
            System.out.println(sdf.format(new Date()) + " : " + messageRequest.getPayload() + " 로직 수행 대기시간 "+ s.getSeconds() + "초 (" + requestQueue.size() + ")");
            Thread.sleep(s);

            requestQueue.poll();

            return MessageResponse.builder().payload(messageRequest.getPayload()).build();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
        return null;
    }
}