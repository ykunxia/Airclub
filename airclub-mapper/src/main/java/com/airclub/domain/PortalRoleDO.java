package com.airclub.domain;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

/***
 * 角色表
 */
@Table(name = "portal_role")
public class PortalRoleDO {
    /***
     * 角色ID
     */
    @Id
    private Long roleId;
    /***
     * 角色名称
     */
    private String roleName;
    /***
     * 角色Code
     */
    private String roleCode;
    /***
     * 排序正序
     */
    private Integer roleSort;
    /***
     * 状态
     */
    private String roleState;
    /***
     * 等级
     */
    @TableField(whereStrategy = FieldStrategy.NOT_NULL)
    private Integer roleLevel;
    /***
     * 是否是root
     */
    private String isRoot;
    /***
     * 添加时间
     */
    private Date gmtCreated;
    /***
     * 修改时间
     */
    private Date gmtModified;
    /***
     * 修改次数
     */
    private Long version;

    /***
     * 租户标识
     */
    private Long tenantId;
    /**
     * 欢迎页面
     */
    private String welcomePage;
    /**
     * 公司标识
     */
    private Long enterpriseId;
    /**
     * 公司名称
     */
    @Transient
    private String enterpriseName;
    /**
     * 公司简称
     */
    @Transient
    private String enterpriseAbbreviation;

    @Transient
    private String welcomePageName;

    public String getWelcomePageName() {
        return welcomePageName;
    }

    public void setWelcomePageName(String welcomePageName) {
        this.welcomePageName = welcomePageName;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getEnterpriseAbbreviation() {
        return enterpriseAbbreviation;
    }

    public void setEnterpriseAbbreviation(String enterpriseAbbreviation) {
        this.enterpriseAbbreviation = enterpriseAbbreviation;
    }

    public String getWelcomePage() {
        return welcomePage;
    }

    public void setWelcomePage(String welcomePage) {
        this.welcomePage = welcomePage;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public Integer getRoleSort() {
        return roleSort;
    }

    public void setRoleSort(Integer roleSort) {
        this.roleSort = roleSort;
    }

    public String getRoleState() {
        return roleState;
    }

    public void setRoleState(String roleState) {
        this.roleState = roleState;
    }

    public Integer getRoleLevel() {
        return roleLevel;
    }

    public void setRoleLevel(Integer roleLevel) {
        this.roleLevel = roleLevel;
    }

    public String getIsRoot() {
        return isRoot;
    }

    public void setIsRoot(String isRoot) {
        this.isRoot = isRoot;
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
