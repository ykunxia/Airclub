package com.airclub.model;

import javax.persistence.Id;
import javax.persistence.Transient;
import java.util.Date;

/**
 * @Author LiuXinrong
 * @Date 2022/3/20 16:08
 * @Version 1.0
 */
public class PortalMessageBoardDTO {
    /**
     * 留言标识
     */
    private Long messageId;
    /**
     * 留言内容
     */
    private String messageContent;
    /**
     * 外键类型
     */
    private String messageFkType;
    /**
     * 外键标识
     */
    private Long messageFkId;
    /**
     * 父级留言标识
     */
    private Long parentMessageId;

    /**
     * 提交人标识
     */
    private Long userId;
    /**
     * 状态
     */
    private String messageState;
    /**
     * 所属租户
     */
    private Long tenantId;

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
    @Transient
    private String operatorName;
    /**
     * 留言数量
     */
    private Long messageNum;


    public Long getMessageNum() {
        return messageNum;
    }

    public void setMessageNum(Long messageNum) {
        this.messageNum = messageNum;
    }

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }

    public String getMessageFkType() {
        return messageFkType;
    }

    public void setMessageFkType(String messageFkType) {
        this.messageFkType = messageFkType;
    }

    public Long getMessageFkId() {
        return messageFkId;
    }

    public void setMessageFkId(Long messageFkId) {
        this.messageFkId = messageFkId;
    }

    public Long getParentMessageId() {
        return parentMessageId;
    }

    public void setParentMessageId(Long parentMessageId) {
        this.parentMessageId = parentMessageId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getMessageState() {
        return messageState;
    }

    public void setMessageState(String messageState) {
        this.messageState = messageState;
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

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }
}
