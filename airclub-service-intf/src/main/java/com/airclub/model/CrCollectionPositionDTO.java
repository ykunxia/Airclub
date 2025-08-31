package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;

public class CrCollectionPositionDTO {
    /**
     * 收藏标识
     */
    private Long collectionId;
    /**
     * 申请人标识
     */
    private Long staffId;
    /**
     * 申请人的职位标识
     */
    private Long positionId;
    /**
     * 岗位类型
     * F：全职
     * P：兼职
     * I：实习
     */
    private String positionType;
    /**
     * 是否收藏该职位
     * Y:收藏
     * N:不收藏
     */
    private String collectionPosition;
    /**
     * 是否申请
     * I:未表态
     * Y:申请
     * N:未申请
     */
    private String applyPosition;
    /**
     * 职位[学院]态度（是否接受申请）
     * I:未表态
     * Y:接受申请
     * N:拒绝申请
     */
    private String positionAttitude;
    /**
     * 状态
     * OAA--有效
     * OAB--已面试
     * OXX--删除
     */
    private String collectionState;
    /**
     * 收藏的时间
     */
    private Date gmtCreated;
    /**
     * 更新时间
     */
    private Date gmtModified;
    /**
     * 更新次数
     */
    private Long version;
    /**
     * 学生名称
     */
    private String staffName;
    /**
     * 职位名称
     */
    private String positionName;
    /**
     * 企业名称
     */
    private String enterpriseName;

    /**
     * 性别
     */
    @Transient
    private String staffSex;
    /**
     * 电话
     */
    @Transient
    private String staffTel;

    /**
     * 电子照片
     */
    @Transient
    private String electronicPhotos;
    /**
     * 绩点
     */
    @Transient
    private Long gradePoint;
    /**
     * 专业
     */
    @Transient
    private String professionalName;
    /**
     * 个人荣誉
     */
    @Transient
    private String personalHonor;
    /**
     * 学院评价
     */
    @Transient
    private String collegeEvaluation;

    @Transient
    private String className;

    @Transient
    private Long comprehensivePoint;

    @Transient
    private String positionTypeName;

    @Transient
    private Long positionSalaryFrom;

    @Transient
    private Long positionSalaryTo;

    @Transient
    private Long hiringNumber;

    @Transient
    private String enterpriseLogo;

    @Transient
    private String enterpriseArea;

    public Long getPositionSalaryFrom() {
        return positionSalaryFrom;
    }

    public void setPositionSalaryFrom(Long positionSalaryFrom) {
        this.positionSalaryFrom = positionSalaryFrom;
    }

    public Long getPositionSalaryTo() {
        return positionSalaryTo;
    }

    public void setPositionSalaryTo(Long positionSalaryTo) {
        this.positionSalaryTo = positionSalaryTo;
    }

    public Long getHiringNumber() {
        return hiringNumber;
    }

    public void setHiringNumber(Long hiringNumber) {
        this.hiringNumber = hiringNumber;
    }

    public String getEnterpriseLogo() {
        return enterpriseLogo;
    }

    public void setEnterpriseLogo(String enterpriseLogo) {
        this.enterpriseLogo = enterpriseLogo;
    }

    public String getEnterpriseArea() {
        return enterpriseArea;
    }

    public void setEnterpriseArea(String enterpriseArea) {
        this.enterpriseArea = enterpriseArea;
    }

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }

    public String getPositionTypeName() {
        return positionTypeName;
    }

    public void setPositionTypeName(String positionTypeName) {
        this.positionTypeName = positionTypeName;
    }

    public Long getComprehensivePoint() {
        return comprehensivePoint;
    }

    public void setComprehensivePoint(Long comprehensivePoint) {
        this.comprehensivePoint = comprehensivePoint;
    }

    public String getCollegeEvaluation() {
        return collegeEvaluation;
    }

    public void setCollegeEvaluation(String collegeEvaluation) {
        this.collegeEvaluation = collegeEvaluation;
    }

    public String getStaffSex() {
        return staffSex;
    }

    public void setStaffSex(String staffSex) {
        this.staffSex = staffSex;
    }

    public String getStaffTel() {
        return staffTel;
    }

    public void setStaffTel(String staffTel) {
        this.staffTel = staffTel;
    }

    public String getElectronicPhotos() {
        return electronicPhotos;
    }

    public void setElectronicPhotos(String electronicPhotos) {
        this.electronicPhotos = electronicPhotos;
    }

    public Long getGradePoint() {
        return gradePoint;
    }

    public void setGradePoint(Long gradePoint) {
        this.gradePoint = gradePoint;
    }

    public String getProfessionalName() {
        return professionalName;
    }

    public void setProfessionalName(String professionalName) {
        this.professionalName = professionalName;
    }

    public String getPersonalHonor() {
        return personalHonor;
    }

    public void setPersonalHonor(String personalHonor) {
        this.personalHonor = personalHonor;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Long getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(Long collectionId) {
        this.collectionId = collectionId;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public Long getPositionId() {
        return positionId;
    }

    public void setPositionId(Long positionId) {
        this.positionId = positionId;
    }

    public String getCollectionPosition() {
        return collectionPosition;
    }

    public void setCollectionPosition(String collectionPosition) {
        this.collectionPosition = collectionPosition;
    }

    public String getApplyPosition() {
        return applyPosition;
    }

    public void setApplyPosition(String applyPosition) {
        this.applyPosition = applyPosition;
    }

    public String getPositionAttitude() {
        return positionAttitude;
    }

    public void setPositionAttitude(String positionAttitude) {
        this.positionAttitude = positionAttitude;
    }

    public String getCollectionState() {
        return collectionState;
    }

    public void setCollectionState(String collectionState) {
        this.collectionState = collectionState;
    }

    public Date getGmtCreated() {
        return gmtCreated;
    }

    public void setGmtCreated(Date gmtCreated) {
        this.gmtCreated = gmtCreated;
    }

    public Date getGmtModified() {
        return gmtModified;
    }

    public void setGmtModified(Date gmtModified) {
        this.gmtModified = gmtModified;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }
}
