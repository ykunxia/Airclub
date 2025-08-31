package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "sy_point_config")

public class SyPointConfigDO {
    /**
     * 积分设置配置标识
     */
    @Id
    private Long pointConfigId;
    /**
     * 积分描述（别名）
     */
    private String pointConfigAlias;
    /**
     * 对应积分数值
     */
    private Long pointConfigValue;
    /**
     * 积分设置排序(升序)
     */
    private Float pointConfigSort;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String pointConfigState;
    /**
     * 积分类别
     */
    private Long pointClassId;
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

    @Transient
    private String pointClassName;

    public String getPointClassName() {
        return pointClassName;
    }

    public void setPointClassName(String pointClassName) {
        this.pointClassName = pointClassName;
    }

    public Long getPointConfigId() {
        return pointConfigId;
    }

    public void setPointConfigId(Long pointConfigId) {
        this.pointConfigId = pointConfigId;
    }

    public String getPointConfigAlias() {
        return pointConfigAlias;
    }

    public void setPointConfigAlias(String pointConfigAlias) {
        this.pointConfigAlias = pointConfigAlias;
    }

    public Long getPointConfigValue() {
        return pointConfigValue;
    }

    public void setPointConfigValue(Long pointConfigValue) {
        this.pointConfigValue = pointConfigValue;
    }

    public Float getPointConfigSort() {
        return pointConfigSort;
    }

    public void setPointConfigSort(Float pointConfigSort) {
        this.pointConfigSort = pointConfigSort;
    }

    public String getPointConfigState() {
        return pointConfigState;
    }

    public void setPointConfigState(String pointConfigState) {
        this.pointConfigState = pointConfigState;
    }

    public Long getPointClassId() {
        return pointClassId;
    }

    public void setPointClassId(Long pointClassId) {
        this.pointClassId = pointClassId;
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
