package com.indistudia.mediatrackerbotspring.integration;

import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "films",
        configuration = {BaseFeignConfig.class}
)
public interface FilmsFeignClient {
    @GetMapping("/search")
    List<MediaDto> search(@RequestParam String query);
}
