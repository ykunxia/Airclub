package com.airclub.model;

import javax.persistence.Id;
import javax.persistence.Transient;
import java.util.Date;

public class PortalInfoCollectionDTO {
    /**
     * 主键 信息标识
     */
    private Long infoId;

    /**
     *姓名
     */
    private String userName;
    /**
     * 电话
     */
    private String tel;
    /**
     * 留言内容
     */
    private String remark;

    /**
     * 状态
     */
    private String infoState;
    /**
     *类型
     */
    private String infoType;

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     *申请时间
     */
    private Date gmtCreated;
    /**
     *修改时间
     */
    private Date gmtModified;
    /**
     * 更新次数
     */
    private Long version;
    /**
     * 学号
     */
    private String studentNo;
    /**
     * 专业
     */
    private String professional;
    /**
     * 学院
     */
    private String college;
    /**
     * 大学
     */
    private String university;

    private Long operateTenantId;

    @Transient
    private Long userId;

    public Long getOperateTenantId() {
        return operateTenantId;
    }

    public void setOperateTenantId(Long operateTenantId) {
        this.operateTenantId = operateTenantId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getInfoId() {
        return infoId;
    }

    public void setInfoId(Long infoId) {
        this.infoId = infoId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getInfoState() {
        return infoState;
    }

    public void setInfoState(String infoState) {
        this.infoState = infoState;
    }

    public String getInfoType() {
        return infoType;
    }

    public void setInfoType(String infoType) {
        this.infoType = infoType;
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

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getProfessional() {
        return professional;
    }

    public void setProfessional(String professional) {
        this.professional = professional;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}
