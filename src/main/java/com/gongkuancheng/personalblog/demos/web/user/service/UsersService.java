package com.gongkuancheng.personalblog.demos.web.user.service;

import com.gongkuancheng.personalblog.demos.web.user.dto.request.LoginRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.request.RegisterRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.response.LoginResponse;
import com.gongkuancheng.personalblog.demos.web.user.entity.Users;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author kuancheng0925
* @description 针对表【users(用户表)】的数据库操作Service
* @createDate 2026-04-24 15:15:32
*/
public interface UsersService extends IService<Users> {

    LoginResponse login(LoginRequest loginRequest);
    
    Boolean register(RegisterRequest registerRequest);
}
