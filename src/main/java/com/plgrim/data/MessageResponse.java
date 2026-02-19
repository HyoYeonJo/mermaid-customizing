package com.plgrim.data;

import lombok.Builder;
import lombok.Data;

import java.net.Socket;

@Data
@Builder
public class MessageResponse {

    private String header;
    private String origin;
    private Socket originSocket;
    private String destination;
    private Socket destinationSocket;
    private String title;
    private String payload;
    private String payloadType;

}
