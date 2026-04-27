package com.gongkuancheng.personalblog.demos.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gongkuancheng.personalblog.demos.web.common.security.PasswordEncoderUtil;
import com.gongkuancheng.personalblog.demos.web.common.util.JwtTokenUtil;
import com.gongkuancheng.personalblog.demos.web.user.dto.request.LoginRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.request.RegisterRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.response.LoginResponse;
import com.gongkuancheng.personalblog.demos.web.user.entity.Users;
import com.gongkuancheng.personalblog.demos.web.user.service.UsersService;
import com.gongkuancheng.personalblog.demos.web.user.mapper.UsersMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* @author kuancheng0925
* @description 针对表【users(用户表)】的数据库操作Service实现
* @createDate 2026-04-24 15:15:32
*/

@RequiredArgsConstructor
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users>
    implements UsersService{

    private final JwtTokenUtil jwtTokenUtil;
    private final UsersMapper usersMapper;


    @Override
    public LoginResponse login(LoginRequest loginRequest) {

        //根据手机号查询用户 判断是否注册
        List<Users> users = usersMapper.selectList(new QueryWrapper<Users>().eq("phone", loginRequest.getPhone()));

        //未注册报 账号不存在
        if (users == null || users.isEmpty()) {
            throw new RuntimeException("账号不存在");
        }
        //校验密码是否正确
        if (!PasswordEncoderUtil.matches(loginRequest.getPassword(), users.get(0).getPasswordHash())) {
            throw new RuntimeException("密码错误");
        }

        //生成token
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", users.get(0).getId());
        claims.put("username", users.get(0).getUsername());
        claims.put("phone", users.get(0).getPhone());
        claims.put("nickname", users.get(0).getNickname());
        claims.put("role", users.get(0).getRole());

        String token = jwtTokenUtil.generateToken(users.get(0).getPhone(), claims);

        //返回结果
        LoginResponse loginResponse = new LoginResponse(token, users.get(0).getId().toString(), users.get(0).getNickname(), users.get(0).getPhone(), users.get(0).getRole().toString());


        return loginResponse;
    }

    @Override
    public Boolean register(RegisterRequest registerRequest) {
        // 检查用户名是否已存在
        List<Users> usersByUsername = usersMapper.selectList(new QueryWrapper<Users>().eq("username", registerRequest.getUsername()));
        if (!usersByUsername.isEmpty()) {
            throw new RuntimeException("用户名已存在");
        }

        // 检查邮箱是否已存在
        List<Users> usersByEmail = usersMapper.selectList(new QueryWrapper<Users>().eq("email", registerRequest.getEmail()));
        if (!usersByEmail.isEmpty()) {
            throw new RuntimeException("邮箱已存在");
        }

        // 检查手机号是否已存在
        List<Users> usersByPhone = usersMapper.selectList(new QueryWrapper<Users>().eq("phone", registerRequest.getPhone()));
        if (!usersByPhone.isEmpty()) {
            throw new RuntimeException("手机号已存在");
        }

        // 对密码进行加密
        String passwordHash = PasswordEncoderUtil.encode(registerRequest.getPassword());

        // 创建用户实体
        Users user = new Users();
        user.setUsername(registerRequest.getUsername());
        user.setPasswordHash(passwordHash);
        user.setEmail(registerRequest.getEmail());
        user.setPhone(registerRequest.getPhone());
        user.setNickname(registerRequest.getUsername()); // 默认使用用户名为昵称
        user.setStatus(1); // 默认为正常状态
        user.setRole(1); // 默认为普通用户
        user.setIsVerified(0); // 默认未认证

        // 保存用户
        return usersMapper.insert(user) > 0;
    }
}




