package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "portal_advertising")
public class PortalAdvertisingDO {
    /**
     * 广告标识
     */
    @Id
    private Long advertisingId;
    /**
     * 广告标题
     */
    private String advertisingTitle;
    /**
     * 广告图片
     */
    private String advertisingImage;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String advertisingState;
    /**
     * 广告内容
     */
    private String advertisingContent;
    /**
     * 广告的外部链接
     */
    private String advertisingLink;
    /**
     * 广告类型
     * S-轮播图
     * C-联系我们
     */
    private String advertisingType;
    /**
     * 所属租户标识
     */
    private Long tenantId;
    /**
     * 创建时间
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
     * 今日点击次数
     */
    private Long todayVisitTime;
    /**
     * 最近一次访问时间
     */
    private Date lastVisitTime;
    /**
     * 访问总次数
     */
    private Long totalVisitTime;

    public String getAdvertisingType() {
        return advertisingType;
    }

    public void setAdvertisingType(String advertisingType) {
        this.advertisingType = advertisingType;
    }

    public Long getAdvertisingId() {
        return advertisingId;
    }

    public void setAdvertisingId(Long advertisingId) {
        this.advertisingId = advertisingId;
    }

    public String getAdvertisingTitle() {
        return advertisingTitle;
    }

    public void setAdvertisingTitle(String advertisingTitle) {
        this.advertisingTitle = advertisingTitle;
    }

    public String getAdvertisingImage() {
        return advertisingImage;
    }

    public void setAdvertisingImage(String advertisingImage) {
        this.advertisingImage = advertisingImage;
    }

    public String getAdvertisingState() {
        return advertisingState;
    }

    public void setAdvertisingState(String advertisingState) {
        this.advertisingState = advertisingState;
    }

    public String getAdvertisingContent() {
        return advertisingContent;
    }

    public void setAdvertisingContent(String advertisingContent) {
        this.advertisingContent = advertisingContent;
    }

    public String getAdvertisingLink() {
        return advertisingLink;
    }

    public void setAdvertisingLink(String advertisingLink) {
        this.advertisingLink = advertisingLink;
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

    public Long getTodayVisitTime() {
        return todayVisitTime;
    }

    public void setTodayVisitTime(Long todayVisitTime) {
        this.todayVisitTime = todayVisitTime;
    }

    public Date getLastVisitTime() {
        return lastVisitTime;
    }

    public void setLastVisitTime(Date lastVisitTime) {
        this.lastVisitTime = lastVisitTime;
    }

    public Long getTotalVisitTime() {
        return totalVisitTime;
    }

    public void setTotalVisitTime(Long totalVisitTime) {
        this.totalVisitTime = totalVisitTime;
    }
}
