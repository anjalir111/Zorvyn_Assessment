package com.zorvyn.finance_backend.dto;

import com.zorvyn.finance_backend.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDTO {

    @NotBlank
    private String name;

    @Email
    private String email;

    private Role role;

    private Boolean active;
}