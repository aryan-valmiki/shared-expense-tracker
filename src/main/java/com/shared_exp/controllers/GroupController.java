package com.shared_exp.controllers;

import com.shared_exp.DTO.response.ApiResponse;
import com.shared_exp.DTO.response.BalanceResponse;
import com.shared_exp.DTO.response.CreatedGroupResponse;
import com.shared_exp.services.GroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/groups")
public class GroupController {
    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping("/create/{name}")
    public ResponseEntity<ApiResponse<CreatedGroupResponse>> createGroup(
            @PathVariable String name
    ){
        CreatedGroupResponse response = groupService.createGroup(name);

        ApiResponse<CreatedGroupResponse> apiResponse = new ApiResponse<>(true, "Group Created", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @PostMapping("/{groupId}/member/{userId}")
    public ResponseEntity<ApiResponse<CreatedGroupResponse>> addMember(
            @PathVariable Integer groupId,
            @PathVariable Integer userId
    ){
        CreatedGroupResponse response = groupService.addMember(groupId, userId);

        ApiResponse<CreatedGroupResponse> apiResponse = new ApiResponse<>(true, "Member Added", response);

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<CreatedGroupResponse>>> getGroups(){
        List<CreatedGroupResponse> response = groupService.getGroups();

        ApiResponse<List<CreatedGroupResponse>> apiResponse = new ApiResponse<>(true, "Group fetched", response);

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/{groupId}/balances")
    public ResponseEntity<ApiResponse<List<BalanceResponse>>> getGroupBalances(
            @PathVariable Integer groupId
    ) {
        List<BalanceResponse> response = groupService.getGroupBalances(groupId);

        ApiResponse<List<BalanceResponse>> apiResponse = new ApiResponse<>(true, "Group balance fetched", response);

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
