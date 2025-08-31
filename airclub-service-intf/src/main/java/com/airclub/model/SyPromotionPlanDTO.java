package com.airclub.model;

import java.util.Date;
import java.util.List;

public class SyPromotionPlanDTO {
	/**
	* 提升计划标识
	*/
	private Long planId;
	/**
	* 计划标题
	*/
	private String planTitle;
	/**
	* 所属类型
	1-5W2H
	2-工作闭环
	3-工作计划
	4-时间管理
	5-情绪管理
	6-个人软实力
	8-专业技能
	7-其它
	*/
	private Integer belongClass;

	private String belongClassName;

	/**
	* 计划内容
	*/
	private String planContent;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String planState;
	/**
	* 提交人标识
	*/
	private Long userId;
	/**
	* 租户标识
	*/
	private Long tenantId;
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
	/***
	 * 完成状态
	 * I-未完成
	 * C-完成
	 */
	private String completionState;

	/***
	 * 计划完成时间
	 */
	private String plannedCompletionTime;

	/***
	 * 实际完成时间
	 */
	private String actualCompletionTime;

	/**
	 * 提交人姓名
	 */
	private String userName;

	/**
	 * 进展详情
	 */
	private List<PortalTrackDetailDTO> portalTrackDetailDTOList;


	public List<PortalTrackDetailDTO> getPortalTrackDetailDTOList() {
		return portalTrackDetailDTOList;
	}

	public void setPortalTrackDetailDTOList(List<PortalTrackDetailDTO> portalTrackDetailDTOList) {
		this.portalTrackDetailDTOList = portalTrackDetailDTOList;
	}

	public String getCompletionState() {
		return completionState;
	}

	public void setCompletionState(String completionState) {
		this.completionState = completionState;
	}

	public String getPlannedCompletionTime() {
		return plannedCompletionTime;
	}

	public void setPlannedCompletionTime(String plannedCompletionTime) {
		this.plannedCompletionTime = plannedCompletionTime;
	}

	public String getActualCompletionTime() {
		return actualCompletionTime;
	}

	public void setActualCompletionTime(String actualCompletionTime) {
		this.actualCompletionTime = actualCompletionTime;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getBelongClassName() {
		return belongClassName;
	}

	public void setBelongClassName(String belongClassName) {
		this.belongClassName = belongClassName;
	}

	public Long getPlanId() {
		return planId;
	}

	public void setPlanId(Long planId) {
		this.planId = planId;
	}

	public String getPlanTitle() {
		return planTitle;
	}

	public void setPlanTitle(String planTitle) {
		this.planTitle = planTitle;
	}

	public Integer getBelongClass() {
		return belongClass;
	}

	public void setBelongClass(Integer belongClass) {
		this.belongClass = belongClass;
	}

	public String getPlanContent() {
		return planContent;
	}

	public void setPlanContent(String planContent) {
		this.planContent = planContent;
	}

	public String getPlanState() {
		return planState;
	}

	public void setPlanState(String planState) {
		this.planState = planState;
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

}