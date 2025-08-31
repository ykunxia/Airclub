package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "sy_exam_config")
public class SyExamConfigDO {
    /**
     * 主键
     */
    @Id
    private Long examId;
    /**
     * 考试日期
     */
    private Date examDate;
    /**
     * 考试时间
     */
    private String examTime;
    /**
     * 考试人数限制
     */
    private Long examPeoplesLimit;
    /**
     * 考试注意事项
     */
    private String examRemark;
    /**
     *排序
     */
    private Float examSort;
    /**
     * 租户标识
     */
    private Long tenantId;
    /**
     * 0AA-有效
     0XX-失效
     */
    private String examState;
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

    public SyExamConfigDO() {
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Date getExamDate() {
        return examDate;
    }

    public void setExamDate(Date examDate) {
        this.examDate = examDate;
    }

    public String getExamTime() {
        return examTime;
    }

    public void setExamTime(String examTime) {
        this.examTime = examTime;
    }

    public Long getExamPeoplesLimit() {
        return examPeoplesLimit;
    }

    public void setExamPeoplesLimit(Long examPeoplesLimit) {
        this.examPeoplesLimit = examPeoplesLimit;
    }

    public String getExamRemark() {
        return examRemark;
    }

    public void setExamRemark(String examRemark) {
        this.examRemark = examRemark;
    }

    public Float getExamSort() {
        return examSort;
    }

    public void setExamSort(Float examSort) {
        this.examSort = examSort;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public String getExamState() {
        return examState;
    }

    public void setExamState(String examState) {
        this.examState = examState;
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
