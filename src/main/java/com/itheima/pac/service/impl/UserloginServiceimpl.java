package com.itheima.pac.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


import com.itheima.pac.DTO.UserLoginDTO;
import com.itheima.pac.HttpClientUtil;
import com.itheima.pac.constant.MessageConstant;
import com.itheima.pac.entity.User;
import com.itheima.pac.exception.LoginFailedException;
import com.itheima.pac.mapper.Usermapper;
import com.itheima.pac.properties.WeChatProperties;
import com.itheima.pac.service.UserloginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserloginServiceimpl  extends ServiceImpl<Usermapper, User> implements UserloginService {
    @Autowired
    private WeChatProperties properties;
    @Autowired
    private Usermapper usermapper;
    public static final String wxlogin = "http://api.weixin.qq.com/sns/jscode2session";
    @Override
    public User weixinLogin(UserLoginDTO userLoginDTO) throws JsonProcessingException {
        if (userLoginDTO.getPassword() == null) {
            Map<String, String> map = new HashMap<>();
            map.put("appid", properties.getAppid());
            map.put("secret", properties.getSecret());
            map.put("js_code", userLoginDTO.getCode());
            map.put("grant_type", "authorization_code");

            String json = HttpClientUtil.doGet(wxlogin, map);
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(json);
            String openid = jsonNode.get("openid").asText();
            if (openid == null) {
                throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
            }
           User user = usermapper.select(openid);
            if (user == null) {
                user.setOpenid(openid);
                user.setCreateTime(LocalDateTime.now());
                usermapper.insertUser(user);
            }
            return user;
        }
        else {
            User user = usermapper.selectPassword(userLoginDTO);
            if (user == null) {
                throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
            }
            return user;
        }
    }}
