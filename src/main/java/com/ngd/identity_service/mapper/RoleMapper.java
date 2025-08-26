package com.ngd.identity_service.mapper;

import com.ngd.identity_service.dto.reponse.RoleResponse;
import com.ngd.identity_service.dto.request.RoleRequest;
import com.ngd.identity_service.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
