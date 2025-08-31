package com.airclub.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "portal_user")
public class PortalUserDO implements Serializable {

    /**
     * 标识主键
     * 定义ID的生成规则，每次保存后返回ID
     */
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "USER_ID", unique = true, nullable = false, length = 32)
    /**
     * 用户标识
     */
    private Long userId;

    @Column(name = "USER_NAME")
    /***
     * 用户名
     */
    private String userName;

    @Column(name = "USER_CODE")
    /***
     * 登录名
     */
    private String userCode;

    /***
     * 登录密码
     */
    private String userPwd;


    /***
     * 用户手机号
     */
    private String userNbr;

    /***
     * 用户邮箱
     */
    private String userEmail;

    /***
     * 状态
     * 0AA：有效,0BA：被禁用,0XX：作废
     */
    private String userState;

    /***
     * 角色ID
     */
    private Long roleId;

    @Column(name = "TENANT_ID")
    /***
     * 租户ID
     */
    private Long tenantId;

    /***
     * 今天登录次数
     */
    private Integer todayLoginTimes;

    /***
     * 登录次数
     */
    private Integer loginTimes;

    /***
     * 登录sessionId
     */
    private String loginSessionId;

//    TableField
//    https://www.cnblogs.com/qingmuchuanqi48/p/11878797.html
    /***
     * 登录时间
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Date lastLoginTime;

    /***
     * 登出时间
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Date lastLogoutTime;

    /***
     * 登录IP
     */
    private String lastLoginIp;

    /***
     * 注册时间
     */
    private Date gmtCreated;

    /***
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;

    /***
     * 修改次数
     */
    private Long version;

    /**
     * 员工标识
     */
    private Long staffId;

    /**
     * 企业标识
     */
    private Long enterpriseId;

    /***
     * 用户头像
     */
    private String userPhoto;

    @Transient
    private String roleName;

    /**
     * 角色欢迎页面
     */
    @Transient
    private String welcomePage;
    /**
     * 角色所属公司
     */
    @Transient
    private Long roleEnterpriseId;

    /**
     * 积分总数
     */
    @Transient
    private Long pointTotalValue;

    /***
     * 上次修改密码时间
     */
    @Transient
    private Date gmtLastModifyPwd;

    public Date getGmtLastModifyPwd() {
        return gmtLastModifyPwd;
    }

    public void setGmtLastModifyPwd(Date gmtLastModifyPwd) {
        this.gmtLastModifyPwd = gmtLastModifyPwd;
    }

    public Long getPointTotalValue() {
        return pointTotalValue;
    }

    public void setPointTotalValue(Long pointTotalValue) {
        this.pointTotalValue = pointTotalValue;
    }

    public String getUserPhoto() {
        return userPhoto;
    }

    public void setUserPhoto(String userPhoto) {
        this.userPhoto = userPhoto;
    }

    public Long getRoleEnterpriseId() {
        return roleEnterpriseId;
    }

    public void setRoleEnterpriseId(Long roleEnterpriseId) {
        this.roleEnterpriseId = roleEnterpriseId;
    }

    public String getWelcomePage() {
        return welcomePage;
    }

    public void setWelcomePage(String welcomePage) {
        this.welcomePage = welcomePage;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserCode() {
        return userCode;
    }

    public void setUserCode(String userCode) {
        this.userCode = userCode;
    }

    public String getUserPwd() {
        return userPwd;
    }

    public void setUserPwd(String userPwd) {
        this.userPwd = userPwd;
    }

    public String getUserNbr() {
        return userNbr;
    }

    public void setUserNbr(String userNbr) {
        this.userNbr = userNbr;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserState() {
        return userState;
    }

    public void setUserState(String userState) {
        this.userState = userState;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public Integer getLoginTimes() {
        return loginTimes;
    }

    public void setLoginTimes(Integer loginTimes) {
        this.loginTimes = loginTimes;
    }

    public Integer getTodayLoginTimes() {
        return todayLoginTimes;
    }

    public void setTodayLoginTimes(Integer todayLoginTimes) {
        this.todayLoginTimes = todayLoginTimes;
    }

    public String getLoginSessionId() {
        return loginSessionId;
    }

    public void setLoginSessionId(String loginSessionId) {
        this.loginSessionId = loginSessionId;
    }

    public Date getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public Date getLastLogoutTime() {
        return lastLogoutTime;
    }

    public void setLastLogoutTime(Date lastLogoutTime) {
        this.lastLogoutTime = lastLogoutTime;
    }

    public String getLastLoginIp() {
        return lastLoginIp;
    }

    public void setLastLoginIp(String lastLoginIp) {
        this.lastLoginIp = lastLoginIp;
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
