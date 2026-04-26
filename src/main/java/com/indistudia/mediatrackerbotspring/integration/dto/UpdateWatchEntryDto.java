package com.indistudia.mediatrackerbotspring.integration.dto;

public record UpdateWatchEntryDto(
        Long userId,
        String mediaExternalId,
        WatchEntryStatus status
) {
}
