package com.indistudia.mediatrackerbotspring.integration;

import com.indistudia.mediatrackerbotspring.integration.dto.CreateUserDto;
import com.indistudia.mediatrackerbotspring.integration.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "users",
        configuration = {BaseFeignConfig.class}
)
public interface UsersFeignClient {
    @GetMapping("/{id}")
    UserDto findById(@PathVariable Long id);

    @PostMapping
    UserDto create(@RequestBody CreateUserDto dto);

    @PostMapping("/get-or-create")
    UserDto getOrCreate(@RequestBody CreateUserDto dto);
}
