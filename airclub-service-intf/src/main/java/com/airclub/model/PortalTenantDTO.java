package com.airclub.model;

import javax.persistence.Transient;
import java.io.Serializable;
import java.util.Date;

public class PortalTenantDTO implements Serializable {
	/**
	* 租户标识
	*/
	private Long tenantId;
	/**
	* 租户名称
	*/
	private String tenantName;
	/**
	 * 租户简称
	 */
	private String tenantAbbreviation;
	/**
	* 租户联系人
	*/
	private String tenantContact;
	/**
	* 租户电话
	*/
	private String tenantTel;
	/**
	* 添加时间
	*/
	private Date gmtCreated;
	/**
	* 最后一次修改的时间
	*/
	private Date gmtModified;
	/**
	* 修改次数
	*/
	private Long version;

	/***
	 * 租户Logo
	 */
	private String tenantLogo;

	/***
	 * 租户登录页面背景颜色RBG值
	 */
	private String tenantLoginBackground;

	/***
	 * 租户使用样式主题
	 */
	private String tenantStyleTitle;

	/***
	 * 扩展属性
	 * default_location_id：默认库位标识
	 * production_cycle：烧窑周期，单位:秒
	 */
	private String extAttr;

	/***
	 * 租户状态
	 */
	private String tenantState;

	/***
	 * 租户拥有者userId
	 */
	private Long userId;

	/***
	 * 登录名
	 */
	private String userCode;

	/***
	 * 密码
	 */
	private String userPwd;
	/***
	 * 是否勾选
	 */
	private String selected;

	/***
	 * 租户会员中心的编辑、删除按钮时效过期时间，单位为小时（h）
	 */
	private Long editDeleteTimeLimit;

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
	 * 密码有效时长，单位为天（d）
	 */
	private Long passwordEffectDuration;

	/***
	 * 是否支持继续出库(Y/N)
	 */
	private String continueStorageOutFlag;

	private Long operateTenantId;

	private String oldTenantTel;

	/**
	 * 调节系数
	 */
	private Long adjustFactor;
	/**
	 * 菜单类型
	 */
	private String menuTypes;
	/**
	 * 组织ID
	 * @return
	 */
	private Long orgId;

	@Transient
	private String orgName;

	public Long getPasswordEffectDuration() {
		return passwordEffectDuration;
	}

	public void setPasswordEffectDuration(Long passwordEffectDuration) {
		this.passwordEffectDuration = passwordEffectDuration;
	}

	public String getContinueStorageOutFlag() {
		return continueStorageOutFlag;
	}

	public void setContinueStorageOutFlag(String continueStorageOutFlag) {
		this.continueStorageOutFlag = continueStorageOutFlag;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public String getMenuTypes() {
		return menuTypes;
	}

	public void setMenuTypes(String menuTypes) {
		this.menuTypes = menuTypes;
	}

	public Long getAdjustFactor() {
		return adjustFactor;
	}

	public void setAdjustFactor(Long adjustFactor) {
		this.adjustFactor = adjustFactor;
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

	public Long getEditDeleteTimeLimit() {
		return editDeleteTimeLimit;
	}

	public void setEditDeleteTimeLimit(Long editDeleteTimeLimit) {
		this.editDeleteTimeLimit = editDeleteTimeLimit;
	}

	public String getTenantAbbreviation() {
		return tenantAbbreviation;
	}

	public void setTenantAbbreviation(String tenantAbbreviation) {
		this.tenantAbbreviation = tenantAbbreviation;
	}

	public String getSelected() {
		return selected;
	}

	public void setSelected(String selected) {
		this.selected = selected;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public String getOldTenantTel() {
		return oldTenantTel;
	}

	public void setOldTenantTel(String oldTenantTel) {
		this.oldTenantTel = oldTenantTel;
	}

	public Long getOperateTenantId() {
		return operateTenantId;
	}

	public void setOperateTenantId(Long operateTenantId) {
		this.operateTenantId = operateTenantId;
	}

	public String getTenantState() {
		return tenantState;
	}

	public void setTenantState(String tenantState) {
		this.tenantState = tenantState;
	}

	public String getExtAttr() {
		return extAttr;
	}

	public void setExtAttr(String extAttr) {
		this.extAttr = extAttr;
	}

	public Long getTenantId() {
		return tenantId;
	}

	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public String getTenantContact() {
		return tenantContact;
	}

	public void setTenantContact(String tenantContact) {
		this.tenantContact = tenantContact;
	}

	public String getTenantTel() {
		return tenantTel;
	}

	public void setTenantTel(String tenantTel) {
		this.tenantTel = tenantTel;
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