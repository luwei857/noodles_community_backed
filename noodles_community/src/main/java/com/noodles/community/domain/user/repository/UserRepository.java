package com.noodles.community.domain.user.repository;

import com.noodles.community.domain.user.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * 用户仓储接口
 * Domain层 - 定义仓储契约
 * 
 * @author Noodles Community Team
 */
public interface UserRepository {
    
    /**
     * 保存用户
     */
    User save(User user);
    
    /**
     * 根据ID查询用户
     */
    Optional<User> findById(Long id);
    
    /**
     * 根据用户名查询用户
     */
    Optional<User> findByUsername(String username);
    
    /**
     * 查询所有用户
     */
    List<User> findAll();
    
    /**
     * 删除用户
     */
    void deleteById(Long id);
    
    /**
     * 更新用户
     */
    User update(User user);
    
}
