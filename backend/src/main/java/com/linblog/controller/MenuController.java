package com.linblog.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.linblog.entity.Menu;
import com.linblog.service.MenuService;
import com.linblog.util.Result;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/list")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<IPage<Menu>> getMenuList(@RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        return Result.success(menuService.getMenuList(page, size));
    }

    @GetMapping("/{id}")
    public Result<Menu> getMenuById(@PathVariable Long id) {
        return Result.success(menuService.getMenuById(id));
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> updateMenu(@RequestBody Menu menu) {
        menuService.updateMenu(menu);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return Result.success();
    }
}
