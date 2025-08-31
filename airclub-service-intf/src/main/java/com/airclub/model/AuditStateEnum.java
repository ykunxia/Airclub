package com.airclub.model;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/4 20:45
 * @Description
 */

public enum AuditStateEnum {
    one("发起审核", "1"),
    two("审核中", "2"),
    three("审核通过", "3"),
    four("审核不通过", "4"),

    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    AuditStateEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static AuditStateEnum getAuditStateEnum(String index) {
        for (AuditStateEnum auditStateEnum : AuditStateEnum.values()) {
            if (auditStateEnum.getIndex().equalsIgnoreCase(index)) {
                return auditStateEnum;
            }
        }
        return AuditStateEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (AuditStateEnum auditStateEnum : AuditStateEnum.values()) {
            if (auditStateEnum.getIndex().equalsIgnoreCase(index)) {
                return auditStateEnum.describe;
            }
        }
        return AuditStateEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }


    public String getIndex() {
        return index;
    }

}
