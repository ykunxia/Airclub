package com.airclub.model;

import java.util.Date;

public class SyCourseVideoDTO {
	/**
	* 视频ID
	*/
	private Long videoId;
	/**
	* 视频名称
	*/
	private String videoTitle;
	/**
	* 视频访问路径
	*/
	private String videoUrl;
	/**
	* 视频缩略图
	*/
	private String videoImage;
	/**
	* 视频来源
	1-本地
	2-网络
	*/
	private String videoSource;
	/**
	* 状态
	0AA-有效
	0XX-失效
	*/
	private String videoState;
	/**
	* 视频内容描述/简述
	*/
	private String videoDesc;
	/**
	* 所属课程ID
	*/
	private Long courseId;
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 上传者ID
	*/
	private Long uploadUserId;
	/**
	* 上传时间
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

	public String getCourseLevelName() {
		return courseLevelName;
	}

	public void setCourseLevelName(String courseLevelName) {
		this.courseLevelName = courseLevelName;
	}

	public Long getVideoId() {
		return videoId;
	}

	public void setVideoId(Long videoId) {
		this.videoId = videoId;
	}

	public String getVideoTitle() {
		return videoTitle;
	}

	public void setVideoTitle(String videoTitle) {
		this.videoTitle = videoTitle;
	}

	public String getVideoUrl() {
		return videoUrl;
	}

	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public String getVideoImage() {
		return videoImage;
	}

	public void setVideoImage(String videoImage) {
		this.videoImage = videoImage;
	}

	public String getVideoSource() {
		return videoSource;
	}

	public void setVideoSource(String videoSource) {
		this.videoSource = videoSource;
	}

	public String getVideoState() {
		return videoState;
	}

	public void setVideoState(String videoState) {
		this.videoState = videoState;
	}

	public String getVideoDesc() {
		return videoDesc;
	}

	public void setVideoDesc(String videoDesc) {
		this.videoDesc = videoDesc;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public Long getUploadUserId() {
		return uploadUserId;
	}

	public void setUploadUserId(Long uploadUserId) {
		this.uploadUserId = uploadUserId;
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