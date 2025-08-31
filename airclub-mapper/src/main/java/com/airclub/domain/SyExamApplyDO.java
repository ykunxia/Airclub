package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "sy_exam_apply")

public class SyExamApplyDO {
    /**
     * 主键
     */
    @Id
    private Long applyId;
    /**
     *考试配置标识
     */
    private Long examId;
    /**
     *考试科目
     */
    private String examCourse;

    /**
     *姓名
     */
    private String examPersonName;
    /**
     * 证件照
     */
    private String examPersonPhoto;
    /**
     * 联系方式
     */
    private String contactNbr;
    /**
     * 身份证号
     */
    private String identityCardNbr;
    /**
     * 出生日期
     */
    private Date birthAte;
    /**
     * 注册号
     */
    private String registrationNumber;
    /**
     * 报考人邮箱
     */
    private String examPersonEmail;
    /**
     *是否本院学生
     */
    private String internalFlag;

    /**
     * 状态
     */
    private String applyState;

    /**
     * 租户ID
     */
    private Long tenantId;
    /**
     * 审核状态
     */
    private String auditState;
    /**
     * 审核意见
     */
    private String auditExplain;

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
    @Transient
    private String examTime;

    @Transient
    private Date examDate;

    @Transient
    private String paramValue;

    @Transient
    private String examReamk;

    public String getExamReamk() {
        return examReamk;
    }

    public void setExamReamk(String examReamk) {
        this.examReamk = examReamk;
    }

    public String getExamTime() {
        return examTime;
    }

    public void setExamTime(String examTime) {
        this.examTime = examTime;
    }
    public String getParamValue() {
        return paramValue;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }


    public Date getExamDate() {
        return examDate;
    }

    public void setExamDate(Date examDate) {
        this.examDate = examDate;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public String getAuditExplain() {
        return auditExplain;
    }

    public void setAuditExplain(String auditExplain) {
        this.auditExplain = auditExplain;
    }

    public String getInternalFlag() {
        return internalFlag;
    }

    public void setInternalFlag(String internalFlag) {
        this.internalFlag = internalFlag;
    }

    public Long getApplyId() {
        return applyId;
    }

    public void setApplyId(Long applyId) {
        this.applyId = applyId;
    }

    public String getExamPersonName() {
        return examPersonName;
    }

    public void setExamPersonName(String examPersonName) {
        this.examPersonName = examPersonName;
    }

    public String getExamPersonPhoto() {
        return examPersonPhoto;
    }

    public void setExamPersonPhoto(String examPersonPhoto) {
        this.examPersonPhoto = examPersonPhoto;
    }

    public String getContactNbr() {
        return contactNbr;
    }

    public void setContactNbr(String contactNbr) {
        this.contactNbr = contactNbr;
    }

    public String getIdentityCardNbr() {
        return identityCardNbr;
    }

    public void setIdentityCardNbr(String identityCardNbr) {
        this.identityCardNbr = identityCardNbr;
    }

    public Date getBirthAte() {
        return birthAte;
    }

    public void setBirthAte(Date birthAte) {
        this.birthAte = birthAte;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getExamCourse() {
        return examCourse;
    }

    public void setExamCourse(String examCourse) {
        this.examCourse = examCourse;
    }

    public String getExamPersonEmail() {
        return examPersonEmail;
    }

    public void setExamPersonEmail(String examPersonEmail) {
        this.examPersonEmail = examPersonEmail;
    }

    public String getApplyState() {
        return applyState;
    }

    public void setApplyState(String applyState) {
        this.applyState = applyState;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public String getAuditState() {
        return auditState;
    }

    public void setAuditState(String auditState) {
        this.auditState = auditState;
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
