package com.itheima.pac.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itheima.pac.DTO.UserLoginDTO;
import com.itheima.pac.entity.User;

import com.itheima.pac.properties.JwtProperties;
import com.itheima.pac.result.Result;
import com.itheima.pac.service.UserloginService;
import com.itheima.pac.utils.JwtUtil;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/user")
public class UserLogincontroller {
    @Autowired
    private JwtProperties jwtProperties;
    @Autowired
    private UserloginService userloginService;

    @PostMapping("/login")
    public Result<String> PassWordlogin(@RequestBody UserLoginDTO userLoginDTO) throws JsonProcessingException {
        User user = userloginService.weixinLogin(userLoginDTO);
        Map<String,Object> claim = new HashMap<>();
        claim.put("openId", user.getOpenid());
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String encodedKey = Encoders.BASE64.encode(key.getEncoded());
      String token = JwtUtil.createJWT(encodedKey,jwtProperties.getUserTtl(),claim,jwtProperties.getUserAlgorithm());


        return Result.success(token);
    }




}
