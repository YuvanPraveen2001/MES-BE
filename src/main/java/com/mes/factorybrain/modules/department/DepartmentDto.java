package com.mes.factorybrain.modules.department;

import lombok.Data;

@Data
public class DepartmentDto {
    private Long id;
    private String departmentCode;
    private String departmentName;
    private String description;
}
