package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 12:29
 */
public enum EnglishLevelEnum {

    N("无", "N"),
    four("英语四级", "4"),
    five("专业四级", "5"),
    six("英语六级", "6"),
    nine("专业八级", "9");

    // 描述
    private String describe;

    private String index;

    EnglishLevelEnum(String describe, String index){
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static EnglishLevelEnum getEnglishLevelEnum(String index) {
        for (EnglishLevelEnum englishLevelEnum : EnglishLevelEnum.values()) {
            if (englishLevelEnum.getIndex().equalsIgnoreCase(index)) {
                return englishLevelEnum;
            }
        }
        return EnglishLevelEnum.N;
    }

    // 普通方法
    public static String getName(String index) {
        for (EnglishLevelEnum englishLevelEnum : EnglishLevelEnum.values()) {
            if (englishLevelEnum.getIndex().equalsIgnoreCase(index)) {
                return englishLevelEnum.describe;
            }
        }
        return EnglishLevelEnum.N.describe;
    }

    // 普通方法
    public static String getIndex(String describe) {
        for (EnglishLevelEnum englishLevelEnum : EnglishLevelEnum.values()) {
            if (englishLevelEnum.getDescribe().equalsIgnoreCase(describe)) {
                return englishLevelEnum.index;
            }
        }
        return EnglishLevelEnum.N.index;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }
}
