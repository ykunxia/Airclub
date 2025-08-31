package com.airclub.domain;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

/***
 * 菜单表
 */
@Table(name = "portal_menu")
public class PortalMenuDO {

    @Id
    private Long menuId;

    private String menuName;

    private String menuCode;

    private String menuType;

    private String menuUrl;

    private String menuIcon;

    /**
     * 高光状态菜单图标
     */
    private String menuLightedIcon;

    private Float menuSort;

    private String menuState;

    /***
     * 菜单分类
     * C：C端
     * B：B端
     */
    private String menuClass;

    /***
     * 是否显示
     * Y-显示
     * N-不显示
     */
    private String menuDisplay;

    private Long menuParentId;

    private Date gmtCreated;

    private Date gmtModified;

    private Long version;

    @Transient
    private Float parentMenuSort;

    public String getMenuClass() {
        return menuClass;
    }

    public void setMenuClass(String menuClass) {
        this.menuClass = menuClass;
    }

    public String getMenuDisplay() {
        return menuDisplay;
    }

    public void setMenuDisplay(String menuDisplay) {
        this.menuDisplay = menuDisplay;
    }

    public String getMenuType() {
        return menuType;
    }

    public void setMenuType(String menuType) {
        this.menuType = menuType;
    }

    public Float getParentMenuSort() {
        return parentMenuSort;
    }

    public void setParentMenuSort(Float parentMenuSort) {
        this.parentMenuSort = parentMenuSort;
    }

    public String getMenuState() {
        return menuState;
    }

    public void setMenuState(String menuState) {
        this.menuState = menuState;
    }

    public String getMenuLightedIcon() {
        return menuLightedIcon;
    }

    public void setMenuLightedIcon(String menuLightedIcon) {
        this.menuLightedIcon = menuLightedIcon;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuCode() {
        return menuCode;
    }

    public void setMenuCode(String menuCode) {
        this.menuCode = menuCode;
    }

    public String getMenuUrl() {
        return menuUrl;
    }

    public void setMenuUrl(String menuUrl) {
        this.menuUrl = menuUrl;
    }

    public String getMenuIcon() {
        return menuIcon;
    }

    public void setMenuIcon(String menuIcon) {
        this.menuIcon = menuIcon;
    }

    public Float getMenuSort() {
        return menuSort;
    }

    public void setMenuSort(Float menuSort) {
        this.menuSort = menuSort;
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
}
