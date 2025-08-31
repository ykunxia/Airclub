package com.airclub.model;

import java.util.Date;

public class SyCourseDTO {
	/**
	* 课程标识
	*/
	private Long courseId;
	/**
	* 课程名称
	*/
	private String courseName;

	/***
	 * 排序
	 */
	private Float courseSort;

	/**
	 * 课程级别
	 * 1-P1
	 * 2-P2
	 * 3-P3
	 * 4-P4
	 * 5-P5
	 * 6-P6
	*/
	private Integer courseLevel;

	/***
	 *
	 */
	private String courseLevelName;

	/**
	* 课程状态
	0AA-有效
	0XX-失效
	*/
	private String courseState;
	/**
	* 所属租户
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
	 * 场景
	 * D-数字化管理
	 * T-培训考试
	 */
	private String scene;

	public String getScene() {
		return scene;
	}

	public void setScene(String scene) {
		this.scene = scene;
	}

	public Float getCourseSort() {
		return courseSort;
	}

	public void setCourseSort(Float courseSort) {
		this.courseSort = courseSort;
	}

	public String getCourseLevelName() {
		return courseLevelName;
	}

	public void setCourseLevelName(String courseLevelName) {
		this.courseLevelName = courseLevelName;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public Integer getCourseLevel() {
		return courseLevel;
	}

	public void setCourseLevel(Integer courseLevel) {
		this.courseLevel = courseLevel;
	}

	public String getCourseState() {
		return courseState;
	}

	public void setCourseState(String courseState) {
		this.courseState = courseState;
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