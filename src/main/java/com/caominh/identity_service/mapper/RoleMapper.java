package com.caominh.identity_service.mapper;


import com.caominh.identity_service.dto.request.PermissionRequest;
import com.caominh.identity_service.dto.request.RoleRequest;
import com.caominh.identity_service.dto.response.PermissionResponse;
import com.caominh.identity_service.dto.response.RoleResponse;
import com.caominh.identity_service.entity.Permission;
import com.caominh.identity_service.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "permission", ignore = true)
    Role toRole(RoleRequest roleRequest);

    RoleResponse toRoleResponse(Role role);

}

