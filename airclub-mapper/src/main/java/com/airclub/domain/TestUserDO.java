package com.airclub.domain;

import java.io.Serializable;
import java.util.Date;

public class TestUserDO implements Serializable{

    private static final long serialVersionUID = 2686683015402979131L;

    private Long userId;
    private Date gmtCreate;
    private Date gmtModified;
    private String userName;
    private Long version;

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public void setGmtModified(Date gmtModified) {
        this.gmtModified = gmtModified;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Date getGmtCreate() {
        return gmtCreate;
    }

    public Date getGmtModified() {
        return gmtModified;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getVersion() {
        return version;
    }

    public String getUserName() {
        return userName;
    }
}
