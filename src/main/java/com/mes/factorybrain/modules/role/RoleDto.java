package com.mes.factorybrain.modules.role;

import lombok.Data;
import java.util.Set;

@Data
public class RoleDto {
    private Long id;
    private String roleCode;
    private String roleName;
    private String description;
    private Set<String> permissions;
}
