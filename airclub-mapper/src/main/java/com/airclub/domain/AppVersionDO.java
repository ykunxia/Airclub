package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "app_version")
public class AppVersionDO {
	/**
	* 主键
	*/
	@Id
	private Long appId;
	/**
	* 版本号
	*/
	private String appVersion;
	/**
	* APP下载地址
	*/
	private String appDownUrl;
	/**
	* 下载次数
	*/
	private Long downTimes;
	/**
	* 版本描述
	*/
	private String appDesc;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String appState;
	/**
	* 
	*/
	private Date gmtCreated;
	/**
	* 
	*/
	private Date gmtModified;
	/**
	* 
	*/
	private Long version;

	public Long getAppId() {
		return appId;
	}

	public void setAppId(Long appId) {
		this.appId = appId;
	}

	public String getAppVersion() {
		return appVersion;
	}

	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}

	public String getAppDownUrl() {
		return appDownUrl;
	}

	public void setAppDownUrl(String appDownUrl) {
		this.appDownUrl = appDownUrl;
	}

	public Long getDownTimes() {
		return downTimes;
	}

	public void setDownTimes(Long downTimes) {
		this.downTimes = downTimes;
	}

	public String getAppDesc() {
		return appDesc;
	}

	public void setAppDesc(String appDesc) {
		this.appDesc = appDesc;
	}

	public String getAppState() {
		return appState;
	}

	public void setAppState(String appState) {
		this.appState = appState;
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