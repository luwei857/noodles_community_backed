package com.noodles.community.infrastructure.config;

import com.noodles.community.domain.user.repository.UserRepository;
import com.noodles.community.domain.user.service.UserDomainService;
import com.noodles.community.infrastructure.persistence.repository.UserRepositoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 领域层配置类
 * 用于注册领域服务Bean
 *
 * @author Noodles Community Team
 */
@Configuration
public class DomainConfig {

    @Bean
    public UserDomainService userDomainService(UserRepository userRepository) {
        return new UserDomainService(userRepository);
    }

}