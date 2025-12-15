package com.noodles.community.application.user.service;

import com.noodles.community.application.user.command.CreateUserCommand;
import com.noodles.community.application.user.dto.UserDTO;
import com.noodles.community.domain.user.entity.User;
import com.noodles.community.domain.user.service.UserDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户应用服务
 * Application层 - 应用服务，协调领域服务
 * 
 * @author Noodles Community Team
 */
@Service
@RequiredArgsConstructor
public class UserApplicationService {
    
    private final UserDomainService userDomainService;
    
    /**
     * 创建用户
     */
    @Transactional(rollbackFor = Exception.class)
    public UserDTO createUser(CreateUserCommand command) {
        // 命令转领域实体
        User user = User.builder()
                .username(command.getUsername())
                .nickname(command.getNickname())
                .email(command.getEmail())
                .phone(command.getPhone())
                .build();
        
        // 调用领域服务
        User createdUser = userDomainService.createUser(user);
        
        // 领域实体转DTO
        return convertToDTO(createdUser);
    }
    
    /**
     * 激活用户
     */
    @Transactional(rollbackFor = Exception.class)
    public UserDTO activateUser(Long userId) {
        User user = userDomainService.activateUser(userId);
        return convertToDTO(user);
    }
    
    /**
     * 禁用用户
     */
    @Transactional(rollbackFor = Exception.class)
    public UserDTO disableUser(Long userId) {
        User user = userDomainService.disableUser(userId);
        return convertToDTO(user);
    }
    
    /**
     * 实体转DTO
     */
    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .email(user.getEmail())
                .phone(user.getPhone())
                .status(user.getStatus())
                .createTime(user.getCreateTime())
                .updateTime(user.getUpdateTime())
                .build();
    }
    
}
