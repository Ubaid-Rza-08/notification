package com.ubaid.Notification_consumer.controller;


import com.ubaid.Notification_consumer.email.EmailService;
import com.ubaid.Notification_consumer.model.UserMessage;
import com.ubaid.Notification_consumer.model.UserMessageDto;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/notification")
public class NotificationController {
    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> send(@RequestBody UserMessageDto userMessageDto) throws MessagingException {
        emailService.sendUserMessageConfirmation(userMessageDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
