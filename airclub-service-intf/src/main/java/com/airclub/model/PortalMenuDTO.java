package com.airclub.model;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class PortalMenuDTO implements Serializable {

    private static final long serialVersionUID = -2389428885787879344L;

    /***
     * 菜单标识
     */
    private Long menuId;

    /***
     * 菜单名称
     */
    private String menuName;

    /***
     * 菜单Code
     */
    private String menuCode;

    /***
     * 菜单类型
     */
    private String menuType;

    /***
     * 菜单URL
     */
    private String menuUrl;

    /***
     * 菜单图标
     */
    private String menuIcon;

    /**
     * 高光状态菜单图标
     */
    private String menuLightedIcon;

    /***
     * 菜单排序
     */
    private Float menuSort;

    /***
     * 菜单所在层级
     */
    private Integer menuGrade;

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

    /***
     * 父级菜单标识
     */
    private Long menuParentId;
    /***
     * 父级菜单排序
     */
    private Float parentMenuSort;

    /***
     * 菜单子菜单，有父级的菜单
     */
    private List<PortalMenuDTO> menuDTOList;

    /***
     * 是否勾选
     */
    private String selected;

    /***
     * 一级菜单的标识
     */
    private Long menuGrade1MenuId;

    /***
     * 二级菜单的标识
     */
    private Long menuGrade2MenuId;

    /***
     * 三级菜单的标识
     */
    private Long menuGrade3MenuId;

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

    public Long getMenuGrade1MenuId() {
        return menuGrade1MenuId;
    }

    public void setMenuGrade1MenuId(Long menuGrade1MenuId) {
        this.menuGrade1MenuId = menuGrade1MenuId;
    }

    public Long getMenuGrade2MenuId() {
        return menuGrade2MenuId;
    }

    public void setMenuGrade2MenuId(Long menuGrade2MenuId) {
        this.menuGrade2MenuId = menuGrade2MenuId;
    }

    public Long getMenuGrade3MenuId() {
        return menuGrade3MenuId;
    }

    public void setMenuGrade3MenuId(Long menuGrade3MenuId) {
        this.menuGrade3MenuId = menuGrade3MenuId;
    }

    public Integer getMenuGrade() {
        return menuGrade;
    }

    public void setMenuGrade(Integer menuGrade) {
        this.menuGrade = menuGrade;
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

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }

    public String getMenuLightedIcon() {
        return menuLightedIcon;
    }

    public void setMenuLightedIcon(String menuLightedIcon) {
        this.menuLightedIcon = menuLightedIcon;
    }

    public List<PortalMenuDTO> getMenuDTOList() {
        return menuDTOList;
    }

    public void setMenuDTOList(List<PortalMenuDTO> menuDTOList) {
        this.menuDTOList = menuDTOList;
    }

    public Float getMenuSort() {
        return menuSort;
    }

    public void setMenuSort(Float menuSort) {
        this.menuSort = menuSort;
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

    public Long getMenuParentId() {
        return menuParentId;
    }

    public void setMenuParentId(Long menuParentId) {
        this.menuParentId = menuParentId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PortalMenuDTO that = (PortalMenuDTO) o;
        return Objects.equals(menuId, that.menuId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(menuId);
    }
}
