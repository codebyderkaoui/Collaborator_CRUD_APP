package com.internship.taskboard.dto;

import com.internship.taskboard.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private Long id;
    private String name;
    private String username;
    private Role role;
}
