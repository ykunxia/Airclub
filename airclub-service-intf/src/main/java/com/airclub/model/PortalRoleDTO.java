package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;
import java.util.List;

public class PortalRoleDTO {

    /***
     * 角色ID
     */
    private Long roleId;

    /***
     * 角色名称
     */
    private String roleName;

    /***
     * 角色编码
     */
    private String roleCode;

    /***
     * 排序正序
     */
    private Integer roleSort;

    /***
     * 等级
     */
    private Integer roleLevel;

    /***
     * 角色菜单
     */
    private List<PortalMenuDTO> menuDTOList;

    /***
     * 租户标识
     */
    private Long tenantId;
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
     * 查询该菜单下的子菜单
     */
    private Long menuParentId;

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

    public Long getMenuParentId() {
        return menuParentId;
    }

    public void setMenuParentId(Long menuParentId) {
        this.menuParentId = menuParentId;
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

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public List<PortalMenuDTO> getMenuDTOList() {
        return menuDTOList;
    }

    public void setMenuDTOList(List<PortalMenuDTO> menuDTOList) {
        this.menuDTOList = menuDTOList;
    }

    public Integer getRoleLevel() {
        return roleLevel;
    }

    public void setRoleLevel(Integer roleLevel) {
        this.roleLevel = roleLevel;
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

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public Integer getRoleSort() {
        return roleSort;
    }

    public void setRoleSort(Integer roleSort) {
        this.roleSort = roleSort;
    }
}
