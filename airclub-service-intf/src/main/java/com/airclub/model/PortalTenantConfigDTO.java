package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;

public class PortalTenantConfigDTO {
    /**
     * 租户标识
     */
    private Long tenantId;
    /**
     * 配置CODE
     * PAY_QR_CODE：收款二维码
     * ADMISSION_TICKET_NOTICE：准考证需知
     * ALI_PAY_QR_CODE：支付宝收款二维码
     * WECHAT_PAY_QR_CODE：微信收款二维码
     * CHARGE_DESCRIPTION：收费描述
     * APPLY_CHARGE_PERSON_WECHAT_QR_CODE：报名负责人微信二维码
     * CONTACT_WEB_URL：联系我们WEB访问网址
     */
    private String paramCode;

    /**
     * text-文本
     * image-图片
     */
    private String valueType;
    /**
     * 配置的值
     */
    private String paramValue;
    /**
     * 状态
     * 0AA-有效
     * 0XX-失效
     */
    private String paramState;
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

    @Transient
    private String paramCodeName;

    public String getValueType() {
        return valueType;
    }

    public void setValueType(String valueType) {
        this.valueType = valueType;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public String getParamCode() {
        return paramCode;
    }

    public void setParamCode(String paramCode) {
        this.paramCode = paramCode;
    }

    public String getParamValue() {
        return paramValue;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }

    public String getParamState() {
        return paramState;
    }

    public void setParamState(String paramState) {
        this.paramState = paramState;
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

    public String getParamCodeName() {
        return paramCodeName;
    }

    public void setParamCodeName(String paramCodeName) {
        this.paramCodeName = paramCodeName;
    }
}
