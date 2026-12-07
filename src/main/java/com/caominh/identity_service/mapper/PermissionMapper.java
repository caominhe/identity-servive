package com.caominh.identity_service.mapper;


import com.caominh.identity_service.dto.request.PermissionRequest;
import com.caominh.identity_service.dto.response.PermissionResponse;
import com.caominh.identity_service.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    Permission toPermission (PermissionRequest permissionRequest);

    PermissionResponse toPermissionResponse (Permission permission);

}

