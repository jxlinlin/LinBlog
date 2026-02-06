package com.linblog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linblog.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    @Delete("DELETE FROM sys_user WHERE username = #{username}")
    int deleteByUsername(@Param("username") String username);
    
    @Select("SELECT * FROM sys_user WHERE username = #{username}")
    User selectByUsername(@Param("username") String username);
}