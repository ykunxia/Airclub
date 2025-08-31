package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/30 19:03
 * @Description
 */

@Entity
@Table(name = "portal_attach")
public class PortalAttachDO {

    /**
     * 附件标识
     */
    @Id
    private Long attachId;
    /**
     * 附件类型
     * C：合同
     */
    private String attachType;
    /**
     * 外键ID
     */
    private Long attachFkId;
    /**
     * 附件路径
     */
    private String attachPath;
    /**
     * 租户标识
     */
    private Long tenantId;
    /**
     * 创建时间
     */
    private Date gmtCreated;

    public Long getAttachId() {
        return attachId;
    }

    public void setAttachId(Long attachId) {
        this.attachId = attachId;
    }

    public String getAttachType() {
        return attachType;
    }

    public void setAttachType(String attachType) {
        this.attachType = attachType;
    }

    public Long getAttachFkId() {
        return attachFkId;
    }

    public void setAttachFkId(Long attachFkId) {
        this.attachFkId = attachFkId;
    }

    public String getAttachPath() {
        return attachPath;
    }

    public void setAttachPath(String attachPath) {
        this.attachPath = attachPath;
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
}
