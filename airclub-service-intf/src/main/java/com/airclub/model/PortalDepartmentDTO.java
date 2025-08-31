package com.airclub.model;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class PortalDepartmentDTO {
	/**
	* 部门ID
	*/
	private Long departmentId;
	/**
	* 部门名称
	*/
	private String departmentName;
	/**
	* 部门状态
	0AA-有效
	0XX-失效
	*/
	private String departmentState;

	/***
	 * 排序（升序）
	 */
	private Float departmentSort;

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
	/**
	* 所属哪个部门的子部门
	*/
	private Long parentDepartmentId;

	/***
	 * 部门下有哪些人
	 */
	private List<PortalJobUserDTO> departmentUserDTOList;

	public List<PortalJobUserDTO> getDepartmentUserDTOList() {
		return departmentUserDTOList;
	}

	public void setDepartmentUserDTOList(List<PortalJobUserDTO> departmentUserDTOList) {
		this.departmentUserDTOList = departmentUserDTOList;
	}

	public Float getDepartmentSort() {
		return departmentSort;
	}

	public void setDepartmentSort(Float departmentSort) {
		this.departmentSort = departmentSort;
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

	public String getDepartmentState() {
		return departmentState;
	}

	public void setDepartmentState(String departmentState) {
		this.departmentState = departmentState;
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

	public Long getParentDepartmentId() {
		return parentDepartmentId;
	}

	public void setParentDepartmentId(Long parentDepartmentId) {
		this.parentDepartmentId = parentDepartmentId;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		PortalDepartmentDTO that = (PortalDepartmentDTO) o;
		return Objects.equals(departmentId, that.departmentId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(departmentId);
	}
}