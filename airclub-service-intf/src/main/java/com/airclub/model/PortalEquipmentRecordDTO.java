package com.airclub.model;

import java.util.Date;

public class PortalEquipmentRecordDTO {
	/**
	* 设备维护ID
	*/
	private Long recordId;
	/**
	* 设备ID
	*/
	private Long equipmentId;
	/**
	* 设备状态
	0AA-正常
	0AB-维修
	0AC-保养
	0XX-删除
	*/
	private String equipmentState;
	/**
	* 描述
	*/
	private String remark;
	/**
	* 图片
	*/
	private String pic;
	/**
	* 状态记录时间
	*/
	private Date gmtCreated;
	/**
	* 更新时间
	*/
	private Date gmtModified;
	/**
	* 
	*/
	private Long version;

	private String equipmentStateName;

	public String getEquipmentStateName() {
		return equipmentStateName;
	}

	public void setEquipmentStateName(String equipmentStateName) {
		this.equipmentStateName = equipmentStateName;
	}

	public Long getRecordId() {
		return recordId;
	}

	public void setRecordId(Long recordId) {
		this.recordId = recordId;
	}

	public Long getEquipmentId() {
		return equipmentId;
	}

	public void setEquipmentId(Long equipmentId) {
		this.equipmentId = equipmentId;
	}

	public String getEquipmentState() {
		return equipmentState;
	}

	public void setEquipmentState(String equipmentState) {
		this.equipmentState = equipmentState;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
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