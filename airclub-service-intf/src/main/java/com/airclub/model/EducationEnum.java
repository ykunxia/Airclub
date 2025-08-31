package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 13:31
 */
public enum EducationEnum {
    C("大专", "C"),
    U("本科", "U"),
    M("硕士", "M"),
    D("博士", "D"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    EducationEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static EducationEnum getEducationEnum(String index) {
        for (EducationEnum educationEnum : EducationEnum.values()) {
            if (educationEnum.getIndex().equalsIgnoreCase(index)) {
                return educationEnum;
            }
        }
        return EducationEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (EducationEnum educationEnum : EducationEnum.values()) {
            if (educationEnum.getIndex().equalsIgnoreCase(index)) {
                return educationEnum.describe;
            }
        }
        return EducationEnum.unknown.describe;
    }

    // 普通方法
    public static String getIndex(String describe) {
        for (EducationEnum educationEnum : EducationEnum.values()) {
            if (educationEnum.getDescribe().equalsIgnoreCase(describe)) {
                return educationEnum.index;
            }
        }
        return EducationEnum.unknown.index;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
