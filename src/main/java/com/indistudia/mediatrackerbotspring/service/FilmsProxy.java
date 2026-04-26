package com.indistudia.mediatrackerbotspring.service;

import com.indistudia.mediatrackerbotspring.integration.FilmsFeignClient;
import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmsProxy {
    private final FilmsFeignClient filmsFeignClient;

    public List<MediaDto> findFilms(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }

        List<MediaDto> response = filmsFeignClient.search(query.trim());
        return response == null ? List.of() : response;
    }
}
