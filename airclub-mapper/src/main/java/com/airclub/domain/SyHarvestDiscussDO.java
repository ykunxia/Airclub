package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "sy_harvest_discuss")
public class SyHarvestDiscussDO {
	/**
	* 讨论标识
	*/
	@Id
	private Long discussId;
	/**
	* 留言内容
	*/
	private String discussContent;
	/**
	* 收获ID
	*/
	private Long harvestId;
	/**
	* 父级标识
	*/
	private Long parentDiscussId;
	/**
	* 0AA-有效
	0XX-失效
	*/
	private String discussState;
	/**
	* 提交人
	*/
	private Long userId;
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

	@Transient
	private String discussOperatorName;

	public String getDiscussOperatorName() {
		return discussOperatorName;
	}

	public void setDiscussOperatorName(String discussOperatorName) {
		this.discussOperatorName = discussOperatorName;
	}

	public Long getDiscussId() {
		return discussId;
	}

	public void setDiscussId(Long discussId) {
		this.discussId = discussId;
	}

	public String getDiscussContent() {
		return discussContent;
	}

	public void setDiscussContent(String discussContent) {
		this.discussContent = discussContent;
	}

	public Long getHarvestId() {
		return harvestId;
	}

	public void setHarvestId(Long harvestId) {
		this.harvestId = harvestId;
	}

	public Long getParentDiscussId() {
		return parentDiscussId;
	}

	public void setParentDiscussId(Long parentDiscussId) {
		this.parentDiscussId = parentDiscussId;
	}

	public String getDiscussState() {
		return discussState;
	}

	public void setDiscussState(String discussState) {
		this.discussState = discussState;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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