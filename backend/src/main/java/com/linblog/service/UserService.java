package com.linblog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linblog.entity.User;
import com.linblog.mapper.UserMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Cacheable(value = "userList", key = "'list:' + page + ':' + size")
    public IPage<User> getUserList(int page, int size) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");
        return userMapper.selectPage(new Page<>(page, size), wrapper);
    }

    @Cacheable(value = "user", key = "#id")
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    @CacheEvict(value = {"user", "userList"}, allEntries = true)
    public void updateUser(User user) {
        userMapper.updateById(user);
    }

    @CacheEvict(value = {"user", "userList"}, allEntries = true)
    public void deleteUser(Long id) {
        userMapper.deleteById(id);
    }
    
    @Cacheable(value = "user", key = "'username:' + #username")
    public User getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    
    @CacheEvict(value = {"user", "userList"}, allEntries = true)
    public void clearCache() {
    }
}
