package com.airclub.domain;

import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

/**
 * @author dingxu
 * @description
 * @date 2022/1/20 17:01
 */
@Table(name = "portal_thumb_up_record")
public class PortalThumbUpRecordDO {
    /**
     * 点赞记录标识
     */
    @Id
    private Long recordId;
    /**
     * 被点赞的标识
     */
    private Long fkContentId;
    /**
     * 内容类型
     * D-日报
     */
    private String contentType;
    /**
     * 用户标识
     */
    private Long userId;
    /**
     * 游客标识
     */
    private String visitorsId;
    /**
     * 所属租户
     */
    private Long tenantId;
    /**
     * 状态
     */
    private String recordState;
    /**
     * 点赞时间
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

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getFkContentId() {
        return fkContentId;
    }

    public void setFkContentId(Long fkContentId) {
        this.fkContentId = fkContentId;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getVisitorsId() {
        return visitorsId;
    }

    public void setVisitorsId(String visitorsId) {
        this.visitorsId = visitorsId;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public String getRecordState() {
        return recordState;
    }

    public void setRecordState(String recordState) {
        this.recordState = recordState;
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
