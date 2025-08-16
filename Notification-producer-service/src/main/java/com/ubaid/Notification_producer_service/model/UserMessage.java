package com.ubaid.Notification_producer_service.model;

//import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data

@AllArgsConstructor
@NoArgsConstructor
public class UserMessage {


    private String name;

    private String email;

    private String message;
}
