package com.ngd.identity_service.mapper;

import com.ngd.identity_service.dto.reponse.PermissionResponse;
import com.ngd.identity_service.dto.request.PermissionRequest;
import com.ngd.identity_service.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
