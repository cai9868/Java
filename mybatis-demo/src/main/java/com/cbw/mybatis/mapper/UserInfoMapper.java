package com.cbw.mybatis.mapper;

import com.cbw.mybatis.model.UserInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;
@Mapper
public interface UserInfoMapper {
    @Select("select * from user_info")
    List<UserInfo> selectAll();

    @Select("SELECT * FROM `user_info` where id = #{id}")
    UserInfo selectAllById(Integer id);

    @Select("SELECT * FROM `user_info` where id = #{id}")
    List<UserInfo> selectAllById2( Integer id);

    @Select("SELECT * FROM user_info WHERE username = #{UserName} AND `password` = #{password} ")
    List<UserInfo> selectByNameAndPassword( @Param("UserName") String username,String password);

    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("INSERT INTO user_info (username,`password`,age) VALUES(#{username},#{password},#{age})")
    Integer insertUser(UserInfo userInfo);

    @Delete("DELETE FROM user_info WHERE id = #{id}")
    Integer DeleteUser(Integer id);

    @Update("UPDATE user_info SET delete_flag = #{deleteFlag} WHERE id = #{id}")
    Integer updateUser(UserInfo userInfo);
}
