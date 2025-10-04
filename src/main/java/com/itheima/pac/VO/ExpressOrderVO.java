package com.itheima.pac.VO;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
public class ExpressOrderVO {
    private int expressOrderId;
     private int id;
    private String userId;
    private LocalDateTime createdAt;
    private String status;
    private Float totalAmount;


}
