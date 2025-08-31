package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

@Entity
@Table(name = "portal_tenant")
public class PortalTenantDO {
	/**
	* 租户标识
	*/
	@Id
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
	@Transient
	private String userCode;

	/***
	 * 密码
	 */
	@Transient
	private String userPwd;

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