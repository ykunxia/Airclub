package com.airclub.model;

import java.util.Date;
import java.util.List;

public class SyScoreDTO {
	/**
	* 成绩标识
	*/
	private Long scoreId;
	/**
	* 课程标识
	*/
	private Long courseId;
	/**
	* 得分
	50-不及格
	60-及格
	80-良
	90-优秀
	*/
	private Integer score;
	/**
	* 学员标识
	*/
	private Long userId;
	/**
	* 得分状态
	0AA-有效
	0XX-失效
	*/
	private String scoreState;
	/**
	* 创建时间
	*/
	private Date gmtCreated;
	/**
	* 修改时间
	*/
	private Date gmtModified;
	/**
	* 修改次数
	*/
	private Long version;
	/***
	 * 员工姓名
	 */
	private String staffName;

	private List<SyScoreDTO> newStaffScoreList;

	private List<SyScoreDTO> oldStaffScoreList;
	/***
	 * 旧的分数
	 */
	private Integer oldScore;

	/**
	 * 课程名称
	 */
	private String courseName;
	/**
	 * 课程级别
	 */
	private Integer courseLevel;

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

	public Integer getOldScore() {
		return oldScore;
	}

	public void setOldScore(Integer oldScore) {
		this.oldScore = oldScore;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public List<SyScoreDTO> getNewStaffScoreList() {
		return newStaffScoreList;
	}

	public void setNewStaffScoreList(List<SyScoreDTO> newStaffScoreList) {
		this.newStaffScoreList = newStaffScoreList;
	}

	public List<SyScoreDTO> getOldStaffScoreList() {
		return oldStaffScoreList;
	}

	public void setOldStaffScoreList(List<SyScoreDTO> oldStaffScoreList) {
		this.oldStaffScoreList = oldStaffScoreList;
	}

	public Long getScoreId() {
		return scoreId;
	}

	public void setScoreId(Long scoreId) {
		this.scoreId = scoreId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getScoreState() {
		return scoreState;
	}

	public void setScoreState(String scoreState) {
		this.scoreState = scoreState;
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