package com.airclub.constant;

/***
 * 提升计划，所属类型
 ***/
public enum PromotionPlanBelongClassEnum {
    A("5W2H", "1"),
    B("工作闭环", "2"),
    C("工作计划", "3"),
    D("时间管理", "4"),
    E("情绪管理", "5"),
    F("个人软实力", "6"),
    K("专业技能", "8"),
    H("其它", "7"),
    UNKNOWN("丢失", "U");
    // 描述
    private String describe;

    private String index;

    // 构造方法
    PromotionPlanBelongClassEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static PromotionPlanBelongClassEnum getPromotionPlanBelongClassEnum(String index) {
        for (PromotionPlanBelongClassEnum promotionPlanBelongClassEnum : PromotionPlanBelongClassEnum.values()) {
            if (promotionPlanBelongClassEnum.getIndex().equalsIgnoreCase(index)) {
                return promotionPlanBelongClassEnum;
            }
        }
        return PromotionPlanBelongClassEnum.UNKNOWN;
    }

    // 普通方法
    public static String getName(String index) {
        for (PromotionPlanBelongClassEnum promotionPlanBelongClassEnum : PromotionPlanBelongClassEnum.values()) {
            if (promotionPlanBelongClassEnum.getIndex().equalsIgnoreCase(index)) {
                return promotionPlanBelongClassEnum.describe;
            }
        }
        return PromotionPlanBelongClassEnum.UNKNOWN.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
