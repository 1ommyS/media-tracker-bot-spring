package com.indistudia.mediatrackerbotspring.service;

import com.indistudia.mediatrackerbotspring.integration.WatchEntriesFeignClient;
import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import com.indistudia.mediatrackerbotspring.integration.dto.UpdateWatchEntryDto;
import com.indistudia.mediatrackerbotspring.integration.dto.UserDto;
import com.indistudia.mediatrackerbotspring.integration.dto.WatchEntryDto;
import com.indistudia.mediatrackerbotspring.integration.dto.WatchEntryStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WatchEntryService {
    private final WatchEntriesFeignClient watchEntriesFeignClient;

    public WatchEntryDto updateProgress(UserDto user, MediaDto media, WatchEntryStatus status) {
        return watchEntriesFeignClient.updateProgress(new UpdateWatchEntryDto(user.id(), media.externalId(), status));
    }

    public List<WatchEntryDto> findLatest(UserDto user, int limit) {
        List<WatchEntryDto> entries = watchEntriesFeignClient.findLatest(user.id());
        if (entries == null || entries.isEmpty()) {
            return List.of();
        }

        return entries.stream().limit(limit).toList();
    }
}
