package com.airclub.model;

import java.util.Date;

/**
 * @Author LiuXinrong
 * @Date 2022/3/19 16:50
 * @Version 1.0
 */
public class PortalMessageRemindDTO {
    /**
     * 消息提醒标识
     */
    private Long messageId;
    /**
     * 消息提醒类型
     */
    private String messageFkType;
    /**
     * 消息关联标识
     */
    private Long messageFkId;

    /**
     * 已读未读
     */
    private String messageFlag;
    /**
     * 消息接收人
     */
    private Long messageToUserId;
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

    /**
     * 待审核信息
     */
    private SyDailyAuditTaskDTO syDailyAuditTaskDTO;
    /**
     * 日报审核信息
     */
    private SyDailyDTO syDailyDTO;
    /**
     * 成果留言信息
     */
    private SyHarvestDiscussDTO syHarvestDiscussDTO;
    /**
     * 日报留言信息
     */
    private PortalMessageBoardDTO portalMessageBoardDTO;
    /**
     * 成果评优信息
     */
    private SyHarvestDTO syHarvestDTO;

    public PortalMessageBoardDTO getPortalMessageBoardDTO() {
        return portalMessageBoardDTO;
    }

    public void setPortalMessageBoardDTO(PortalMessageBoardDTO portalMessageBoardDTO) {
        this.portalMessageBoardDTO = portalMessageBoardDTO;
    }

    public SyDailyDTO getSyDailyDTO() {
        return syDailyDTO;
    }

    public void setSyDailyDTO(SyDailyDTO syDailyDTO) {
        this.syDailyDTO = syDailyDTO;
    }

    public SyHarvestDiscussDTO getSyHarvestDiscussDTO() {
        return syHarvestDiscussDTO;
    }

    public void setSyHarvestDiscussDTO(SyHarvestDiscussDTO syHarvestDiscussDTO) {
        this.syHarvestDiscussDTO = syHarvestDiscussDTO;
    }

    public SyHarvestDTO getSyHarvestDTO() {
        return syHarvestDTO;
    }

    public void setSyHarvestDTO(SyHarvestDTO syHarvestDTO) {
        this.syHarvestDTO = syHarvestDTO;
    }

    public SyDailyAuditTaskDTO getSyDailyAuditTaskDTO() {
        return syDailyAuditTaskDTO;
    }

    public void setSyDailyAuditTaskDTO(SyDailyAuditTaskDTO syDailyAuditTaskDTO) {
        this.syDailyAuditTaskDTO = syDailyAuditTaskDTO;
    }

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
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

    public String getMessageFlag() {
        return messageFlag;
    }

    public void setMessageFlag(String messageFlag) {
        this.messageFlag = messageFlag;
    }

    public Long getMessageToUserId() {
        return messageToUserId;
    }

    public void setMessageToUserId(Long messageToUserId) {
        this.messageToUserId = messageToUserId;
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
}
