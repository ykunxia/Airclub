package com.airclub.model;


import com.airclub.core.ret.obj.BasePageQuery;

import java.util.Date;

/***
 * 查询条件
 */
public class TestUserQueryDO extends BasePageQuery {
    /***
     * 用户标识
     */
    private Long userId;

    /***
     * 用户名称
     */
    private String userName;

    /***
     * 查询开始时间
     */
    private Date queryStartTime;

    /***
     * 查询截至时间
     */
    private Date queryEndTime;

    /***
     * 查询的表名
     */
    private String tableName;

    public Long getUserId() {
        return this.userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setQueryStartTime(Date queryStartTime) {
        this.queryStartTime = queryStartTime;
    }

    public Date getQueryStartTime() {
        return queryStartTime;
    }

    public void setQueryEndTime(Date queryEndTime) {
        this.queryEndTime = queryEndTime;
    }

    public Date getQueryEndTime() {
        return queryEndTime;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getTableName() {
        return this.tableName;
    }
}
