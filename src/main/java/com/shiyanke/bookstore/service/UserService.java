package com.shiyanke.bookstore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shiyanke.bookstore.dto.LoginDTO;
import com.shiyanke.bookstore.entity.User;


public interface UserService extends IService<User> {
    /**
     * 用户登录
     */
    String login(LoginDTO loginDTO);
}