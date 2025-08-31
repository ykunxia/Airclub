package com.airclub.domain;

import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

/***
 * 角色菜单关联表
 */
@Table(name = "portal_role_menu")
public class PortalRoleMenuDO {
    @Id
    private Long roleMenuId;
    private Long roleId;
    private Long menuId;
    private String state;
    private Integer sort;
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

    public Long getRoleMenuId() {
        return roleMenuId;
    }

    public void setRoleMenuId(Long roleMenuId) {
        this.roleMenuId = roleMenuId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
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
