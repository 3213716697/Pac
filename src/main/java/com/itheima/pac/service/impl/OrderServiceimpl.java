package com.itheima.pac.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pac.DTO.ExpressOrderDTO;
import com.itheima.pac.VO.ExpressOrderVO;
import com.itheima.pac.entity.ExpressOrder;
import com.itheima.pac.mapper.Ordermapper;
import com.itheima.pac.service.OrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceimpl extends ServiceImpl<Ordermapper, ExpressOrder> implements OrderService {
    @Autowired
    Ordermapper ordermapper;


    @Override
    public void saveOrder(ExpressOrderDTO expressOrderDTO) {
        ExpressOrder expressOrder =  new ExpressOrder();
        BeanUtils.copyProperties(expressOrderDTO, expressOrder);
expressOrder.setCreatedAt(LocalDateTime.now());
expressOrder.setOrderId(UUID.randomUUID().toString());
this.save(expressOrder);



    }

    @Override
    public List<ExpressOrderVO> getOrderByUserId(String userId) {
        List<ExpressOrder> expressOrders = this.list(new LambdaQueryWrapper<ExpressOrder>().eq(ExpressOrder::getUserId, userId));
        List<ExpressOrderVO> expressOrderVOS = expressOrders.stream().map(expressOrder -> {
            ExpressOrderVO expressOrderVO = new ExpressOrderVO();
            BeanUtils.copyProperties(expressOrder, expressOrderVO);
            return expressOrderVO;
        }).collect(Collectors.toList());



        return expressOrderVOS;
    }


}
