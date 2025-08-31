package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;

public class SyDocumentDTO {
	/**
	* 文档标识
	*/
	private Long documentId;
	/**
	* 文档名称
	*/
	private String documentName;
	/**
	* 文档保存路径（相对路径）不包括文件名
	*/
	private String documentPath;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String documentState;
	/**
	* 课程标识
	*/
	private Long courseId;
	/**
	* 学员标识
	*/
	private Long userId;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 导出时间
	*/
	private Date gmtCreated;
	/**
	* 更新时间
	*/
	private Date gmtModified;
	/**
	* 更新次数
	*/
	private Integer version;
	/**
	 * 课程名称
	 */
	private String courseName;
	/**
	 * 课程级别
	 1-5
	 */
	private Integer courseLevel;

	/**
	 * 所属职级名称
	 */
	private String courseLevelName;

	/**
	 * 提交人
	 */
	private String userName;

	/***
	 * 文档访问路径
	 */
	private String documentAccessPath;

	public String getDocumentAccessPath() {
		return documentAccessPath;
	}

	public void setDocumentAccessPath(String documentAccessPath) {
		this.documentAccessPath = documentAccessPath;
	}

	public String getCourseLevelName() {
		return courseLevelName;
	}

	public void setCourseLevelName(String courseLevelName) {
		this.courseLevelName = courseLevelName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public Long getDocumentId() {
		return documentId;
	}

	public void setDocumentId(Long documentId) {
		this.documentId = documentId;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public String getDocumentPath() {
		return documentPath;
	}

	public void setDocumentPath(String documentPath) {
		this.documentPath = documentPath;
	}

	public String getDocumentState() {
		return documentState;
	}

	public void setDocumentState(String documentState) {
		this.documentState = documentState;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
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

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

}