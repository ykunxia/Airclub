package com.airclub.model;

import java.util.Date;

public class PortalJobDTO {
	/**
	* 岗位标识
	*/
	private Long jobId;
	/**
	* 岗位名称
	*/
	private String jobName;
	/**
	* 岗位
	*/
	private Integer jobAmount;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String jobState;
	/**
	* 所属部门
	*/
	private Long departmentId;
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

	private String departmentName;

	/**
	 * 权力级别，数值越大，权力越大
	 */
	private Integer powerLevel;

	public Integer getPowerLevel() {
		return powerLevel;
	}

	public void setPowerLevel(Integer powerLevel) {
		this.powerLevel = powerLevel;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public Long getJobId() {
		return jobId;
	}

	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}

	public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public Integer getJobAmount() {
		return jobAmount;
	}

	public void setJobAmount(Integer jobAmount) {
		this.jobAmount = jobAmount;
	}

	public String getJobState() {
		return jobState;
	}

	public void setJobState(String jobState) {
		this.jobState = jobState;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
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