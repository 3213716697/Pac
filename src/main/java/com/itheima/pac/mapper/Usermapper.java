package com.itheima.pac.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pac.DTO.UserLoginDTO;
import com.itheima.pac.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface Usermapper extends BaseMapper<User> {
    @Select("select * from pa.wxuser where openid = #{openid}")
    public User select (String openid);
    @Insert("insert into pa.wxuser (openid, name, phone, sex, id_number, avatar, create_time) VALUES (#{openid}, #{name}, #{phone}, #{sex}, #{idNumber}, #{avatar}, #{createTime})")
        public void insertUser(User user);
        @Select("select * from pa.wxuser where name = #{name} and password = #{password}")
        public User selectPassword(UserLoginDTO userLoginDTO);

}
