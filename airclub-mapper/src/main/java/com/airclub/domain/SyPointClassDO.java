package com.airclub.domain;

import javax.persistence.Id;
import java.util.Date;

public class SyPointClassDO {
    /**
     * 积分类别标识
     */
    @Id
    private String pointClassId;
    /**
     * 积分类别名称
     */
    private String pointClassName;
    /**
     * 积分类别排序
     */
    private Float pointClassSort;
    /**
     * 积分类别状态
     */
    private String pointClassState;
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

    public String getPointClassId() {
        return pointClassId;
    }

    public void setPointClassId(String pointClassId) {
        this.pointClassId = pointClassId;
    }

    public String getPointClassName() {
        return pointClassName;
    }

    public void setPointClassName(String pointClassName) {
        this.pointClassName = pointClassName;
    }

    public Float getPointClassSort() {
        return pointClassSort;
    }

    public void setPointClassSort(Float pointClassSort) {
        this.pointClassSort = pointClassSort;
    }

    public String getPointClassState() {
        return pointClassState;
    }

    public void setPointClassState(String pointClassState) {
        this.pointClassState = pointClassState;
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
