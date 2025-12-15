package com.noodles.community.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户领域实体
 * Domain层 - 核心业务实体
 * 
 * @author Noodles Community Team
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    /**
     * 用户ID
     */
    private Long id;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 昵称
     */
    private String nickname;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 电话
     */
    private String phone;
    
    /**
     * 用户状态: 0-禁用 1-启用
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 业务方法：验证用户是否激活
     */
    public boolean isActive() {
        return status != null && status == 1;
    }
    
    /**
     * 业务方法：激活用户
     */
    public void activate() {
        this.status = 1;
    }
    
    /**
     * 业务方法：禁用用户
     */
    public void disable() {
        this.status = 0;
    }
    
}
