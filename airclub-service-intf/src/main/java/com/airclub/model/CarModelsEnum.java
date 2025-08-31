package com.airclub.model;


/**
 * @author dingxu
 * @description
 * @date 2021/10/20 9:47
 */
public enum CarModelsEnum {
    A("13米半挂", "A"),
    B("4.2米", "B"),
    UNKNOWN("无", "U");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    CarModelsEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static CarModelsEnum getCarModelsEnum(String index) {
        for (CarModelsEnum carModelsEnum : CarModelsEnum.values()) {
            if (carModelsEnum.getIndex().equalsIgnoreCase(index)) {
                return carModelsEnum;
            }
        }
        return CarModelsEnum.UNKNOWN;
    }

    // 普通方法
    public static String getName(String index) {
        for (CarModelsEnum carModelsEnum : CarModelsEnum.values()) {
            if (carModelsEnum.getIndex().equalsIgnoreCase(index)) {
                return carModelsEnum.describe;
            }
        }
        return CarModelsEnum.UNKNOWN.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
