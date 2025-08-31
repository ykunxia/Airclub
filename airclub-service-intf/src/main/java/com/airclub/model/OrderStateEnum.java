package com.airclub.model;

/***
 * 订单状态
 */
public enum OrderStateEnum {
    A("已下单", "A"),
    B("已排产", "B"),
    C("开始加工半成品", "C"),//已点验
    D("开始装窑", "D"),
    E("开始烧制", "E"),
    H("开始卸窑", "H"),
    I("开始打包入库", "I"),
    J("开始装车发运", "J"),
    K("已装车发运", "K"),
    XX("已删除", "0XX"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    OrderStateEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static OrderStateEnum getOrderStateEnum(String index) {
        for (OrderStateEnum orderStateEnum : OrderStateEnum.values()) {
            if (orderStateEnum.getIndex().equalsIgnoreCase(index)) {
                return orderStateEnum;
            }
        }
        return OrderStateEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (OrderStateEnum orderStateEnum : OrderStateEnum.values()) {
            if (orderStateEnum.getIndex().equalsIgnoreCase(index)) {
                return orderStateEnum.describe;
            }
        }
        return OrderStateEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
