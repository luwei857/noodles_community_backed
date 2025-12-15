package com.noodles.community.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.noodles.community.infrastructure.persistence.po.UserPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper
 * Infrastructure层 - 数据访问层
 * 
 * @author Noodles Community Team
 */
@Mapper
public interface UserMapper extends BaseMapper<UserPO> {
    
}
