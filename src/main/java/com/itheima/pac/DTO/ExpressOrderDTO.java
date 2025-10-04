package com.itheima.pac.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExpressOrderDTO {


        private String pickUpCode;
        private String deliveryName;
        private String pickupLocation;
        private String deliveryLocation;
        private String packageInfo;
        public enum PackageSize {
            small, large, extra_large
        }
        private PackageSize packageSize;
       // 使用 BigDecimal 以精确表示金额
        private LocalDateTime preferredDeliveryTime;
        private String remark;

        public ExpressOrderDTO(String pickupLocation, String deliveryLocation, String packageInfo, PackageSize packageSize, BigDecimal tip, LocalDateTime preferredDeliveryTime, String remark) {
            this.pickupLocation = pickupLocation;
            this.deliveryLocation = deliveryLocation;
            this.packageInfo = packageInfo;
            this.packageSize = packageSize;

            this.preferredDeliveryTime = preferredDeliveryTime;
            this.remark = remark;
        }

        public String getPickupLocation() {
            return pickupLocation;
        }

        public void setPickupLocation(String pickupLocation) {
            this.pickupLocation = pickupLocation;
        }

        public String getDeliveryLocation() {
            return deliveryLocation;
        }

        public void setDeliveryLocation(String deliveryLocation) {
            this.deliveryLocation = deliveryLocation;
        }

        public String getPackageInfo() {
            return packageInfo;
        }

        public void setPackageInfo(String packageInfo) {
            this.packageInfo = packageInfo;
        }

        public PackageSize getPackageSize() {
            return packageSize;
        }

        public void setPackageSize(PackageSize packageSize) {
            this.packageSize = packageSize;
        }

        public BigDecimal getTip() {
            return tip;
        }

        public void setTip(BigDecimal tip) {
            this.tip = tip;
        }

        public LocalDateTime getPreferredDeliveryTime() {
            return preferredDeliveryTime;
        }

        public void setPreferredDeliveryTime(LocalDateTime preferredDeliveryTime) {
            this.preferredDeliveryTime = preferredDeliveryTime;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        @Override
        public String toString() {
            return "Order{" +
                    "pickupLocation='" + pickupLocation + '\'' +
                    ", deliveryLocation='" + deliveryLocation + '\'' +
                    ", packageInfo='" + packageInfo + '\'' +
                    ", packageSize=" + packageSize +
                    ", tip=" + tip +
                    ", preferredDeliveryTime=" + preferredDeliveryTime +
                    ", remark='" + remark + '\'' +
                    '}';
        }

        public ExpressOrderDTO() {
        }
    }

