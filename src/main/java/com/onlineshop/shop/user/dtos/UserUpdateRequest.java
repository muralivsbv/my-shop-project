package com.onlineshop.shop.user.dtos;

import lombok.Data;

/**
 * Carries the profile fields that can be changed through the user update endpoint.
 */
@Data
public class UserUpdateRequest {
    private String firstName;
    private String lastName;
}
