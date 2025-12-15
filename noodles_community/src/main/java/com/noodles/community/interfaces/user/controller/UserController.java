package com.noodles.community.interfaces.user.controller;

import com.noodles.community.application.user.command.CreateUserCommand;
import com.noodles.community.application.user.dto.UserDTO;
import com.noodles.community.application.user.service.UserApplicationService;
import com.noodles.community.interfaces.common.response.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 * Interfaces层 - Web接口层 (MVC的Controller)
 * 
 * @author Noodles Community Team
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    
    private final UserApplicationService userApplicationService;
    
    /**
     * 创建用户
     */
    @PostMapping("/create")
    public Result<UserDTO> createUser(@Validated @RequestBody CreateUserCommand command) {
        UserDTO userDTO = userApplicationService.createUser(command);
        return Result.success(userDTO);
    }
    
    /**
     * 激活用户
     */
    @PutMapping("/{userId}/activate")
    public Result<UserDTO> activateUser(@PathVariable Long userId) {
        UserDTO userDTO = userApplicationService.activateUser(userId);
        return Result.success(userDTO);
    }
    
    /**
     * 禁用用户
     */
    @PutMapping("/{userId}/disable")
    public Result<UserDTO> disableUser(@PathVariable Long userId) {
        UserDTO userDTO = userApplicationService.disableUser(userId);
        return Result.success(userDTO);
    }
    
}
