package com.onlineshop.shop.user.dtos;

import com.onlineshop.shop.user.models.Role;
import com.onlineshop.shop.user.models.User;
import lombok.Data;

import java.util.Collection;

/**
 * Carries the profile, login credentials, and roles supplied when creating a user.
 */
@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Collection<Role> userRole;
}
