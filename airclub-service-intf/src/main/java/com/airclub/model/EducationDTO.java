package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 13:41
 */
public class EducationDTO {
    private Long educationId;

    private String education;

    private String educationName;

    public Long getEducationId() {
        return educationId;
    }

    public void setEducationId(Long educationId) {
        this.educationId = educationId;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getEducationName() {
        return educationName;
    }

    public void setEducationName(String educationName) {
        this.educationName = educationName;
    }
}
