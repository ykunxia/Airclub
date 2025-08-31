package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "portal_target_setting")
public class PortalTargetSettingDO {
	/**
	* 目标标识
	*/
	@Id
	private Long targetId;
	/**
	* 目标类型 
	Y：年度目标 
	M：月目标 
	Q：季度
	*/
	private String targetType;
	/**
	* 目标对象 示例：
	2022（2022年）、
	2022-03（2022年3月份）、
	2022-Q1（2022年第1季度）
	*/
	private String targetObject;
	/***
	 * 目标对象格式化
	 */
	private String targetObjectFormat;
	/**
	* 目标值
	*/
	private Long targetValue;
	/***
	 * 目标分类
	 * S：销售目标
	 * P：回款目标
	 */
	private String targetFlag;
	/**
	* 目标执行主体：租户标识
	*/
	private Long tenantId;
	/**
	* 目标执行主体：用户标识，
	为空即是租户的目标，不为空为该用户目标
	*/
	private Long userId;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String targetState;
	/**
	* 创建时间
	*/
	private Date gmtCreated;
	/**
	* 最近一次修改的时间
	*/
	private Date gmtModified;
	/**
	* 更新次数
	*/
	private Integer version;


	private Date dateBegin;

	private Date dateEnd;

	public Date getDateBegin() {
		return dateBegin;
	}

	public void setDateBegin(Date dateBegin) {
		this.dateBegin = dateBegin;
	}

	public Date getDateEnd() {
		return dateEnd;
	}

	public void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}

	public Long getTargetId() {
		return targetId;
	}

	public void setTargetId(Long targetId) {
		this.targetId = targetId;
	}

	public String getTargetType() {
		return targetType;
	}

	public void setTargetType(String targetType) {
		this.targetType = targetType;
	}

	public String getTargetObject() {
		return targetObject;
	}

	public void setTargetObject(String targetObject) {
		this.targetObject = targetObject;
	}

	public String getTargetObjectFormat() {
		return targetObjectFormat;
	}

	public void setTargetObjectFormat(String targetObjectFormat) {
		this.targetObjectFormat = targetObjectFormat;
	}

	public Long getTargetValue() {
		return targetValue;
	}

	public void setTargetValue(Long targetValue) {
		this.targetValue = targetValue;
	}

	public String getTargetFlag() {
		return targetFlag;
	}

	public void setTargetFlag(String targetFlag) {
		this.targetFlag = targetFlag;
	}

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getTargetState() {
		return targetState;
	}

	public void setTargetState(String targetState) {
		this.targetState = targetState;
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