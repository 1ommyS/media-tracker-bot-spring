package com.indistudia.mediatrackerbotspring.integration.dto;

import java.time.LocalDateTime;

public record WatchEntryDto(
        Long id,
        Long userId,
        MediaDto media,
        WatchEntryStatus status,
        LocalDateTime statusChangedAt
) {
}
