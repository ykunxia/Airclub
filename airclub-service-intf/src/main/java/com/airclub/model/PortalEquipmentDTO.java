package com.airclub.model;

import java.util.Date;

public class PortalEquipmentDTO {
	/**
	* 设备ID
	*/
	private Long equipmentId;
	/**
	* 设备名称
	*/
	private String equipmentName;
	/**
	* 设备类型
	M-机器
	*/
	private String equipmentType;
	/**
	* 设备状态
	0AA-正常
	0AB-维修
	0AC-保养
	0XX-删除
	*/
	private String equipmentState;
	/**
	* 设备排序
	*/
	private Double equipmentSort;
	/**
	* 所属部门ID
	*/
	private Long departmentId;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 创建时间
	*/
	private Date gmtCreated;
	/**
	* 修改时间
	*/
	private Date gmtModified;
	/**
	* 更新次数
	*/
	private Long version;

	private String equipmentStateName;

	public String getEquipmentStateName() {
		return equipmentStateName;
	}

	public void setEquipmentStateName(String equipmentStateName) {
		this.equipmentStateName = equipmentStateName;
	}

	public Long getEquipmentId() {
		return equipmentId;
	}

	public void setEquipmentId(Long equipmentId) {
		this.equipmentId = equipmentId;
	}

	public String getEquipmentName() {
		return equipmentName;
	}

	public void setEquipmentName(String equipmentName) {
		this.equipmentName = equipmentName;
	}

	public String getEquipmentType() {
		return equipmentType;
	}

	public void setEquipmentType(String equipmentType) {
		this.equipmentType = equipmentType;
	}

	public String getEquipmentState() {
		return equipmentState;
	}

	public void setEquipmentState(String equipmentState) {
		this.equipmentState = equipmentState;
	}

	public Double getEquipmentSort() {
		return equipmentSort;
	}

	public void setEquipmentSort(Double equipmentSort) {
		this.equipmentSort = equipmentSort;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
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