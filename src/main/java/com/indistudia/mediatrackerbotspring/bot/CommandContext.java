package com.indistudia.mediatrackerbotspring.bot;

import com.indistudia.mediatrackerbotspring.integration.dto.UserDto;

public record CommandContext(UserDto user) {
}
