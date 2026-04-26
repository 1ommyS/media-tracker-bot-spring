package com.indistudia.mediatrackerbotspring.service;

import com.indistudia.mediatrackerbotspring.integration.MediaFeignClient;
import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MediaService {
    private final MediaFeignClient mediaFeignClient;

    public Optional<MediaDto> findByExternalId(String externalId) {
        if (externalId == null || externalId.isBlank()) {
            return Optional.empty();
        }

        try {
            return Optional.ofNullable(mediaFeignClient.findByExternalId(externalId.trim()));
        } catch (FeignException.NotFound e) {
            return Optional.empty();
        }
    }
}
