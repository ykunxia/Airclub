package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 13:38
 */
public class EnglishLevelDTO {
    private Long levelId;

    private String englishLevel;

    private String englishLevelName;

    public Long getLevelId() {
        return levelId;
    }

    public void setLevelId(Long levelId) {
        this.levelId = levelId;
    }

    public String getEnglishLevel() {
        return englishLevel;
    }

    public void setEnglishLevel(String englishLevel) {
        this.englishLevel = englishLevel;
    }

    public String getEnglishLevelName() {
        return englishLevelName;
    }

    public void setEnglishLevelName(String englishLevelName) {
        this.englishLevelName = englishLevelName;
    }
}
