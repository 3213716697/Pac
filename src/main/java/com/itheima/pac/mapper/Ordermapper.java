package com.itheima.pac.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pac.entity.ExpressOrder;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper

public interface Ordermapper extends BaseMapper<ExpressOrder> {
 @Insert("insert into list (user_id, p_location, d_location, size, package_info, tip, remark, status, runner_id, create_time, accept_time, deliver_time, amount) VALUES (#{userId},#{pickupLocation},#{deliveryLocation},#{size},#{packageInfo},#{tip},#{remark},#{status},#{runnerId},#{createdAt},#{acceptedAt},#{deliveredAt},#{totalAmount})")
 public void insertOrder(ExpressOrder expressOrder);



}
