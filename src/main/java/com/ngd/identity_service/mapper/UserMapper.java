package com.ngd.identity_service.mapper;

import com.ngd.identity_service.dto.reponse.UserResponse;
import com.ngd.identity_service.dto.request.UserCreationRequest;
import com.ngd.identity_service.dto.request.UserUpdateRequest;
import com.ngd.identity_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);

    UserResponse toUserResponse(User user);
}
