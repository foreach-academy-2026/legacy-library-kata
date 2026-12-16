package com.legacylibrary.api;

import com.legacylibrary.domain.User;
import com.legacylibrary.domain.UserType;

public record UserDto(String name, UserType type) {

    static UserDto from(User user) {
        return new UserDto(user.getName(), user.getType());
    }
}
