package com.gongkuancheng.personalblog.demos.web.user.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {


    @Schema(description = "登录令牌")
    private String token;

    @Schema(description = "用户编号（id）")
    private String userId;

    @Schema(description = "昵称（员工展示名）")
    private String nickname;

    @Schema(description = "手机号（员工登录手机号）")
    private String phone;

    @Schema(description = "角色id（role）")
    private String roleId;

}
