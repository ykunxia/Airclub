package com.airclub.model;

import java.util.Date;

public class SyDailyAuditTaskDTO {
	/**
	* 任务ID
	*/
	private Long taskId;
	/**
	* 日报标识
	*/
	private Long dailyId;
	/**
	* 审核人标识
	*/
	private Long userId;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String taskState;
	/**
	* 
	*/
	private Date gmtCreated;
	/**
	* 
	*/
	private Date gmtModified;
	/**
	* 更新次数
	*/
	private Long version;

	private SyDailyDTO syDailyDTO;

	public SyDailyDTO getSyDailyDTO() {
		return syDailyDTO;
	}

	public void setSyDailyDTO(SyDailyDTO syDailyDTO) {
		this.syDailyDTO = syDailyDTO;
	}

	public Long getTaskId() {
		return taskId;
	}

	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}

	public Long getDailyId() {
		return dailyId;
	}

	public void setDailyId(Long dailyId) {
		this.dailyId = dailyId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getTaskState() {
		return taskState;
	}

	public void setTaskState(String taskState) {
		this.taskState = taskState;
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