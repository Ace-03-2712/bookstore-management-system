package com.bookstore.dto;

import com.bookstore.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role; // ADMIN or CUSTOMER
}
