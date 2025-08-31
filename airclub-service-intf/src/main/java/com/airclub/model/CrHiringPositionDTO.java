package com.airclub.model;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;
public class CrHiringPositionDTO {
    /**
     * 职位ID
     */
    @Id
    private Long positionId;
    /***
     * 岗位在Excel中的位置
     */
    private String excelRowIndex;
    /**
     * 职位名称
     */
    private String positionName;
    /**
     * 岗位类型
     * F：全职
     * P：兼职
     * I：实习
     */
    private String positionType;
    /**
     * 职位待遇
     */
    private String positionTreatment;
    /**
     * 工地地点
     */
    private String workingPlace;
    /**
     * 招聘岗位要求
     */
    private String positionRequirements;
    /**
     * 职位描述
     */
    private String positionDescribe;
    /**
     * 租户下的企业标识
     */
    private Long enterpriseId;
    /**
     * 职位状态
     */
    private String positionState;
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

    @Transient
    private String enterpriseName;

    @Transient
    private String applyState;

    @Transient
    private String positionTypeName;

    private Long positionSalaryFrom;

    private Long positionSalaryTo;

    private Long hiringNumber;

    private String enterpriseLogo;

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

    public String getExcelRowIndex() {
        return excelRowIndex;
    }

    public void setExcelRowIndex(String excelRowIndex) {
        this.excelRowIndex = excelRowIndex;
    }

    public String getPositionTypeName() {
        return positionTypeName;
    }

    public void setPositionTypeName(String positionTypeName) {
        this.positionTypeName = positionTypeName;
    }

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }

    public String getApplyState() {
        return applyState;
    }

    public void setApplyState(String applyState) {
        this.applyState = applyState;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Long getPositionId() {
        return positionId;
    }

    public void setPositionId(Long positionId) {
        this.positionId = positionId;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public String getPositionTreatment() {
        return positionTreatment;
    }

    public void setPositionTreatment(String positionTreatment) {
        this.positionTreatment = positionTreatment;
    }

    public String getPositionDescribe() {
        return positionDescribe;
    }

    public void setPositionDescribe(String positionDescribe) {
        this.positionDescribe = positionDescribe;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getWorkingPlace() {
        return workingPlace;
    }

    public void setWorkingPlace(String workingPlace) {
        this.workingPlace = workingPlace;
    }

    public String getPositionRequirements() {
        return positionRequirements;
    }

    public void setPositionRequirements(String positionRequirements) {
        this.positionRequirements = positionRequirements;
    }


    public String getPositionState() {
        return positionState;
    }

    public void setPositionState(String positionState) {
        this.positionState = positionState;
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
}
