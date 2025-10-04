package com.itheima.pac.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;


import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ExpressOrder {
    private String orderId;
    private String deliveryName;
    private String pickUpCode;
    /**
     * 订单ID
     * 可选
     */
    private String id;

    /**
     * 发布订单的用户ID
     * 可选
     */
    private String userId;

    /**
     * 接单的快递员ID
     * 可为 null
     * 可选
     */
    private String runnerId;

    /**
     * 取件地点
     * 可选
     */
    private String pickupLocation;

    /**
     * 送达地点
     * 可选
     */
    private String deliveryLocation;

    /**
     * 快递信息
     * 可选
     */
    private String packageInfo;

    /**
     * 包裹尺寸
     * 可选
     * 枚举值: small, medium, large, extra_large
     */
    public enum PackageSize {
        small, medium, large, extra_large
    }

    private PackageSize packageSize;

    /**
     * 基础费用 (根据尺寸计算)
     * 可选
     */

    /**
     * 小费
     * 可选
     */

    /**
     * 总金额 (基础费用 + 小费)
     * 可选
     */
    private Float totalAmount;

    /**
     * 备注信息
     * 可选
     */
    private String remark;

    /**
     * 期望送达时间
     * 可为 null
     * 可选
     */
    private LocalDateTime preferredDeliveryTime;

    /**
     * 订单状态
     * 可选
     * 枚举值: pending, accepted, picked_up, delivered, paid
     */
    public enum Status {
        pending, accepted, picked_up, delivered, paid
    }

    private Status status;

    /**
     * 订单创建时间
     * 可选
     */
    private LocalDateTime createdAt;

    /**
     * 订单被接单时间
     * 可为 null
     * 可选
     */
    private LocalDateTime acceptedAt;

    /**
     * 订单被取件时间
     * 可为 null
     * 可选
     */
    private LocalDateTime pickedUpAt;

    /**
     * 订单被送达时间
     * 可为 null
     * 可选
     */
    private LocalDateTime deliveredAt;}



    /**
     * 订单支付完成时间
     * 可为 null
     * 可选
     */

