package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/25 15:31
 * @Description
 */

@Entity
@Table(name = "portal_staff_ext")
public class CrStaffExtDO {

    /**
     * 扩展标识
     */
    @Id
    private Long extId;
    /**
     * 标题
     */
    private String extTitle;
    /**
     * 扩展内容
     */
    private String extContent;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String extState;
    /**
     * 员工（求职者）标识
     */
    private Long staffId;
    /**
     * 类型
     * P：专业特长 Professional competence
     * W：工作经历 Work experience
     * E：教育背景 Education background
     * S：自我评价 Self assessment
     */
    private String extType;
    /**
     * 入职时间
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

    public Long getExtId() {
        return extId;
    }

    public void setExtId(Long extId) {
        this.extId = extId;
    }

    public String getExtTitle() {
        return extTitle;
    }

    public void setExtTitle(String extTitle) {
        this.extTitle = extTitle;
    }

    public String getExtContent() {
        return extContent;
    }

    public void setExtContent(String extContent) {
        this.extContent = extContent;
    }

    public String getExtState() {
        return extState;
    }

    public void setExtState(String extState) {
        this.extState = extState;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getExtType() {
        return extType;
    }

    public void setExtType(String extType) {
        this.extType = extType;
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
