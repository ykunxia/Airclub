package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;

public class SyPointRecordDTO {
    /**
     * 积分记录标识
     */
    private Long recordId;
    /**
     * 员工标识
     */
    private Long staffId;
    /**
     * 积分数值整数表示获得负数表示消耗
     */
    private Long pointValue;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String recordState;

    /**
     * 积分设置标识
     */
    private Long pointConfigId;
    /**
     * 外键标识（日报、成果、任务进展）
     */
    private Long recordFkId;
    /**
     * 积分奖励标识
     */
    private Long rewardId;
    /**
     * 租户标识
     */
    private Long tenantId;
    /**
     * 积分获得/消耗时间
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
     * 积分描述
     */
    private String pointConfigAlias;
    /**
     * 积分余额
     */
    private Long pointBalance;

    @Transient
    private String pointRewardAlias;

    public Long getRecordFkId() {
        return recordFkId;
    }

    public void setRecordFkId(Long recordFkId) {
        this.recordFkId = recordFkId;
    }

    public String getPointRewardAlias() {
        return pointRewardAlias;
    }

    public void setPointRewardAlias(String pointRewardAlias) {
        this.pointRewardAlias = pointRewardAlias;
    }

    public Long getRewardId() {
        return rewardId;
    }

    public void setRewardId(Long rewardId) {
        this.rewardId = rewardId;
    }

    public Long getPointBalance() {
        return pointBalance;
    }

    public void setPointBalance(Long pointBalance) {
        this.pointBalance = pointBalance;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public Long getPointValue() {
        return pointValue;
    }

    public void setPointValue(Long pointValue) {
        this.pointValue = pointValue;
    }

    public String getRecordState() {
        return recordState;
    }

    public void setRecordState(String recordState) {
        this.recordState = recordState;
    }

    public Long getPointConfigId() {
        return pointConfigId;
    }

    public void setPointConfigId(Long pointConfigId) {
        this.pointConfigId = pointConfigId;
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

    public String getPointConfigAlias() {
        return pointConfigAlias;
    }

    public void setPointConfigAlias(String pointConfigAlias) {
        this.pointConfigAlias = pointConfigAlias;
    }
}
