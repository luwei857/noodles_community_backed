package com.noodles.community.domain.user.service;

import com.noodles.community.domain.user.entity.User;
import com.noodles.community.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户领域服务
 * Domain层 - 领域业务逻辑
 * 
 * @author Noodles Community Team
 */
@Service
@RequiredArgsConstructor
public class UserDomainService {
    
    private final UserRepository userRepository;
    
    /**
     * 创建用户（包含业务规则验证）
     */
    public User createUser(User user) {
        // 验证用户名是否已存在
        userRepository.findByUsername(user.getUsername())
                .ifPresent(u -> {
                    throw new RuntimeException("用户名已存在");
                });
        
        // 设置默认激活状态
        user.activate();
        
        return userRepository.save(user);
    }
    
    /**
     * 验证用户凭证
     */
    public boolean validateUser(String username) {
        return userRepository.findByUsername(username)
                .map(User::isActive)
                .orElse(false);
    }
    
    /**
     * 激活用户
     */
    public User activateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        user.activate();
        return userRepository.update(user);
    }
    
    /**
     * 禁用用户
     */
    public User disableUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        user.disable();
        return userRepository.update(user);
    }
    
}
