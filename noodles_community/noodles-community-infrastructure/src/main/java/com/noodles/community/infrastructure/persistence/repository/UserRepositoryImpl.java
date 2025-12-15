package com.noodles.community.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noodles.community.domain.user.entity.User;
import com.noodles.community.domain.user.repository.UserRepository;
import com.noodles.community.infrastructure.persistence.mapper.UserMapper;
import com.noodles.community.infrastructure.persistence.po.UserPO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

/**
 * 用户仓储实现
 * Infrastructure层 - 仓储的具体实现
 *
 * @author Noodles Community Team
 */
@Repository
public class UserRepositoryImpl extends ServiceImpl<UserMapper, UserPO> implements UserRepository {

    private final UserMapper userMapper;

    public UserRepositoryImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User save(User user) {
        UserPO userPO = convertToPO(user);
        if (user.getId() == null) {
            userMapper.insert(userPO);
        } else {
            userMapper.updateById(userPO);
        }
        return convertToEntity(userPO);
    }

    @Override
    public User findById(Long id) {
        UserPO userPO = userMapper.selectById(id);
        return convertToEntity(userPO);
    }

    /**
     * PO转Entity
     */
    private User convertToEntity(UserPO userPO) {
        if (userPO == null) {
            return null;
        }
        User user = new User();
        BeanUtils.copyProperties(userPO, user);
        return user;
    }

    /**
     * Entity转PO
     */
    private UserPO convertToPO(User user) {
        if (user == null) {
            return null;
        }
        UserPO userPO = new UserPO();
        BeanUtils.copyProperties(user, userPO);
        return userPO;
    }

}