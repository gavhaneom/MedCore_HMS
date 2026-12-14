package com.medcore.controller;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import java.util.Map;
@Controller
public class NotificationSocketController {
 private final SimpMessagingTemplate messaging;
 public NotificationSocketController(SimpMessagingTemplate m){messaging=m;}
 @MessageMapping("/notifications")
 public void publish(Map<String,String> payload){messaging.convertAndSend("/topic/notifications",payload);}
}
