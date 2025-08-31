package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 13:31
 */
public enum AuditTypeEnum {
    MATERIAL_INVENTORY_I("原料入库", "MATERIAL_INVENTORY_I"),
    MATERIAL_INVENTORY_O("原料出库", "MATERIAL_INVENTORY_O"),
    MATERIAL_PURCHASE("原料采购", "MATERIAL_PURCHASE"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    AuditTypeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static AuditTypeEnum getAuditTypeEnum(String index) {
        for (AuditTypeEnum auditTypeEnum : AuditTypeEnum.values()) {
            if (auditTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return auditTypeEnum;
            }
        }
        return AuditTypeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (AuditTypeEnum auditTypeEnum : AuditTypeEnum.values()) {
            if (auditTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return auditTypeEnum.describe;
            }
        }
        return AuditTypeEnum.unknown.describe;
    }

    // 普通方法
    public static String getIndex(String describe) {
        for (AuditTypeEnum auditTypeEnum : AuditTypeEnum.values()) {
            if (auditTypeEnum.getDescribe().equalsIgnoreCase(describe)) {
                return auditTypeEnum.index;
            }
        }
        return AuditTypeEnum.unknown.index;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
