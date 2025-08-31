package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 12:29
 */
public enum ParamCodeEnum {

    PAY_QR_CODE("收款二维码", "PAY_QR_CODE"),
    ALI_PAY_QR_CODE("支付宝收款二维码", "ALI_PAY_QR_CODE"),
    WECHAT_PAY_QR_CODE("微信收款二维码", "WECHAT_PAY_QR_CODE"),
    ADMISSION_TICKET_NOTICE("准考证需知", "ADMISSION_TICKET_NOTICE"),
    CHARGE_DESCRIPTION("收费描述", "CHARGE_DESCRIPTION"),
    APPLY_CHARGE_PERSON_WECHAT_QR_CODE("报名负责人微信二维码", "APPLY_CHARGE_PERSON_WECHAT_QR_CODE"),
    CONTACT_WEB_URL("联系我们WEB访问网址", "CONTACT_WEB_URL");

    // 描述
    private String describe;

    private String index;

    ParamCodeEnum(String describe, String index){
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static ParamCodeEnum getParamCodeEnum(String index) {
        for (ParamCodeEnum paramCodeEnum : ParamCodeEnum.values()) {
            if (paramCodeEnum.getIndex().equalsIgnoreCase(index)) {
                return paramCodeEnum;
            }
        }
        return ParamCodeEnum.PAY_QR_CODE;
    }

    // 普通方法
    public static String getName(String index) {
        for (ParamCodeEnum paramCodeEnum : ParamCodeEnum.values()) {
            if (paramCodeEnum.getIndex().equalsIgnoreCase(index)) {
                return paramCodeEnum.describe;
            }
        }
        return ParamCodeEnum.PAY_QR_CODE.describe;
    }

    // 普通方法
    public static String getIndex(String describe) {
        for (ParamCodeEnum paramCodeEnum : ParamCodeEnum.values()) {
            if (paramCodeEnum.getDescribe().equalsIgnoreCase(describe)) {
                return paramCodeEnum.index;
            }
        }
        return ParamCodeEnum.PAY_QR_CODE.index;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
