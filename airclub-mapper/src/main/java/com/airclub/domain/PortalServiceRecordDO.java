package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "portal_service_record")
public class PortalServiceRecordDO {
	/**
	* 记录标识
	*/
	@Id
	private Long recordId;
	/**
	* 接口地址
	*/
	private String requestUrl;
	/**
	* 请求方式
	*/
	private String requestMethod;
	/**
	* 接口结果
	Y-成功
	N-失败
	*/
	private String responseFlag;
	/**
	* 接口耗时，单位（毫秒）
	*/
	private Long responseDuration;
	/**
	* 接口参数
	*/
	private String requestParams;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 状态
	A-有效
	X-删除
	*/
	private String recordState;
	/**
	* 创建时间
	*/
	private Date gmtCreated;

	/***
	 * 错误描述
	 */
	private String errorDescribe;

	/***
	 * 会话标识
	 */
	private String sessionId;

	public String getErrorDescribe() {
		return errorDescribe;
	}

	public void setErrorDescribe(String errorDescribe) {
		this.errorDescribe = errorDescribe;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public Long getRecordId() {
		return recordId;
	}

	public void setRecordId(Long recordId) {
		this.recordId = recordId;
	}

	public String getRequestUrl() {
		return requestUrl;
	}

	public void setRequestUrl(String requestUrl) {
		this.requestUrl = requestUrl;
	}

	public String getRequestMethod() {
		return requestMethod;
	}

	public void setRequestMethod(String requestMethod) {
		this.requestMethod = requestMethod;
	}

	public String getResponseFlag() {
		return responseFlag;
	}

	public void setResponseFlag(String responseFlag) {
		this.responseFlag = responseFlag;
	}

	public Long getResponseDuration() {
		return responseDuration;
	}

	public void setResponseDuration(Long responseDuration) {
		this.responseDuration = responseDuration;
	}

	public String getRequestParams() {
		return requestParams;
	}

	public void setRequestParams(String requestParams) {
		this.requestParams = requestParams;
	}

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public String getRecordState() {
		return recordState;
	}

	public void setRecordState(String recordState) {
		this.recordState = recordState;
	}

	public Date getGmtCreated() {
		return gmtCreated;
	}

	public void setGmtCreated(Date gmtCreated) {
		this.gmtCreated = gmtCreated;
	}

}