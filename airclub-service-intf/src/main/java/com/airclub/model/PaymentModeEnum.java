package com.airclub.model;

public enum PaymentModeEnum {
    E("电子承兑", "E"),
    C("现金支付", "C"),
    B("银行转账", "B"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    PaymentModeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static PaymentModeEnum getPaymentModeEnum(String index) {
        for (PaymentModeEnum paymentModeEnum : PaymentModeEnum.values()) {
            if (paymentModeEnum.getIndex().equalsIgnoreCase(index)) {
                return paymentModeEnum;
            }
        }
        return PaymentModeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (PaymentModeEnum paymentModeEnum : PaymentModeEnum.values()) {
            if (paymentModeEnum.getIndex().equalsIgnoreCase(index)) {
                return paymentModeEnum.describe;
            }
        }
        return PaymentModeEnum.unknown.describe;
    }

    // 普通方法
    public static String getIndex(String describe) {
        for (PaymentModeEnum paymentModeEnum : PaymentModeEnum.values()) {
            if (paymentModeEnum.getDescribe().equalsIgnoreCase(describe)) {
                return paymentModeEnum.index;
            }
        }
        return PaymentModeEnum.unknown.index;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
