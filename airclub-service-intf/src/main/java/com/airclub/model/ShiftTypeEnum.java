package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/8/21 9:54
 */
public enum ShiftTypeEnum {
    A("半成品", "A"),
    B("装窑", "B"),
    C("烧结", "C"),
    D("成品检选", "D"),
    E("出入库", "E"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    ShiftTypeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static ShiftTypeEnum getShiftTypeEnum(String index) {
        for (ShiftTypeEnum shiftTypeEnum : ShiftTypeEnum.values()) {
            if (shiftTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return shiftTypeEnum;
            }
        }
        return ShiftTypeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (ShiftTypeEnum shiftTypeEnum : ShiftTypeEnum.values()) {
            if (shiftTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return shiftTypeEnum.describe;
            }
        }
        return ShiftTypeEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }

}
