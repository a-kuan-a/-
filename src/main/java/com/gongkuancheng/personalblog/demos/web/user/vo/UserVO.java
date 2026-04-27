package com.gongkuancheng.personalblog.demos.web.user.vo;

import lombok.Data;

import java.util.Date;

/**
 * 用户视图对象
 * 用于返回用户信息给前端
 */
@Data
public class UserVO {
    /**
     * 用户 ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像 URL
     */
    private String avatarUrl;

    /**
     * 个人简介
     */
    private String bio;

    /**
     * 性别：0-保密，1-男，2-女
     */
    private Integer gender;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 所在地
     */
    private String location;

    /**
     * 关注数
     */
    private Integer followingCount;

    /**
     * 粉丝数
     */
    private Integer followersCount;

    /**
     * 发布的菜谱数
     */
    private Integer recipesCount;

    /**
     * 收到的总点赞数
     */
    private Integer likesReceived;

    /**
     * 收藏数
     */
    private Integer collectionsCount;

    /**
     * 状态：0-禁用，1-正常，2-未激活
     */
    private String status;

    /**
     * 角色：1-普通用户，2-认证厨师，9-管理员
     */
    private String role;

    /**
     * 是否认证：0-否，1-是
     */
    private String isVerified;
}
