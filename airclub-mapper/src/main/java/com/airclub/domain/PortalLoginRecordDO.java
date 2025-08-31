package com.airclub.domain;

import com.airclub.util.DigitalUtils;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Table(name = "portal_login_record")
public class PortalLoginRecordDO {

    @Id
    private Long recordId;

    private Date gmtCreate;

    private Long userId;

    private String clientIp;

    private String clientType;

    private String serverIp;

    /***
     * 设备唯一标识
     */
    private String deviceId;

    /***
     * 终端搭载的系统名称
     */
    private String systemName;

    /***
     * 终端搭载的系统版本
     */
    private String systemVersion;

    @Transient
    private String userCode;

    @Transient
    private String userPwd;

    @Transient
    private double testDouble;
    /**
     * 租户简称
     */
    @Transient
    private String tenantAbbreviation;


    /***
     * 租户Logo
     */
    @Transient
    private String tenantLogo;

    /***
     * 租户登录页面背景颜色RBG值
     */
    @Transient
    private String tenantLoginBackground;

    /***
     * 租户使用样式主题
     */
    @Transient
    private String tenantStyleTitle;

    public String getTenantLogo() {
        return tenantLogo;
    }

    public void setTenantLogo(String tenantLogo) {
        this.tenantLogo = tenantLogo;
    }

    public String getTenantLoginBackground() {
        return tenantLoginBackground;
    }

    public void setTenantLoginBackground(String tenantLoginBackground) {
        this.tenantLoginBackground = tenantLoginBackground;
    }

    public String getTenantStyleTitle() {
        return tenantStyleTitle;
    }

    public void setTenantStyleTitle(String tenantStyleTitle) {
        this.tenantStyleTitle = tenantStyleTitle;
    }

    public String getTenantAbbreviation() {
        return tenantAbbreviation;
    }

    public void setTenantAbbreviation(String tenantAbbreviation) {
        this.tenantAbbreviation = tenantAbbreviation;
    }

    public double getTestDouble() {
        testDouble = DigitalUtils.round(testDouble, DigitalUtils.newScale0);
        return testDouble;
    }

    public void setTestDouble(double testDouble) {
        this.testDouble = testDouble;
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

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public String getSystemVersion() {
        return systemVersion;
    }

    public void setSystemVersion(String systemVersion) {
        this.systemVersion = systemVersion;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Date getGmtCreate() {
        return gmtCreate;
    }

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getServerIp() {
        return serverIp;
    }

    public void setServerIp(String serverIp) {
        this.serverIp = serverIp;
    }
}
