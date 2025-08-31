package com.airclub.constant;

/***
 * 打包方式
 * 托盘(默认)：T[Tray]
 * 吨包：D[DCS-T]
 * 无：N[NULL]
 */
public enum PackageStyleEnum {
    TRAY("托盘", "T"),
    DCS_T("吨包", "D"),
    DCS_N("无", "N"),
    UNKNOWN("丢失", "U");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    PackageStyleEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static PackageStyleEnum getPackageStyleEnum(String index) {
        for (PackageStyleEnum packageStyleEnum : PackageStyleEnum.values()) {
            if (packageStyleEnum.getIndex().equalsIgnoreCase(index)) {
                return packageStyleEnum;
            }
        }
        return PackageStyleEnum.UNKNOWN;
    }

    // 普通方法
    public static String getName(String index) {
        for (PackageStyleEnum packageStyleEnum : PackageStyleEnum.values()) {
            if (packageStyleEnum.getIndex().equalsIgnoreCase(index)) {
                return packageStyleEnum.describe;
            }
        }
        return PackageStyleEnum.UNKNOWN.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
