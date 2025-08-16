package com.ubaid.Notification_producer_service.service;

import com.ubaid.Notification_producer_service.dto.MessageRequest;
import com.ubaid.Notification_producer_service.kafka.UserMessageProducer;
import com.ubaid.Notification_producer_service.model.UserMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final UserMessageProducer userMessageProducer;


    public String createMessage(@Valid MessageRequest messageRequest) {


//        UserMessage userMessage = new UserMessage(messageRequest.name(), messageRequest.email(), messageRequest.message());
        userMessageProducer.sendUserConfirmation(messageRequest);
        return "sendNotification successfully";
    }
}
