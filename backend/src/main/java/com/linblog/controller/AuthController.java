package com.linblog.controller;

import com.linblog.service.AuthService;
import com.linblog.util.Result;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        Map<String, String> token = authService.login(username, password);
        return Result.success("登录成功", token);
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        String nickname = request.get("nickname");
        authService.register(username, password, nickname);
        return Result.success();
    }
}