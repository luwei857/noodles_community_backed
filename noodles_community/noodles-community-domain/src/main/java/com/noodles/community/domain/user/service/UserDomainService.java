<<<<<<< HEAD
package com.noodles.community.domain.user.service;

import com.noodles.community.domain.user.entity.User;
import com.noodles.community.domain.user.repository.UserRepository;

/**
 * 用户领域服务
 * Domain层 - 领域服务，处理核心业务逻辑
 *
 * @author Noodles Community Team
 */
public class UserDomainService {

    private final UserRepository userRepository;

    public UserDomainService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 创建用户
     *
     * @param user 用户实体
     * @return 创建后的用户实体
     */
    public User createUser(User user) {
        // 检查用户名是否已存在
        // 这里应该添加具体的业务逻辑校验

        // 设置默认状态
        user.setStatus(User.Status.NORMAL.getCode());

        // 保存用户
        return userRepository.save(user);
    }

    /**
     * 激活用户
     *
     * @param userId 用户ID
     * @return 激活后的用户实体
     */
    public User activateUser(Long userId) {
        User user = userRepository.findById(userId);
        if (user != null) {
            user.setStatus(User.Status.NORMAL.getCode());
            return userRepository.save(user);
        }
        throw new RuntimeException("用户不存在");
    }

    /**
     * 禁用用户
     *
     * @param userId 用户ID
     * @return 禁用后的用户实体
     */
    public User disableUser(Long userId) {
        User user = userRepository.findById(userId);
        if (user != null) {
            user.setStatus(User.Status.DISABLED.getCode());
            return userRepository.save(user);
        }
        throw new RuntimeException("用户不存在");
    }

}
=======
public class UserDomainService {
    
}
>>>>>>> 77808ed8390b048f73f16872ba383d3fb32ae39a
