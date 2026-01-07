package com.example.dto;

import com.example.entity.sys_user;

/**
 * 登录响应数据传输对象
 * 用于统一返回登录结果给前端
 */
public class LoginResponse {
    private boolean success;
    private String message;
    private sys_user user;

    // 无参构造函数
    public LoginResponse() {
    }

    // 有参构造函数
    public LoginResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public LoginResponse(boolean success, String message, sys_user user) {
        this.success = success;
        this.message = message;
        this.user = user;
    }

    // Getter 和 Setter 方法
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public sys_user getUser() {
        return user;
    }

    public void setUser(sys_user user) {
        this.user = user;
    }
}
