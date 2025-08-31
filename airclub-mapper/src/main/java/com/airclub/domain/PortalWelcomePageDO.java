package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/3 22:08
 * @Description
 */

@Entity
@Table(name = "portal_welcome_page")
public class PortalWelcomePageDO {

    /**
     * 欢迎页面标识
     */
    @Id
    private Long pageId;

    /***
     * 名称
     */
    private String pageName;

    /***
     * 欢迎页面的组件名称
     */
    private String pageComponentName;

    /***
     * 页面类型
     * APP：手机端
     * PC：电脑端
     */
    private String pageType;

    /***
     * 排序
     */
    private Float pageSort;

    public Long getPageId() {
        return pageId;
    }

    public void setPageId(Long pageId) {
        this.pageId = pageId;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public String getPageComponentName() {
        return pageComponentName;
    }

    public void setPageComponentName(String pageComponentName) {
        this.pageComponentName = pageComponentName;
    }

    public String getPageType() {
        return pageType;
    }

    public void setPageType(String pageType) {
        this.pageType = pageType;
    }

    public Float getPageSort() {
        return pageSort;
    }

    public void setPageSort(Float pageSort) {
        this.pageSort = pageSort;
    }
}
