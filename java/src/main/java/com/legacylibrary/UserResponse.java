package com.legacylibrary;

public record UserResponse(String name, String type) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getName(), user.getType());
    }
}
