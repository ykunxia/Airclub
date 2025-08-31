package com.airclub.domain;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "cr_colleg_professional")
public class CrCollegProfessionalDO {
    public String getProfessionalAbbreviation() {
        return professionalAbbreviation;
    }

    public void setProfessionalAbbreviation(String professionalAbbreviation) {
        this.professionalAbbreviation = professionalAbbreviation;
    }

    /**
     *主键：专业标识
     */
    @Id
    private Long professionalId;

    /**
     *专业名称
     */
    private String professionalName;

    /**
     *专业简称
     */
    private String professionalAbbreviation;

    /**
     *专业介绍
     */
    private String professionalIntroduce;


    /**
     *排序
     */
    private Float professionalSort;

    /**
     *状态
     */
    private String professionalState;

    /**
     *租户标识
     */
    private Long tenantId;

    /**
     *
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


    public Long getProfessionalId() {
        return professionalId;
    }

    public void setProfessionalId(Long professionalId) {
        this.professionalId = professionalId;
    }

    public String getProfessionalName() {
        return professionalName;
    }

    public void setProfessionalName(String professionalName) {
        this.professionalName = professionalName;
    }

    public String getProfessionalIntroduce() {
        return professionalIntroduce;
    }

    public void setProfessionalIntroduce(String professionalIntroduce) {
        this.professionalIntroduce = professionalIntroduce;
    }

    public Float getProfessionalSort() {
        return professionalSort;
    }

    public void setProfessionalSort(Float professionalSort) {
        this.professionalSort = professionalSort;
    }

    public String getProfessionalState() {
        return professionalState;
    }

    public void setProfessionalState(String professionalState) {
        this.professionalState = professionalState;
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
