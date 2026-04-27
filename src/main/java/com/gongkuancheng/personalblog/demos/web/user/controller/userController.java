package com.gongkuancheng.personalblog.demos.web.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gongkuancheng.personalblog.demos.web.common.rest.RestResult;
import com.gongkuancheng.personalblog.demos.web.user.dto.UserQueryDTO;
import com.gongkuancheng.personalblog.demos.web.user.dto.request.LoginRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.request.RegisterRequest;
import com.gongkuancheng.personalblog.demos.web.user.dto.response.LoginResponse;
import com.gongkuancheng.personalblog.demos.web.user.entity.Users;
import com.gongkuancheng.personalblog.demos.web.user.service.UsersService;
import com.gongkuancheng.personalblog.demos.web.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;



@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class userController {

    private final UsersService usersService;


    /*
    * 登录
    * */
    @PostMapping("/login")
    public RestResult<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse user = usersService.login(loginRequest);
        return  RestResult.success(user);
    }

    /**
     * 查询所有用户（支持条件筛选）
     * @param queryDTO 查询条件
     * @return 用户列表
     */
    @PostMapping("/list")
    public List<UserVO> listUsers(@RequestBody UserQueryDTO queryDTO) {
        LambdaQueryWrapper<Users> wrapper = new LambdaQueryWrapper<>();

        // 手机号模糊查询
        if (queryDTO.getPhone() != null && !queryDTO.getPhone().isEmpty()) {
            wrapper.like(Users::getPhone, queryDTO.getPhone());
        }

        // 用户名模糊查询
        if (queryDTO.getUsername() != null && !queryDTO.getUsername().isEmpty()) {
            wrapper.like(Users::getUsername, queryDTO.getUsername());
        }

        // 昵称模糊查询
        if (queryDTO.getNickname() != null && !queryDTO.getNickname().isEmpty()) {
            wrapper.like(Users::getNickname, queryDTO.getNickname());
        }

        List<Users> users = usersService.list(wrapper);

        return users.stream().map(this::convertToVO).collect(Collectors.toList());
    }



    /*
    * 注册用户
    * */
    @PostMapping("/register")
    public RestResult<Boolean> register(@RequestBody RegisterRequest registerRequest) {
        Boolean result = usersService.register(registerRequest);
        return RestResult.success(result);
    }









    /**
     * 将Users实体转换为UserVO
     */
    private UserVO convertToVO(Users user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getEmail());
        vo.setPhone(user.getPhone());
        vo.setNickname(user.getNickname());
        vo.setAvatarUrl(user.getAvatarUrl());
        vo.setBio(user.getBio());
        vo.setGender(user.getGender());
        vo.setBirthday(user.getBirthday());
        vo.setLocation(user.getLocation());
        vo.setFollowingCount(user.getFollowingCount());
        vo.setFollowersCount(user.getFollowersCount());
        vo.setRecipesCount(user.getRecipesCount());
        vo.setLikesReceived(user.getLikesReceived());
        vo.setCollectionsCount(user.getCollectionsCount());
        vo.setStatus(convertStatus(user.getStatus()));
        vo.setRole(convertRole(user.getRole()));
        vo.setIsVerified(convertIsVerified(user.getIsVerified()));
        return vo;
    }

    private String convertStatus(Integer status) {
        if (status == null) return null;
        return switch (status) {
            case 0 -> "禁用";
            case 1 -> "正常";
            case 2 -> "未激活";
            default -> "未知";
        };
    }

    private String convertRole(Integer role) {
        if (role == null) return null;
        return switch (role) {
            case 1 -> "普通用户";
            case 2 -> "认证厨师";
            case 9 -> "管理员";
            default -> "未知";
        };
    }

    private String convertIsVerified(Integer isVerified) {
        if (isVerified == null) return null;
        return switch (isVerified) {
            case 0 -> "否";
            case 1 -> "是";
            default -> "未知";
        };
    }



}
