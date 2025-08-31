package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/11/24 17:28
 */
public enum OperateTypeEnum {
    I("未审核", "I"),
    F("跟进", "F"),
    W("入库", "W"),
    G("放弃", "G"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    OperateTypeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static OperateTypeEnum getOperateTypeEnum(String index) {
        for (OperateTypeEnum operateTypeEnum : OperateTypeEnum.values()) {
            if (operateTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return operateTypeEnum;
            }
        }
        return OperateTypeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (OperateTypeEnum operateTypeEnum : OperateTypeEnum.values()) {
            if (operateTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return operateTypeEnum.describe;
            }
        }
        return OperateTypeEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
