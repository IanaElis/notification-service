package dtos;

import entities.enums.PayloadType;

import java.time.Instant;

public record NotificationDto(
        Long id,
        Long userId,
        String message,
        PayloadType payloadType,
        Long payload,
        Instant timestamp,
        boolean isRead
) {
}
