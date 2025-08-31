package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "sy_course_scheduling")
public class SyCourseSchedulingDO {
    /**
     * 排课标识
     */
    @Id
    private Long schedulingId;
    /**
     * 课程ID
     */
    private Long courseId;
    /**
     * 课程简述
     */
    private String courseSketch;
    /**
     * 部门ID
     */
    private Long departmentId;
    /**
     * 授课老师
     */
    private String teachingTeacher;
    /**
     * 授课时间
     */
    private Date teachingDate;

    /**
     * 授课时间
     * 例如08:00-09:00
     */
    private String teachingTime;
    /**
     * 授课结束时间
     */
    private String teachingClassroom;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String schedulingState;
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
     * 课程名称
     */
    @Transient
    private String courseName;

    /**
     * 部门/班级名称
     */
    @Transient
    private String departmentName;

    public Long getSchedulingId() {
        return schedulingId;
    }

    public void setSchedulingId(Long schedulingId) {
        this.schedulingId = schedulingId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTeachingTeacher() {
        return teachingTeacher;
    }

    public void setTeachingTeacher(String teachingTeacher) {
        this.teachingTeacher = teachingTeacher;
    }

    public String getTeachingClassroom() {
        return teachingClassroom;
    }

    public void setTeachingClassroom(String teachingClassroom) {
        this.teachingClassroom = teachingClassroom;
    }

    public String getSchedulingState() {
        return schedulingState;
    }

    public void setSchedulingState(String schedulingState) {
        this.schedulingState = schedulingState;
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

    public Date getTeachingDate() {
        return teachingDate;
    }

    public void setTeachingDate(Date teachingDate) {
        this.teachingDate = teachingDate;
    }

    public String getTeachingTime() {
        return teachingTime;
    }

    public void setTeachingTime(String teachingTime) {
        this.teachingTime = teachingTime;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseSketch() {
        return courseSketch;
    }

    public void setCourseSketch(String courseSketch) {
        this.courseSketch = courseSketch;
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

}
