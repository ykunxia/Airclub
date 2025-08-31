package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;
import java.util.List;

public class CrCollectionStaffDTO {
    /**
     * 收藏标识
     */
    private Long collectionId;
    /**
     * 企业标识
     */
    private Long enterpriseId;
    /**
     * 员工标识
     */
    private Long staffId;
    /**
     * 是否收藏
     */
    private String collectionStaff;
    /**
     * 是否邀请
     */
    private String inviteStaff;
    /**
     * 学生态度
     */
    private String staffAttitude;
    /**
     * 面试状态
     0AA-有效
     0XX-失效
     */
    private String collectionState;
    /**
     * 创建时间
     */
    private Date gmtCreated;
    /**
     * 修改时间
     */
    private Date gmtModified;
    /**
     * 更新次数
     */
    private Long version;
    /**
     * 具体职位发送的邀请
     */
    private Long positionId;
    /**
     * 企业下的所有职位
     */
    private List<CrHiringPositionDTO> positionDTOList;

    /**
     * 学生名称
     */
    @Transient
    private String staffName;
    /**
     * 企业名称
     */
    @Transient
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

    @Transient
    private String className;


    @Transient
    private String collegeEvaluation;

    @Transient
    private String enterpriseLogo;

    @Transient
    private Long comprehensivePoint;

    public String getEnterpriseLogo() {
        return enterpriseLogo;
    }

    public void setEnterpriseLogo(String enterpriseLogo) {
        this.enterpriseLogo = enterpriseLogo;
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

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getCollectionStaff() {
        return collectionStaff;
    }

    public void setCollectionStaff(String collectionStaff) {
        this.collectionStaff = collectionStaff;
    }

    public String getInviteStaff() {
        return inviteStaff;
    }

    public void setInviteStaff(String inviteStaff) {
        this.inviteStaff = inviteStaff;
    }

    public String getStaffAttitude() {
        return staffAttitude;
    }

    public void setStaffAttitude(String staffAttitude) {
        this.staffAttitude = staffAttitude;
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

    public Long getPositionId() {
        return positionId;
    }

    public void setPositionId(Long positionId) {
        this.positionId = positionId;
    }

    public List<CrHiringPositionDTO> getPositionDTOList() {
        return positionDTOList;
    }

    public void setPositionDTOList(List<CrHiringPositionDTO> positionDTOList) {
        this.positionDTOList = positionDTOList;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }
}
