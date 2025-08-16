package com.ubaid.Notification_consumer.notification;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ubaid.Notification_consumer.model.UserMessage;
//import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
//@Entity
//@Table(name = "consumer")
@AllArgsConstructor
@NoArgsConstructor
public class Notification {
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String email;

//    @JsonIgnore
//    @OneToMany(mappedBy = "notification",cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<UserMessage> produceConfirmations=new ArrayList<>();
}
