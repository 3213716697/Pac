package com.itheima.pac.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;

import com.itheima.pac.DTO.UserLoginDTO;
import com.itheima.pac.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserloginService extends IService<User> {
    public User weixinLogin(UserLoginDTO userLoginDTO) throws JsonProcessingException;

}
