package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "portal_track_detail")
public class PortalTrackDetailDO {
	/**
	* 跟踪标识
	*/
	@Id
	private Long trackId;
	/**
	* 跟踪类型 PP[SY_PROMOTION_PLAN] 
	*/
	private String trackType;
	/**
	* 外键ID
	*/
	private Long trackFkId;
	/**
	* 跟踪描述
	*/
	private String trackRemark;
	/**
	* 操作人
	*/
	private String operator;
	/**
	* 状态
	*/
	private String trackState;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 记录时间
	*/
	private Date gmtCreated;
	/**
	* 修改时间
	*/
	private Date gmtModified;
	/**
	* 修改次数
	*/
	private Integer version;

	public Long getTrackId() {
		return trackId;
	}

	public void setTrackId(Long trackId) {
		this.trackId = trackId;
	}

	public String getTrackType() {
		return trackType;
	}

	public void setTrackType(String trackType) {
		this.trackType = trackType;
	}

	public Long getTrackFkId() {
		return trackFkId;
	}

	public void setTrackFkId(Long trackFkId) {
		this.trackFkId = trackFkId;
	}

	public String getTrackRemark() {
		return trackRemark;
	}

	public void setTrackRemark(String trackRemark) {
		this.trackRemark = trackRemark;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getTrackState() {
		return trackState;
	}

	public void setTrackState(String trackState) {
		this.trackState = trackState;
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

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

}