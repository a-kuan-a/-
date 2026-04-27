package com.gongkuancheng.personalblog.demos.web.user.mapper;

import com.gongkuancheng.personalblog.demos.web.user.entity.Users;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author kuancheng0925
* @description 针对表【users(用户表)】的数据库操作Mapper
* @createDate 2026-04-24 15:15:32
* @Entity com.gongkuancheng.personalblog.demos.web.user.entity.Users
*/
@Mapper
public interface UsersMapper extends BaseMapper<Users> {

}




