package com.noodles.community.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.noodles.community.domain.user.entity.User;
import com.noodles.community.domain.user.repository.UserRepository;
import com.noodles.community.infrastructure.persistence.mapper.UserMapper;
import com.noodles.community.infrastructure.persistence.po.UserPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 用户仓储实现
 * Infrastructure层 - 仓储实现
 * 
 * @author Noodles Community Team
 */
@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    
    private final UserMapper userMapper;
    
    @Override
    public User save(User user) {
        UserPO userPO = convertToPO(user);
        userMapper.insert(userPO);
        return convertToEntity(userPO);
    }
    
    @Override
    public Optional<User> findById(Long id) {
        UserPO userPO = userMapper.selectById(id);
        return Optional.ofNullable(userPO).map(this::convertToEntity);
    }
    
    @Override
    public Optional<User> findByUsername(String username) {
        LambdaQueryWrapper<UserPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserPO::getUsername, username);
        UserPO userPO = userMapper.selectOne(wrapper);
        return Optional.ofNullable(userPO).map(this::convertToEntity);
    }
    
    @Override
    public List<User> findAll() {
        List<UserPO> userPOList = userMapper.selectList(null);
        return userPOList.stream()
                .map(this::convertToEntity)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        userMapper.deleteById(id);
    }
    
    @Override
    public User update(User user) {
        UserPO userPO = convertToPO(user);
        userMapper.updateById(userPO);
        return convertToEntity(userPO);
    }
    
    /**
     * PO转实体
     */
    private User convertToEntity(UserPO po) {
        return User.builder()
                .id(po.getId())
                .username(po.getUsername())
                .nickname(po.getNickname())
                .email(po.getEmail())
                .phone(po.getPhone())
                .status(po.getStatus())
                .createTime(po.getCreateTime())
                .updateTime(po.getUpdateTime())
                .build();
    }
    
    /**
     * 实体转PO
     */
    private UserPO convertToPO(User entity) {
        return UserPO.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .nickname(entity.getNickname())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .status(entity.getStatus())
                .createTime(entity.getCreateTime())
                .updateTime(entity.getUpdateTime())
                .build();
    }
    
}
