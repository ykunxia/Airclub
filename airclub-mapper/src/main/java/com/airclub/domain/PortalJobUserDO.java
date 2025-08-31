package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "portal_job_user")
public class PortalJobUserDO {
	/**
	* 岗位-用户关系标识
	*/
	@Id
	private Long jobUserId;
	/**
	* 
	*/
	private Long jobId;
	/**
	* 
	*/
	private Long userId;
	/**
	* 岗位-人员关系状态
	0AA-有效
	0XX-失效
	*/
	private String jobUserState;
	/**
	* 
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

	/***
	 * 员工姓名
	 */
	@Transient
	private String staffName;

	/***
	 * 员工联系方式
	 */
	@Transient
	private String staffAccNbr;

	@Transient
	private String jobName;

	@Transient
	private Long departmentId;

	@Transient
	private String departmentName;

	/**
	 * 职级权重
	 */
	@Transient
	private Integer powerLevel;

	public Integer getPowerLevel() {
		return powerLevel;
	}

	public void setPowerLevel(Integer powerLevel) {
		this.powerLevel = powerLevel;
	}

	public String getStaffAccNbr() {
		return staffAccNbr;
	}

	public void setStaffAccNbr(String staffAccNbr) {
		this.staffAccNbr = staffAccNbr;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public Long getJobUserId() {
		return jobUserId;
	}

	public void setJobUserId(Long jobUserId) {
		this.jobUserId = jobUserId;
	}

	public Long getJobId() {
		return jobId;
	}

	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getJobUserState() {
		return jobUserState;
	}

	public void setJobUserState(String jobUserState) {
		this.jobUserState = jobUserState;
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