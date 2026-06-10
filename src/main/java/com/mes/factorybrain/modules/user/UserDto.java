package com.mes.factorybrain.modules.user;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UserDto {
    private Long id;
    private String employeeCode;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private boolean active;
    private LocalDateTime lastLogin;
    private Set<String> roles;
    private Set<String> departments;
}
