package com.airclub.model;

import java.util.Date;

public class PortalSmsRecordDTO {
	/**
	* 发送短信记录
	*/
	private Long recordId;
	/**
	* 手机号码
	*/
	private String accNbr;
	/**
	* 短信参数
	*/
	private String smsParam;
	/**
	* 业务模块
	R：注册（Register）
	*/
	private String moduleCode;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 发送时间
	*/
	private Date gmtCreated;
	/**
	* 过期时间
	*/
	private Date gmtExpDate;

	/****
	 * 有效时长，单位：秒
	 */
	private Long duration;

	/***
	 * 发送结果 0-成功 1-失败
	 */
	private String sendResult;

	public String getSendResult() {
		return sendResult;
	}

	public void setSendResult(String sendResult) {
		this.sendResult = sendResult;
	}

	public Long getDuration() {
		return duration;
	}

	public void setDuration(Long duration) {
		this.duration = duration;
	}

	public Long getRecordId() {
		return recordId;
	}

	public void setRecordId(Long recordId) {
		this.recordId = recordId;
	}

	public String getAccNbr() {
		return accNbr;
	}

	public void setAccNbr(String accNbr) {
		this.accNbr = accNbr;
	}

	public String getSmsParam() {
		return smsParam;
	}

	public void setSmsParam(String smsParam) {
		this.smsParam = smsParam;
	}

	public String getModuleCode() {
		return moduleCode;
	}

	public void setModuleCode(String moduleCode) {
		this.moduleCode = moduleCode;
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

	public Date getGmtExpDate() {
		return gmtExpDate;
	}

	public void setGmtExpDate(Date gmtExpDate) {
		this.gmtExpDate = gmtExpDate;
	}

}