package com.airclub.domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "sy_point_exchange_config")
public class SyPointExchangeConfigDO {
    /**
     * 积分兑换配置标识
     */
    @Id
    private Long exchangeConfigId;
    /**
     * 商品名称
     */
    private String exchangeGoodsName;
    /**
     * 商品图片
     */
    private String exchangeGoodsImage;
    /**
     * 需要的兑换积分
     */
    private Long exchangePointValue;
    /**
     * 排序(升序)
     */
    private Float exchangeGoodsSort;
    /**
     * 收款点状态
     * 0AA-有效
     * 0XX-失效
     */
    private String exchangeConfigState;
    /**
     * 租户标识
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

    public Long getExchangeConfigId() {
        return exchangeConfigId;
    }

    public void setExchangeConfigId(Long exchangeConfigId) {
        this.exchangeConfigId = exchangeConfigId;
    }

    public String getExchangeGoodsName() {
        return exchangeGoodsName;
    }

    public void setExchangeGoodsName(String exchangeGoodsName) {
        this.exchangeGoodsName = exchangeGoodsName;
    }

    public String getExchangeGoodsImage() {
        return exchangeGoodsImage;
    }

    public void setExchangeGoodsImage(String exchangeGoodsImage) {
        this.exchangeGoodsImage = exchangeGoodsImage;
    }

    public Long getExchangePointValue() {
        return exchangePointValue;
    }

    public void setExchangePointValue(Long exchangePointValue) {
        this.exchangePointValue = exchangePointValue;
    }

    public Float getExchangeGoodsSort() {
        return exchangeGoodsSort;
    }

    public void setExchangeGoodsSort(Float exchangeGoodsSort) {
        this.exchangeGoodsSort = exchangeGoodsSort;
    }

    public String getExchangeConfigState() {
        return exchangeConfigState;
    }

    public void setExchangeConfigState(String exchangeConfigState) {
        this.exchangeConfigState = exchangeConfigState;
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
}
