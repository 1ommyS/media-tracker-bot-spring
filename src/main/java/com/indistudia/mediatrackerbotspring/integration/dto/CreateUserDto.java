package com.indistudia.mediatrackerbotspring.integration.dto;

public record CreateUserDto(
        Long telegramId,
        String username
) {
}
