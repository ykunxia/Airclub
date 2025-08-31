package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "sy_score")
public class SyScoreDO {
	/**
	* 成绩标识
	*/
	@Id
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

	/**
	 * 课程名称
	 */
	private String courseName;
	/**
	 * 课程级别
	 */
	private Integer courseLevel;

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