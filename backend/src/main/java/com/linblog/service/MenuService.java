package com.linblog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linblog.entity.Menu;
import com.linblog.mapper.MenuMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    private final MenuMapper menuMapper;

    public MenuService(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    @Cacheable(value = "menuList", key = "'list:' + page + ':' + size")
    public IPage<Menu> getMenuList(int page, int size) {
        QueryWrapper<Menu> wrapper = new QueryWrapper<>();
        wrapper.eq("deleted", 0);
        wrapper.orderByAsc("sort");
        return menuMapper.selectPage(new Page<>(page, size), wrapper);
    }

    @Cacheable(value = "menu", key = "#id")
    public Menu getMenuById(Long id) {
        return menuMapper.selectById(id);
    }

    @CacheEvict(value = {"menu", "menuList"}, allEntries = true)
    public void updateMenu(Menu menu) {
        menuMapper.updateById(menu);
    }

    @CacheEvict(value = {"menu", "menuList"}, allEntries = true)
    public void deleteMenu(Long id) {
        menuMapper.deleteById(id);
    }
    
    @CacheEvict(value = {"menu", "menuList"}, allEntries = true)
    public void clearCache() {
    }
}
