package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "sy_point_reward")
public class SyPointRewardDO {
    /**
     * 奖励标识
     */
    @Id
    private Long rewardId;
    /**
     * 员工标识
     */
    private Long staffId;
    /**
     * 奖励积分数值
     */
    private Long rewardPointValue;
    /**
     * 奖励积分描述
     */
    private String rwardPointDesc;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String rewardState;
    /**
     * 租户标识
     */
    private Long tenantId;
    /**
     * 奖励时间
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
     * 员工姓名
     */
    @Transient
    private String staffName;
    /**
     * 积分总数
     */
    @Transient
    private String pointTotalValue;

    @Transient
    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRewardId() {
        return rewardId;
    }

    public void setRewardId(Long rewardId) {
        this.rewardId = rewardId;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public Long getRewardPointValue() {
        return rewardPointValue;
    }

    public void setRewardPointValue(Long rewardPointValue) {
        this.rewardPointValue = rewardPointValue;
    }

    public String getRwardPointDesc() {
        return rwardPointDesc;
    }

    public void setRwardPointDesc(String rwardPointDesc) {
        this.rwardPointDesc = rwardPointDesc;
    }

    public String getRewardState() {
        return rewardState;
    }

    public void setRewardState(String rewardState) {
        this.rewardState = rewardState;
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

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getPointTotalValue() {
        return pointTotalValue;
    }

    public void setPointTotalValue(String pointTotalValue) {
        this.pointTotalValue = pointTotalValue;
    }
}
