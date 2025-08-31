package com.airclub.model;

import com.alibaba.fastjson.JSONObject;

import javax.persistence.Transient;
import java.util.Date;
import java.util.List;

public class PortalUserDTO {

    /**
     * 用户标识
     */
    private Long userId;

    /***
     * 学生在Excel中的位置
     */
    private String excelRowIndex;

    /***
     * 用户名
     */
    private String userName;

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

    /***
     * 名称
     */
    private String roleName;

    /***
     * 租户标识
     */
    private Long tenantId;



    /***
     * 租户名称
     */
    private String tenantName;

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

    /***
     * 登录时间
     */
    private Date lastLoginTime;

    /***
     * 登出时间
     */
    private Date lastLogoutTime;

    /***
     * 登录IP
     */
    private String lastLoginIp;

    /***
     * 注册时间
     */
    private Date insertTime;

    /***
     * 登录者角色信息
     */
    private PortalRoleDTO portalRoleDTO;

    /***
     * 租户扩展属性
     */
    private JSONObject tenantExtAttrJSON;

    /***
     * 编辑&删除有效期设置，单位为小时
     */
    private long editDeleteTimeLimit;

    /***
     * 手机顶部的颜色
     */
    private String mobileStyleHeadBackgroundColor;

    /***
     * 手机底部导航颜色
     */
    private String mobileStyleBottomNavigateBackgroundColor;

    /***
     * 手机内容主体背景色
     */
    private String mobileStyleBodyBackgroundColor;

    /***
     * 是否管理设备
     * 默认不管理-false
     */
    private boolean equipmentMgr;

    /***
     * 是否为某个科室的库管员
     *
     */
    private String departmentSelectedStaff;

    /***
     * 是否在某个职位上
     *
     */
    private String jobSelectedStaff;

    /***
     * 任职的部门
     */
    private List<PortalDepartmentDTO> portalDepartmentDTOList;

    /***
     * 任职的职位
     */
    private List<PortalJobDTO> portalJobDTOList;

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

    /**
     * 角色欢迎页面
     */
    private String welcomePage;
    /**
     * 角色所属公司
     */
    private Long roleEnterpriseId;

    /***
     * 是否被选为抄送人
     *
     */
    private String ccConfigSelectedUser;

    /**
     * 积分总数
     */
    @Transient
    private Long pointTotalValue;

    /***
     * 上次修改密码时间
     */
    private Date gmtLastModifyPwd;

    /***
     * 销售额
     */
    private Double saleAmount;


    public Double getSaleAmount() {
        return saleAmount;
    }

    public void setSaleAmount(Double saleAmount) {
        this.saleAmount = saleAmount;
    }

    public JSONObject getTenantExtAttrJSON() {
        return tenantExtAttrJSON;
    }

    public void setTenantExtAttrJSON(JSONObject tenantExtAttrJSON) {
        this.tenantExtAttrJSON = tenantExtAttrJSON;
    }

    public String getDepartmentSelectedStaff() {
        return departmentSelectedStaff;
    }

    public void setDepartmentSelectedStaff(String departmentSelectedStaff) {
        this.departmentSelectedStaff = departmentSelectedStaff;
    }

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

    public String getCcConfigSelectedUser() {
        return ccConfigSelectedUser;
    }

    public void setCcConfigSelectedUser(String ccConfigSelectedUser) {
        this.ccConfigSelectedUser = ccConfigSelectedUser;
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

    public String getExcelRowIndex() {
        return excelRowIndex;
    }

    public void setExcelRowIndex(String excelRowIndex) {
        this.excelRowIndex = excelRowIndex;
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

    public String getMobileStyleHeadBackgroundColor() {
        return mobileStyleHeadBackgroundColor;
    }

    public void setMobileStyleHeadBackgroundColor(String mobileStyleHeadBackgroundColor) {
        this.mobileStyleHeadBackgroundColor = mobileStyleHeadBackgroundColor;
    }

    public String getMobileStyleBottomNavigateBackgroundColor() {
        return mobileStyleBottomNavigateBackgroundColor;
    }

    public void setMobileStyleBottomNavigateBackgroundColor(String mobileStyleBottomNavigateBackgroundColor) {
        this.mobileStyleBottomNavigateBackgroundColor = mobileStyleBottomNavigateBackgroundColor;
    }

    public String getMobileStyleBodyBackgroundColor() {
        return mobileStyleBodyBackgroundColor;
    }

    public void setMobileStyleBodyBackgroundColor(String mobileStyleBodyBackgroundColor) {
        this.mobileStyleBodyBackgroundColor = mobileStyleBodyBackgroundColor;
    }

    public List<PortalDepartmentDTO> getPortalDepartmentDTOList() {
        return portalDepartmentDTOList;
    }

    public void setPortalDepartmentDTOList(List<PortalDepartmentDTO> portalDepartmentDTOList) {
        this.portalDepartmentDTOList = portalDepartmentDTOList;
    }

    public List<PortalJobDTO> getPortalJobDTOList() {
        return portalJobDTOList;
    }

    public void setPortalJobDTOList(List<PortalJobDTO> portalJobDTOList) {
        this.portalJobDTOList = portalJobDTOList;
    }

    public boolean isEquipmentMgr() {
        return equipmentMgr;
    }

    public void setEquipmentMgr(boolean equipmentMgr) {
        this.equipmentMgr = equipmentMgr;
    }

    public String getJobSelectedStaff() {
        return jobSelectedStaff;
    }

    public void setJobSelectedStaff(String jobSelectedStaff) {
        this.jobSelectedStaff = jobSelectedStaff;
    }

    public long getEditDeleteTimeLimit() {
        return editDeleteTimeLimit;
    }

    public void setEditDeleteTimeLimit(long editDeleteTimeLimit) {
        this.editDeleteTimeLimit = editDeleteTimeLimit;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public PortalRoleDTO getPortalRoleDTO() {
        return portalRoleDTO;
    }

    public void setPortalRoleDTO(PortalRoleDTO portalRoleDTO) {
        this.portalRoleDTO = portalRoleDTO;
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

    public Date getInsertTime() {
        return insertTime;
    }

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }

    public Integer getTodayLoginTimes() {
        return todayLoginTimes;
    }

    public void setTodayLoginTimes(Integer todayLoginTimes) {
        this.todayLoginTimes = todayLoginTimes;
    }

    public Integer getLoginTimes() {
        return loginTimes;
    }

    public void setLoginTimes(Integer loginTimes) {
        this.loginTimes = loginTimes;
    }
}
