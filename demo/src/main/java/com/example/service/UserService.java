package com.example.service;

import java.util.Optional;

import com.example.entity.sys_user;
import com.example.repository.sys_uesrRepository;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;


@Service
public class UserService {

    private final sys_uesrRepository userRepository;

    public UserService(sys_uesrRepository userRepository) {
        this.userRepository = userRepository;
    }

    public sys_user login(String username, String password) {
        // 通过用户名查找用户
        Optional<sys_user> userOptional = userRepository.findByUsername(username);
        
        // 如果用户存在，验证密码
        if(userOptional.isPresent()){
            sys_user user = userOptional.get();
            // 验证密码是否匹配（注意：生产环境应使用加密密码，这里简化处理）
            if(password != null && password.equals(user.getPassword())){
                return user;
            }
        }
        // 用户不存在或密码错误，返回null
        return null;
    }
}