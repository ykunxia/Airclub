package com.airclub.model;

import javax.persistence.Transient;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class PortalEnterpriseDTO implements Serializable {
    /**
     * 主键
     */
    private Long enterpriseId;
    /***
     * 企业在Excel中的位置
     */
    private String excelRowIndex;
    /**
     *企业名称
     */
    private String enterpriseName;
    /**
     *企业简称
     */
    private String enterpriseAbbreviation;
    /**
     *企业简介
     */
    private String enterpriseIntroduction;
    /**
     *状态
     */
    private String enterpriseState;
    /**
     *排序
     */
    private Float enterpriseSort;
    /**
     *租户标识
     */
    private Long tenantId;
    /**
     *企业角色
     */
    private Long roleId;
    /**
     *
     */
    private Date gmtCreated;
    /**
     * 修改时间
     */
    private Date gmtModified;
    /**
     * 修改次数
     */
    private Long version;

    private String enterpriseLogo;

    private String enterpriseArea;

    @Transient
    private String roleName;

    @Transient
    private Long operateTenantId;

    private List<CrHiringPositionDTO> crHiringPositionDTOList;

    private Integer positionNumber;

    public Integer getPositionNumber() {
        return positionNumber;
    }

    public void setPositionNumber(Integer positionNumber) {
        this.positionNumber = positionNumber;
    }

    public List<CrHiringPositionDTO> getCrHiringPositionDTOList() {
        return crHiringPositionDTOList;
    }

    public void setCrHiringPositionDTOList(List<CrHiringPositionDTO> crHiringPositionDTOList) {
        this.crHiringPositionDTOList = crHiringPositionDTOList;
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

    public Long getOperateTenantId() {
        return operateTenantId;
    }

    public void setOperateTenantId(Long operateTenantId) {
        this.operateTenantId = operateTenantId;
    }

    public String getExcelRowIndex() {
        return excelRowIndex;
    }

    public void setExcelRowIndex(String excelRowIndex) {
        this.excelRowIndex = excelRowIndex;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getEnterpriseAbbreviation() {
        return enterpriseAbbreviation;
    }

    public void setEnterpriseAbbreviation(String enterpriseAbbreviation) {
        this.enterpriseAbbreviation = enterpriseAbbreviation;
    }

    public String getEnterpriseIntroduction() {
        return enterpriseIntroduction;
    }

    public void setEnterpriseIntroduction(String enterpriseIntroduction) {
        this.enterpriseIntroduction = enterpriseIntroduction;
    }

    public String getEnterpriseState() {
        return enterpriseState;
    }

    public void setEnterpriseState(String enterpriseState) {
        this.enterpriseState = enterpriseState;
    }

    public Float getEnterpriseSort() {
        return enterpriseSort;
    }

    public void setEnterpriseSort(Float enterpriseSort) {
        this.enterpriseSort = enterpriseSort;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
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

