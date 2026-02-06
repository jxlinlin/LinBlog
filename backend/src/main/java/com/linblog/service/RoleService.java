package com.linblog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linblog.entity.Role;
import com.linblog.mapper.RoleMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private final RoleMapper roleMapper;

    public RoleService(RoleMapper roleMapper) {
        this.roleMapper = roleMapper;
    }

    @Cacheable(value = "roleList", key = "'list:' + page + ':' + size")
    public IPage<Role> getRoleList(int page, int size) {
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");
        return roleMapper.selectPage(new Page<>(page, size), wrapper);
    }

    @Cacheable(value = "role", key = "#id")
    public Role getRoleById(Long id) {
        return roleMapper.selectById(id);
    }

    @CacheEvict(value = {"role", "roleList"}, allEntries = true)
    public void updateRole(Role role) {
        roleMapper.updateById(role);
    }

    @CacheEvict(value = {"role", "roleList"}, allEntries = true)
    public void deleteRole(Long id) {
        roleMapper.deleteById(id);
    }
    
    @CacheEvict(value = {"role", "roleList"}, allEntries = true)
    public void clearCache() {
    }
}
