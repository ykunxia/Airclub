package com.airclub.model;

import java.util.Date;

public class PortalStaffDTO {
    /**
     * 员工标识
     */
    private Long staffId;
    /**
     * 员工姓名
     */
    private String staffName;
    /**
     * 性别
     */
    private String staffSex;
    /**
     * 电话
     */
    private String staffTel;
    /**
     * 状态0AA有效 0XX无效
     */
    private String staffState;
    /**
     * 所属租户
     */
    private Long tenantId;
    /**
     * 入职时间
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

    /***
     * 是否勾选
     */
    private String selected;

    /**
     * 总积分
     */
    private Long pointTotalValue;

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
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

    public String getStaffState() {
        return staffState;
    }

    public void setStaffState(String staffState) {
        this.staffState = staffState;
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

    public Long getPointTotalValue() {
        return pointTotalValue;
    }

    public void setPointTotalValue(Long pointTotalValue) {
        this.pointTotalValue = pointTotalValue;
    }
}
