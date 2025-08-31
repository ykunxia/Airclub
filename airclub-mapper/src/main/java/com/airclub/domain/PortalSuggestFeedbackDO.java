package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "portal_suggest_feedback")
public class PortalSuggestFeedbackDO {
	/**
	* 
	*/
	@Id
	private Long feedbackId;
	/**
	* 意见反馈内容
	*/
	private String feedbackContent;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String feedbackState;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 提交人标识
	*/
	private Long userId;
	/**
	* 回复
	*/
	private String reply;
	/**
	* 处理人标识
	*/
	private Long replyUserId;
	/**
	* 提交时间
	*/
	private Date gmtCreated;
	/**
	* 最新更新时间
	*/
	private Date gmtModified;
	/**
	* 更新次数
	*/
	private Integer version;

	public Long getFeedbackId() {
		return feedbackId;
	}

	public void setFeedbackId(Long feedbackId) {
		this.feedbackId = feedbackId;
	}

	public String getFeedbackContent() {
		return feedbackContent;
	}

	public void setFeedbackContent(String feedbackContent) {
		this.feedbackContent = feedbackContent;
	}

	public String getFeedbackState() {
		return feedbackState;
	}

	public void setFeedbackState(String feedbackState) {
		this.feedbackState = feedbackState;
	}

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getReply() {
		return reply;
	}

	public void setReply(String reply) {
		this.reply = reply;
	}

	public Long getReplyUserId() {
		return replyUserId;
	}

	public void setReplyUserId(Long replyUserId) {
		this.replyUserId = replyUserId;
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

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

}