package com.airclub.model;

public enum EquipmentStateEnum {

    normal("正常", "0AA"),
    repair("维修", "0AB"),
    maintain("保养", "0AC"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    EquipmentStateEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static EquipmentStateEnum getEquipmentStateEnum(String index) {
        for (EquipmentStateEnum equipmentStateEnum : EquipmentStateEnum.values()) {
            if (equipmentStateEnum.getIndex().equalsIgnoreCase(index)) {
                return equipmentStateEnum;
            }
        }
        return EquipmentStateEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (EquipmentStateEnum equipmentStateEnum : EquipmentStateEnum.values()) {
            if (equipmentStateEnum.getIndex().equalsIgnoreCase(index)) {
                return equipmentStateEnum.describe;
            }
        }
        return EquipmentStateEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
