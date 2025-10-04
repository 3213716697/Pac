package com.itheima.pac.controller;

import com.itheima.pac.DTO.ExpressOrderDTO;
import com.itheima.pac.VO.ExpressOrderVO;
import com.itheima.pac.entity.ExpressOrder;
import com.itheima.pac.service.OrderService;
import com.itheima.pac.service.impl.OrderServiceimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class ExpressOrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderServiceimpl orderServiceimpl;

    @PostMapping("/save")
    public void saveOrder(@RequestBody ExpressOrderDTO expressOrderDTO){
        orderService.saveOrder(expressOrderDTO);
    }
    @GetMapping("/list/{userId}")
    public List<ExpressOrderVO> getOrderByUserId(@PathVariable String userId){
        // 调用服务层方法根据用户ID查询订单
        return orderService.getOrderByUserId(userId);

    }
    @GetMapping("/list/{orderId}")
    public ExpressOrder getOrder(@PathVariable String orderId) {
        // 调用服务层方法根据订单ID查询订单
        return orderServiceimpl.getById(orderId);
    }

}
