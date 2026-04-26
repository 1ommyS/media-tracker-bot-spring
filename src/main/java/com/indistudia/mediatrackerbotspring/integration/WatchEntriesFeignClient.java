package com.indistudia.mediatrackerbotspring.integration;

import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import com.indistudia.mediatrackerbotspring.integration.dto.UpdateWatchEntryDto;
import com.indistudia.mediatrackerbotspring.integration.dto.WatchEntryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "watch-entries",
        configuration = {BaseFeignConfig.class}
)
public interface WatchEntriesFeignClient {
    @PutMapping
    public WatchEntryDto updateProgress(@RequestBody UpdateWatchEntryDto dto);

    @GetMapping("/latest")
    public List<WatchEntryDto> findLatest(@RequestParam Long userId);
}
