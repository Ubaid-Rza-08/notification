package com.ubaid.Notification_consumer.email;

import com.ubaid.Notification_consumer.model.UserMessage;
import com.ubaid.Notification_consumer.model.UserMessageDto;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
//import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;
    @Value("${email.setFrom}")
    private String setFrom;


//    @Transactional
    public void sendUserMessageConfirmation(UserMessageDto userMessageDto) throws MessagingException {

//        UserMessage userMessage = new UserMessage();
//        userMessage.setEmail(userMessage.getEmail());
//        userMessage.setName(userMessage.getName());
//        userMessage.setMessage(userMessage.getMessage());

        Map<String,Object> variables=new HashMap<>();
        variables.put("name",userMessageDto.name());
        variables.put("email",userMessageDto.email());
        variables.put("message",userMessageDto.message());
        Context context=new Context();
        context.setVariables(variables);
        MimeMessage mimeMessage=mailSender.createMimeMessage();
        MimeMessageHelper message=new MimeMessageHelper(mimeMessage,MimeMessageHelper.MULTIPART_MODE_MIXED);
        message.setFrom(setFrom);
        message.setTo(userMessageDto.email());

        mailSender.send(mimeMessage);
        log.info("Email Successfylly sent with template %s {}",userMessageDto.email());
    }
}
