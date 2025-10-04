package com.itheima.pac.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pac.DTO.ExpressOrderDTO;
import com.itheima.pac.VO.ExpressOrderVO;
import com.itheima.pac.entity.ExpressOrder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService extends IService<ExpressOrder> {
public  void saveOrder(ExpressOrderDTO expressOrderDTO);
public List<ExpressOrderVO> getOrderByUserId(String userId);



}
