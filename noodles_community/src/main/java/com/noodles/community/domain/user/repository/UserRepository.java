package com.noodles.community.domain.user.repository;

import com.noodles.community.domain.user.entity.User;

/**
 * 用户仓储接口
 * Domain层 - 仓储接口
 *
 * @author Noodles Community Team
 */
public interface UserRepository {

    /**
     * 保存用户
     *
     * @param user 用户实体
     * @return 保存后的用户实体
     */
    User save(User user);

    /**
     * 根据ID查找用户
     *
     * @param id 用户ID
     * @return 用户实体，如果不存在返回null
     */
    User findById(Long id);

}