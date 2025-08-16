package com.ubaid.Notification_producer_service.kafka;

import com.ubaid.Notification_producer_service.dto.MessageRequest;
import com.ubaid.Notification_producer_service.model.UserMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import static org.springframework.kafka.support.KafkaHeaders.TOPIC;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserMessageProducer {
    private final KafkaTemplate<String, MessageRequest> kafkaTemplate;
    public void sendUserConfirmation(@Valid MessageRequest messageRequest){
        log.info("Sending message confirmation");
        Message<MessageRequest> message= MessageBuilder
                .withPayload(messageRequest)
                .setHeader(TOPIC,"user-topic")
                .build();
        kafkaTemplate.send(message);
    }
}
