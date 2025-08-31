package com.airclub.domain;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

/**
 * @author dingxu
 * @description
 * @date 2021/12/31 18:58
 */
@Table(name = "portal_share_record")
public class PortalShareRecordDO {
    /**
     * 分享记录标识
     */
    @Id
    private Long record;
    /**
     * 分享地址
     */
    private String shareAddr;
    /**
     * 分享人标识
     */
    private Long userId;
    /**
     * 状态
     */
    private String shareState;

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

    /**
     * 分享类型
     * 0-微信会话
     * 1-朋友圈
     */
    private String shareScen;

    @Transient
    private String userName;

    public String getShareScen() {
        return shareScen;
    }

    public void setShareScen(String shareScen) {
        this.shareScen = shareScen;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getRecord() {
        return record;
    }

    public void setRecord(Long record) {
        this.record = record;
    }

    public String getShareAddr() {
        return shareAddr;
    }

    public void setShareAddr(String shareAddr) {
        this.shareAddr = shareAddr;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getShareState() {
        return shareState;
    }

    public void setShareState(String shareState) {
        this.shareState = shareState;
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
