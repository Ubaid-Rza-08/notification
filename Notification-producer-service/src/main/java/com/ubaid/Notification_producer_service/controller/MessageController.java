package com.ubaid.Notification_producer_service.controller;

import com.ubaid.Notification_producer_service.dto.MessageRequest;
import com.ubaid.Notification_producer_service.model.UserMessage;
import com.ubaid.Notification_producer_service.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/producer")
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<String> createMessage(@RequestBody @Valid MessageRequest messageRequest){
        return ResponseEntity.ok(messageService.createMessage(messageRequest));
    }
}