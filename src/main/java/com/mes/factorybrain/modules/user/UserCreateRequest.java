package com.mes.factorybrain.modules.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.Set;

@Data
public class UserCreateRequest {
    @NotBlank
    private String employeeCode;
    @NotBlank
    @Size(min = 4, max = 50)
    private String username;
    @NotBlank
    @Size(min = 8)
    private String password;
    private String firstName;
    private String lastName;
    @Email
    private String email;
    private String phoneNumber;
    private Set<Long> roleIds;
    private Set<Long> departmentIds;
}
