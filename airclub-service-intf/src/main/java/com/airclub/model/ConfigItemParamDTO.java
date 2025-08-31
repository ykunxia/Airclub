package com.airclub.model;

import java.util.Date;

public class ConfigItemParamDTO {
	/**
	* 配置项KEY
	*/
	private String paramCode;
	/**
	* 配置项名称
	*/
	private String paramName;
	/**
	* 配置项值
	*/
	private String paramValue;
	/**
	* 默认值
	*/
	private String defaultValue;
	/**
	* 描述备注
	*/
	private String comments;
	/**
	* 指定业务模块Code
	*/
	private String bizModuleCode;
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
	private Integer version;

	public String getParamCode() {
		return paramCode;
	}

	public void setParamCode(String paramCode) {
		this.paramCode = paramCode;
	}

	public String getParamName() {
		return paramName;
	}

	public void setParamName(String paramName) {
		this.paramName = paramName;
	}

	public String getParamValue() {
		return paramValue;
	}

	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getBizModuleCode() {
		return bizModuleCode;
	}

	public void setBizModuleCode(String bizModuleCode) {
		this.bizModuleCode = bizModuleCode;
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