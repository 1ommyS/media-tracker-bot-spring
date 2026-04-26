package com.indistudia.mediatrackerbotspring.service;

import com.indistudia.mediatrackerbotspring.integration.UsersFeignClient;
import com.indistudia.mediatrackerbotspring.integration.dto.CreateUserDto;
import com.indistudia.mediatrackerbotspring.integration.dto.UserDto;
import com.indistudia.mediatrackerbotspring.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UsersFeignClient usersFeignClient;

    public UserDto getOrCreateByTelegramId(String username, Long telegramId) {
        String resolvedUsername = StringUtils.firstNonBlank(username, "tg_" + telegramId);
        return usersFeignClient.getOrCreate(new CreateUserDto(telegramId, resolvedUsername));
    }
}
