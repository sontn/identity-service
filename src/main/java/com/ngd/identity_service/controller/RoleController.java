package com.ngd.identity_service.controller;

import com.ngd.identity_service.dto.reponse.ApiResponse;
import com.ngd.identity_service.dto.reponse.RoleResponse;
import com.ngd.identity_service.dto.request.RoleRequest;
import com.ngd.identity_service.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleService roleService;

    @PostMapping
    ApiResponse<RoleResponse> create(@RequestBody RoleRequest request) {
        return ApiResponse.<RoleResponse>builder()
                .result(roleService.create(request))
                .build();
    }

    @GetMapping
    ApiResponse<List<RoleResponse>> getAll() {
        return ApiResponse.<List<RoleResponse>>builder()
                .result(roleService.getAll())
                .build();
    }

    @DeleteMapping("/{roles}")
    ApiResponse<Void> delete(@PathVariable String roles) {
        roleService.delete(roles);
        return ApiResponse.<Void>builder().build();
    }
}
