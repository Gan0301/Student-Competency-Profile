package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.entity.sys_user;
import com.example.service.UserService;

/**
 * 用户控制器
 * 处理用户相关的HTTP请求
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // 允许跨域访问，开发环境使用
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录接口
     * POST /api/login
     * 
     * 请求体示例：
     * {
     *   "username": "admin",
     *   "password": "123456"
     * }
     * 
     * 成功响应示例：
     * {
     *   "success": true,
     *   "message": "登录成功",
     *   "user": {
     *     "id": 1,
     *     "username": "admin"
     *   }
     * }
     * 
     * 失败响应示例：
     * {
     *   "success": false,
     *   "message": "用户名或密码错误",
     *   "user": null
     * }
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // 验证请求参数
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new LoginResponse(false, "用户名不能为空"));
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new LoginResponse(false, "密码不能为空"));
        }

        // 调用Service进行登录验证
        sys_user user = userService.login(request.getUsername(), request.getPassword());

        // 根据验证结果返回响应
        if (user != null) {
            // 登录成功
            return ResponseEntity.ok(new LoginResponse(true, "登录成功", user));
        } else {
            // 登录失败
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse(false, "用户名或密码错误"));
        }
    }
}
