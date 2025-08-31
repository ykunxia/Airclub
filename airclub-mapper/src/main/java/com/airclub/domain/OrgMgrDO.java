package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


@Entity
@Table(name = "portal_organization")

public class OrgMgrDO {
    /**
     * 组织标识
     */
    @Id
    private Long orgId;
    /**
     * 组织名称
     */
    private String orgName;
    /**
     * 组织简称
     */
    private String orgAbbreviation;
    /**
     * 组织排序
     */
    private Float orgSort;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String orgState;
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


    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgAbbreviation() {
        return orgAbbreviation;
    }

    public void setOrgAbbreviation(String orgAbbreviation) {
        this.orgAbbreviation = orgAbbreviation;
    }

    public Float getOrgSort() {
        return orgSort;
    }

    public void setOrgSort(Float orgSort) {
        this.orgSort = orgSort;
    }

    public String getOrgState() {
        return orgState;
    }

    public void setOrgState(String orgState) {
        this.orgState = orgState;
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
