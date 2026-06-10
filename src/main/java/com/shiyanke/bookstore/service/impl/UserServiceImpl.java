package com.shiyanke.bookstore.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.shiyanke.bookstore.commen.JwtUtil;
import com.shiyanke.bookstore.dto.LoginDTO;
import com.shiyanke.bookstore.entity.User;
import com.shiyanke.bookstore.mapper.UserMapper;
import com.shiyanke.bookstore.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public String login(LoginDTO loginDTO) {
        if (!StringUtils.hasText(loginDTO.getUsername())) {
            throw new RuntimeException("用户名不能为空");
        }
        if (!StringUtils.hasText(loginDTO.getPassword())) {
            throw new RuntimeException("密码不能为空");
        }

        User user = this.getOne(new QueryWrapper<User>().eq("username", loginDTO.getUsername()));
        if (user == null || !BCrypt.checkpw(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        return JwtUtil.generateToken(user.getId(), user.getRole());
    }
}
