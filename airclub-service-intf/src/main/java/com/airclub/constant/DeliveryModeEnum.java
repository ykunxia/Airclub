package com.airclub.constant;

/***
 * 配送方式
 * 来车自提(默认)：T-Take their
 * 本厂车送：E-Express
 ***/
public enum DeliveryModeEnum {
    TAKE_THEIR("来车自提", "T"),
    EXPRESS("本厂车送", "E"),
    RAIL("火车运输", "R"),
    UNKNOWN("丢失", "U");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    DeliveryModeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static DeliveryModeEnum getDeliveryModeEnum(String index) {
        for (DeliveryModeEnum deliveryModeEnum : DeliveryModeEnum.values()) {
            if (deliveryModeEnum.getIndex().equalsIgnoreCase(index)) {
                return deliveryModeEnum;
            }
        }
        return DeliveryModeEnum.UNKNOWN;
    }

    // 普通方法
    public static String getName(String index) {
        for (DeliveryModeEnum deliveryModeEnum : DeliveryModeEnum.values()) {
            if (deliveryModeEnum.getIndex().equalsIgnoreCase(index)) {
                return deliveryModeEnum.describe;
            }
        }
        return DeliveryModeEnum.UNKNOWN.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
