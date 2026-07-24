package com.internship.taskboard.dto;

import com.internship.taskboard.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateRequest {
    private String name;
    private String username;
    private String password;
    private Role role;
}
