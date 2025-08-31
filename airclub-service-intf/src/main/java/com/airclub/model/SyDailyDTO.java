package com.airclub.model;

import java.util.Date;

public class SyDailyDTO {
	/**
	* 日报标识
	*/
	private Long dailyId;
	/**
	* 提交日期
	*/
	private String dailyDate;
	/**
	* 0AA-有效
	0XX-失效
	*/
	private String dailyState;
	/**
	* 完成的工作
	*/
	private String finishedWork;
	/**
	* 
	*/
	private String unfinishedWork;
	/**
	* 需协调工作
	*/
	private String requiresCoordinationWork;
	/**
	* 工作计划
	*/
	private String workPlan;
	/**
	* 提交人标识
	*/
	private Long userId;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 提交时间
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
	* 审核得分
	*/
	private Long auditScore;
	/**
	* 审核意见
	*/
	private String auditOpinion;
	/**
	* 审核操作人
	*/
	private String auditOperator;
	/**
	* 审核时间
	*/
	private Date auditTime;
	/**
	 * 提交人姓名
	 */
	private String userName;

	/**
	 * 权力级别，数值越大，权力越大
	 */
	private Integer powerLevel;
	/**
	 * 留言数量
	 */
	private Long messageNum;


	public Long getMessageNum() {
		return messageNum;
	}

	public void setMessageNum(Long messageNum) {
		this.messageNum = messageNum;
	}

	public Integer getPowerLevel() {
		return powerLevel;
	}

	public void setPowerLevel(Integer powerLevel) {
		this.powerLevel = powerLevel;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Long getDailyId() {
		return dailyId;
	}

	public void setDailyId(Long dailyId) {
		this.dailyId = dailyId;
	}

	public String getDailyDate() {
		return dailyDate;
	}

	public void setDailyDate(String dailyDate) {
		this.dailyDate = dailyDate;
	}

	public String getDailyState() {
		return dailyState;
	}

	public void setDailyState(String dailyState) {
		this.dailyState = dailyState;
	}

	public String getFinishedWork() {
		return finishedWork;
	}

	public void setFinishedWork(String finishedWork) {
		this.finishedWork = finishedWork;
	}

	public String getUnfinishedWork() {
		return unfinishedWork;
	}

	public void setUnfinishedWork(String unfinishedWork) {
		this.unfinishedWork = unfinishedWork;
	}

	public String getRequiresCoordinationWork() {
		return requiresCoordinationWork;
	}

	public void setRequiresCoordinationWork(String requiresCoordinationWork) {
		this.requiresCoordinationWork = requiresCoordinationWork;
	}

	public String getWorkPlan() {
		return workPlan;
	}

	public void setWorkPlan(String workPlan) {
		this.workPlan = workPlan;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public Long getAuditScore() {
		return auditScore;
	}

	public void setAuditScore(Long auditScore) {
		this.auditScore = auditScore;
	}

	public String getAuditOpinion() {
		return auditOpinion;
	}

	public void setAuditOpinion(String auditOpinion) {
		this.auditOpinion = auditOpinion;
	}

	public String getAuditOperator() {
		return auditOperator;
	}

	public void setAuditOperator(String auditOperator) {
		this.auditOperator = auditOperator;
	}

	public Date getAuditTime() {
		return auditTime;
	}

	public void setAuditTime(Date auditTime) {
		this.auditTime = auditTime;
	}

}