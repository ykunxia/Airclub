package com.airclub.model;

import javax.persistence.Id;
import javax.persistence.Transient;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class CrCollegeClassGradesDTO {
    /**
     * 班级ID
     */
    private Long classId;
    /**
     * 班级名称
     */
    private String className;
    /**
     * 角色ID
     */
    private Long roleId;
    /**
     * 班级缩写
     */
    private String classAbbreviation;
    /**
     * 专业ID
     */
    private Long professionalId;
    /**
     * 学历
     */
    private String education;
    /**
     * 排序
     */
    private Float classSort;
    /**
     * 班级状态
     */
    private String classState;
    /**
     * 租户标识
     */
    private Long tenantId;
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
     * 专业名称
     */
    @Transient
    private String professionalName;

    @Transient
    private String educationName;

    @Transient
    private String roleName;

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getProfessionalName() {
        return professionalName;
    }

    public void setProfessionalName(String professionalName) {
        this.professionalName = professionalName;
    }

    public String getEducationName() {
        return educationName;
    }

    public void setEducationName(String educationName) {
        this.educationName = educationName;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public String getClassAbbreviation() {
        return classAbbreviation;
    }

    public void setClassAbbreviation(String classAbbreviation) {
        this.classAbbreviation = classAbbreviation;
    }

    public Long getProfessionalId() {
        return professionalId;
    }

    public void setProfessionalId(Long professionalId) {
        this.professionalId = professionalId;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public Float getClassSort() {
        return classSort;
    }

    public void setClassSort(Float classSort) {
        this.classSort = classSort;
    }

    public String getClassState() {
        return classState;
    }

    public void setClassState(String classState) {
        this.classState = classState;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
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
