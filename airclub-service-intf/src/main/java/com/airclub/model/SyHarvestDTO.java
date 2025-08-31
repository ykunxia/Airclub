package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;

public class SyHarvestDTO {
	/**
	* 收获标识
	*/
	private Long harvestId;
	/**
	* 收获标题
	*/
	private String harvestTitle;
	/**
	* 收获内容
	*/
	private String harvestContent;
	/**
	* 收获状态
	0AA-有效
	0XX-失效
	*/
	private String harvestState;
	/**
	* 是否公开
	Y-公开
	N-私密（不公开）
	*/
	private String visible;
	/**
	* 提交人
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
	* 打分
	1-优
	0-中
	-1-差
	*/
	private Integer score;
	/**
	* 打分操作人
	*/
	private String scoreOperator;
	/**
	* 打分操作时间
	*/
	private Date scoreTime;

	/***
	 * 提交人
	 */

	private String userName;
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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Long getHarvestId() {
		return harvestId;
	}

	public void setHarvestId(Long harvestId) {
		this.harvestId = harvestId;
	}

	public String getHarvestTitle() {
		return harvestTitle;
	}

	public void setHarvestTitle(String harvestTitle) {
		this.harvestTitle = harvestTitle;
	}

	public String getHarvestContent() {
		return harvestContent;
	}

	public void setHarvestContent(String harvestContent) {
		this.harvestContent = harvestContent;
	}

	public String getHarvestState() {
		return harvestState;
	}

	public void setHarvestState(String harvestState) {
		this.harvestState = harvestState;
	}

	public String getVisible() {
		return visible;
	}

	public void setVisible(String visible) {
		this.visible = visible;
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

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public String getScoreOperator() {
		return scoreOperator;
	}

	public void setScoreOperator(String scoreOperator) {
		this.scoreOperator = scoreOperator;
	}

	public Date getScoreTime() {
		return scoreTime;
	}

	public void setScoreTime(Date scoreTime) {
		this.scoreTime = scoreTime;
	}

}