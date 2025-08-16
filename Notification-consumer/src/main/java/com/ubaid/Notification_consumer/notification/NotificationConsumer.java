package com.ubaid.Notification_consumer.notification;

import com.ubaid.Notification_consumer.email.EmailService;
import com.ubaid.Notification_consumer.model.UserMessageDto;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "user-topic",groupId = "notificationGroup")
    public void consumeMessageSuccessNotification(UserMessageDto userMessageDto) throws MessagingException {
        log.info("Consuming the message from order-topic");
        emailService.sendUserMessageConfirmation(userMessageDto);
    }
}
