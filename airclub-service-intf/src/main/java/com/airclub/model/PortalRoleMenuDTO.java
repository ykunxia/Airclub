package com.airclub.model;

import java.io.Serializable;
import java.util.List;

public class PortalRoleMenuDTO implements Serializable {

    private static final long serialVersionUID = 7938031999731928832L;

    private Long roleId;

    private Long menuId;

    private List<Long> menuIdList;

    private List<Long> oldMenuIdList;

    public List<Long> getOldMenuIdList() {
        return oldMenuIdList;
    }

    public void setOldMenuIdList(List<Long> oldMenuIdList) {
        this.oldMenuIdList = oldMenuIdList;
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

    public List<Long> getMenuIdList() {
        return menuIdList;
    }

    public void setMenuIdList(List<Long> menuIdList) {
        this.menuIdList = menuIdList;
    }
}
