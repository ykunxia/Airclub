package com.airclub.model;

import java.util.Date;
import java.util.List;

public class PortalJobUserDTO {
	/**
	* 岗位-用户关系标识
	*/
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
	private String staffName;

	/***
	 * 员工联系方式
	 */
	private String staffAccNbr;

	/**
	 * 工作名称
	 */
	private String jobName;

	/***
	 * 部门Id
	 */
	private Long departmentId;

	/***
	 * 部门名称
	 */
	private String departmentName;

	private List<Long> selStaffIdList;

	private List<Long> oldSelStaffIdList;

	/**
	 * 职级权重
	 */
	private Integer powerLevel;

	public Integer getPowerLevel() {
		return powerLevel;
	}

	public void setPowerLevel(Integer powerLevel) {
		this.powerLevel = powerLevel;
	}

	public List<Long> getSelStaffIdList() {
		return selStaffIdList;
	}

	public void setSelStaffIdList(List<Long> selStaffIdList) {
		this.selStaffIdList = selStaffIdList;
	}

	public List<Long> getOldSelStaffIdList() {
		return oldSelStaffIdList;
	}

	public void setOldSelStaffIdList(List<Long> oldSelStaffIdList) {
		this.oldSelStaffIdList = oldSelStaffIdList;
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