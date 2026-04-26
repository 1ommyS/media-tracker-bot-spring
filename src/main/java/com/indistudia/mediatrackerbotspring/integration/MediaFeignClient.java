package com.indistudia.mediatrackerbotspring.integration;

import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "media",
        configuration = {BaseFeignConfig.class}
)
public interface MediaFeignClient {
    @GetMapping("/search")
    List<MediaDto> search(@RequestParam String query);

    @GetMapping("/external/{externalId}")
    MediaDto findByExternalId(@PathVariable String externalId);
}
