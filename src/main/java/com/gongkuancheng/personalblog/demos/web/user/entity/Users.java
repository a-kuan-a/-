package com.gongkuancheng.personalblog.demos.web.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 用户表
 * @TableName users
 */
@TableName(value ="users")
@Data
public class Users {
    /**
     * 用户ID，主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户名，唯一，用于登录
     */
    private String username;

    /**
     * 密码哈希（bcrypt）
     */
    private String passwordHash;

    /**
     * 邮箱，唯一，用于登录和找回密码
     */
    private String email;

    /**
     * 手机号，可选
     */
    private String phone;

    /**
     * 昵称，展示用
     */
    private String nickname;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 个人简介/签名
     */
    private String bio;

    /**
     * 性别：0-保密, 1-男, 2-女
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
     * 状态：0-禁用, 1-正常, 2-未激活
     */
    private Integer status;

    /**
     * 角色：1-普通用户, 2-认证厨师, 9-管理员
     */
    private Integer role;

    /**
     * 是否认证：0-否, 1-是
     */
    private Integer isVerified;

    /**
     * 最后登录时间
     */
    private Date lastLoginAt;

    /**
     * 最后登录IP（支持IPv6）
     */
    private String lastLoginIp;

    /**
     * 邮箱验证时间
     */
    private Date emailVerifiedAt;

    /**
     * 注册时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;

    /**
     * 软删除时间
     */
    private Date deletedAt;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Users other = (Users) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getUsername() == null ? other.getUsername() == null : this.getUsername().equals(other.getUsername()))
            && (this.getPasswordHash() == null ? other.getPasswordHash() == null : this.getPasswordHash().equals(other.getPasswordHash()))
            && (this.getEmail() == null ? other.getEmail() == null : this.getEmail().equals(other.getEmail()))
            && (this.getPhone() == null ? other.getPhone() == null : this.getPhone().equals(other.getPhone()))
            && (this.getNickname() == null ? other.getNickname() == null : this.getNickname().equals(other.getNickname()))
            && (this.getAvatarUrl() == null ? other.getAvatarUrl() == null : this.getAvatarUrl().equals(other.getAvatarUrl()))
            && (this.getBio() == null ? other.getBio() == null : this.getBio().equals(other.getBio()))
            && (this.getGender() == null ? other.getGender() == null : this.getGender().equals(other.getGender()))
            && (this.getBirthday() == null ? other.getBirthday() == null : this.getBirthday().equals(other.getBirthday()))
            && (this.getLocation() == null ? other.getLocation() == null : this.getLocation().equals(other.getLocation()))
            && (this.getFollowingCount() == null ? other.getFollowingCount() == null : this.getFollowingCount().equals(other.getFollowingCount()))
            && (this.getFollowersCount() == null ? other.getFollowersCount() == null : this.getFollowersCount().equals(other.getFollowersCount()))
            && (this.getRecipesCount() == null ? other.getRecipesCount() == null : this.getRecipesCount().equals(other.getRecipesCount()))
            && (this.getLikesReceived() == null ? other.getLikesReceived() == null : this.getLikesReceived().equals(other.getLikesReceived()))
            && (this.getCollectionsCount() == null ? other.getCollectionsCount() == null : this.getCollectionsCount().equals(other.getCollectionsCount()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getRole() == null ? other.getRole() == null : this.getRole().equals(other.getRole()))
            && (this.getIsVerified() == null ? other.getIsVerified() == null : this.getIsVerified().equals(other.getIsVerified()))
            && (this.getLastLoginAt() == null ? other.getLastLoginAt() == null : this.getLastLoginAt().equals(other.getLastLoginAt()))
            && (this.getLastLoginIp() == null ? other.getLastLoginIp() == null : this.getLastLoginIp().equals(other.getLastLoginIp()))
            && (this.getEmailVerifiedAt() == null ? other.getEmailVerifiedAt() == null : this.getEmailVerifiedAt().equals(other.getEmailVerifiedAt()))
            && (this.getCreatedAt() == null ? other.getCreatedAt() == null : this.getCreatedAt().equals(other.getCreatedAt()))
            && (this.getUpdatedAt() == null ? other.getUpdatedAt() == null : this.getUpdatedAt().equals(other.getUpdatedAt()))
            && (this.getDeletedAt() == null ? other.getDeletedAt() == null : this.getDeletedAt().equals(other.getDeletedAt()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getUsername() == null) ? 0 : getUsername().hashCode());
        result = prime * result + ((getPasswordHash() == null) ? 0 : getPasswordHash().hashCode());
        result = prime * result + ((getEmail() == null) ? 0 : getEmail().hashCode());
        result = prime * result + ((getPhone() == null) ? 0 : getPhone().hashCode());
        result = prime * result + ((getNickname() == null) ? 0 : getNickname().hashCode());
        result = prime * result + ((getAvatarUrl() == null) ? 0 : getAvatarUrl().hashCode());
        result = prime * result + ((getBio() == null) ? 0 : getBio().hashCode());
        result = prime * result + ((getGender() == null) ? 0 : getGender().hashCode());
        result = prime * result + ((getBirthday() == null) ? 0 : getBirthday().hashCode());
        result = prime * result + ((getLocation() == null) ? 0 : getLocation().hashCode());
        result = prime * result + ((getFollowingCount() == null) ? 0 : getFollowingCount().hashCode());
        result = prime * result + ((getFollowersCount() == null) ? 0 : getFollowersCount().hashCode());
        result = prime * result + ((getRecipesCount() == null) ? 0 : getRecipesCount().hashCode());
        result = prime * result + ((getLikesReceived() == null) ? 0 : getLikesReceived().hashCode());
        result = prime * result + ((getCollectionsCount() == null) ? 0 : getCollectionsCount().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getRole() == null) ? 0 : getRole().hashCode());
        result = prime * result + ((getIsVerified() == null) ? 0 : getIsVerified().hashCode());
        result = prime * result + ((getLastLoginAt() == null) ? 0 : getLastLoginAt().hashCode());
        result = prime * result + ((getLastLoginIp() == null) ? 0 : getLastLoginIp().hashCode());
        result = prime * result + ((getEmailVerifiedAt() == null) ? 0 : getEmailVerifiedAt().hashCode());
        result = prime * result + ((getCreatedAt() == null) ? 0 : getCreatedAt().hashCode());
        result = prime * result + ((getUpdatedAt() == null) ? 0 : getUpdatedAt().hashCode());
        result = prime * result + ((getDeletedAt() == null) ? 0 : getDeletedAt().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", username=").append(username);
        sb.append(", passwordHash=").append(passwordHash);
        sb.append(", email=").append(email);
        sb.append(", phone=").append(phone);
        sb.append(", nickname=").append(nickname);
        sb.append(", avatarUrl=").append(avatarUrl);
        sb.append(", bio=").append(bio);
        sb.append(", gender=").append(gender);
        sb.append(", birthday=").append(birthday);
        sb.append(", location=").append(location);
        sb.append(", followingCount=").append(followingCount);
        sb.append(", followersCount=").append(followersCount);
        sb.append(", recipesCount=").append(recipesCount);
        sb.append(", likesReceived=").append(likesReceived);
        sb.append(", collectionsCount=").append(collectionsCount);
        sb.append(", status=").append(status);
        sb.append(", role=").append(role);
        sb.append(", isVerified=").append(isVerified);
        sb.append(", lastLoginAt=").append(lastLoginAt);
        sb.append(", lastLoginIp=").append(lastLoginIp);
        sb.append(", emailVerifiedAt=").append(emailVerifiedAt);
        sb.append(", createdAt=").append(createdAt);
        sb.append(", updatedAt=").append(updatedAt);
        sb.append(", deletedAt=").append(deletedAt);
        sb.append("]");
        return sb.toString();
    }
}