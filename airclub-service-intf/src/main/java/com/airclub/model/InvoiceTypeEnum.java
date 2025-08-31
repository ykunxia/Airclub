package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/10/19 11:39
 */
public enum InvoiceTypeEnum {
    P("普通发票", "P"),
    v("增值税专用发票", "V"),
    unknown("unknown", "unknown");

    // 描述
    private String describe;

    private String index;

    // 构造方法
    InvoiceTypeEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static InvoiceTypeEnum getInvoiceTypeEnum(String index) {
        for (InvoiceTypeEnum invoiceTypeEnum : InvoiceTypeEnum.values()) {
            if (invoiceTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return invoiceTypeEnum;
            }
        }
        return InvoiceTypeEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (InvoiceTypeEnum invoiceTypeEnum : InvoiceTypeEnum.values()) {
            if (invoiceTypeEnum.getIndex().equalsIgnoreCase(index)) {
                return invoiceTypeEnum.describe;
            }
        }
        return InvoiceTypeEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
