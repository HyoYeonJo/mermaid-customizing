package com.plgrim.pca;

import com.plgrim.data.MessageRequest;
import com.plgrim.data.MessageResponse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.util.ObjectUtils;

import java.net.ServerSocket;
import java.net.Socket;

@SpringBootApplication
public class PcaApplication {
    //public static LinkedQueueMessage linkedQueueMessage = new LinkedQueueMessage();

    public static void main(String[] args) {
        SpringApplication.run(PcaApplication.class, args);
    }

/*
    public static void main(String[] args){
        for (int i = 0; i < 10; i++) {
            new Thread(){
                @Override
                public void run() {
                    MessageResponse response = linkedQueueMessage.send(MessageRequest.builder().payload(String.valueOf(Math.random())).build());
                    if ( !ObjectUtils.isEmpty(response) ) {
                        System.out.println("완료 : " + response.getPayload());
                    }
                }
            }.start();
        }
    }
*/
}
