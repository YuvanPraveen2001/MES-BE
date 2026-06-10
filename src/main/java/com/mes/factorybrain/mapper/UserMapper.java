package com.mes.factorybrain.mapper;

import com.mes.factorybrain.entity.Department;
import com.mes.factorybrain.entity.Permission;
import com.mes.factorybrain.entity.Role;
import com.mes.factorybrain.entity.User;
import com.mes.factorybrain.modules.department.DepartmentDto;
import com.mes.factorybrain.modules.role.RoleDto;
import com.mes.factorybrain.modules.user.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "roles", source = "roles", qualifiedByName = "mapRoles")
    @Mapping(target = "departments", source = "departments", qualifiedByName = "mapDepartments")
    UserDto toDto(User user);

    @Named("mapRoles")
    default Set<String> mapRoles(Set<Role> roles) {
        return roles.stream().map(Role::getRoleCode).collect(Collectors.toSet());
    }

    @Named("mapDepartments")
    default Set<String> mapDepartments(Set<Department> departments) {
        return departments.stream().map(Department::getDepartmentCode).collect(Collectors.toSet());
    }

    @Mapping(target = "permissions", source = "permissions", qualifiedByName = "mapPermissions")
    RoleDto toDto(Role role);

    @Named("mapPermissions")
    default Set<String> mapPermissions(Set<Permission> permissions) {
        return permissions.stream().map(Permission::getPermissionCode).collect(Collectors.toSet());
    }

    DepartmentDto toDto(Department department);
}
