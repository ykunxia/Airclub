package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/10/7 15:03
 */
public enum PositionTypeEnum {
    F("全职", "F"),
    P("兼职", "P"),
    I("实习", "I"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    PositionTypeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static PositionTypeEnum getPositionTypeEnum(String index) {
        for (PositionTypeEnum positionTypeEnum : PositionTypeEnum.values()) {
            if (positionTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return positionTypeEnum;
            }
        }
        return PositionTypeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (PositionTypeEnum positionTypeEnum : PositionTypeEnum.values()) {
            if (positionTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return positionTypeEnum.describe;
            }
        }
        return PositionTypeEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
