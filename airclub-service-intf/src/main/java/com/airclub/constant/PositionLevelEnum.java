package com.airclub.constant;

/***
 * 职位级别
 ***/
public enum PositionLevelEnum {
    P1("P1", "1"),
    P2("P2", "2"),
    P3("P3", "3"),
    P4("P4", "4"),
    P5("P5", "5"),
    P6("P6", "6"),
    UNKNOWN("丢失", "U");
    // 描述
    private String describe;

    private String index;

    // 构造方法
    PositionLevelEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static PositionLevelEnum getPositionLevelEnum(String index) {
        for (PositionLevelEnum PositionLevelEnum : PositionLevelEnum.values()) {
            if (PositionLevelEnum.getIndex().equalsIgnoreCase(index)) {
                return PositionLevelEnum;
            }
        }
        return PositionLevelEnum.UNKNOWN;
    }

    // 普通方法
    public static String getName(String index) {
        for (PositionLevelEnum PositionLevelEnum : PositionLevelEnum.values()) {
            if (PositionLevelEnum.getIndex().equalsIgnoreCase(index)) {
                return PositionLevelEnum.describe;
            }
        }
        return PositionLevelEnum.UNKNOWN.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
