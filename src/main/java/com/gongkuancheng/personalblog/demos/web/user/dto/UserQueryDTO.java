package com.gongkuancheng.personalblog.demos.web.user.dto;

import lombok.Data;

/**
 * 用户查询 DTO
 * 用于接收用户查询条件
 */
@Data
public class UserQueryDTO {
    /**
     * 手机号（模糊查询）
     */
    private String phone;

    /**
     * 用户名（模糊查询）
     */
    private String username;

    /**
     * 昵称（模糊查询）
     */
    private String nickname;
}
