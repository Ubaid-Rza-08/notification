package com.ubaid.Notification_producer_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.NonNull;

public record MessageRequest(
        @NotNull(message = "Name required")
         String name,
        @NotNull(message = "email required")
         String email,
        @NotNull(message = "message required")
         String message
) {
}
