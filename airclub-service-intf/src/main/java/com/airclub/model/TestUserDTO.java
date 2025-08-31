package com.airclub.model;

import java.io.Serializable;

public class TestUserDTO implements Serializable {

    /**
     * serialVersionUID <br>
     */
    private static final long serialVersionUID = 6572366745875996403L;

    private Long userId;
    private String userName;
    private Integer age;
    private String email;
    private String phoneNumber;
    private Long version;

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setVersion(Long version) {
        this.version = version;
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

    public Integer getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
