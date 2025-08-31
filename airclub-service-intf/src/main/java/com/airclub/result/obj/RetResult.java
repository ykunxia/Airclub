//package com.airclub.result.obj;
//
//import com.airclub.result.enums.RetCode;
//
//import java.util.Date;
//
///**
// * @Description: 返回对象实体
// * @author
// * @date 2018/4/19 09:43
// */
//public class RetResult<T> {
//
//    private boolean status;
//
//    public int code;
//
//    private String message;
//
//    private T data;
//
//    /***
//     * 客户端
//     */
//    private String client;
//
//    /***
//     * 服务端
//     */
//    private String server;
//
//    /***
//     * 接口响应时长
//     */
//    private String duration;
//
//    /***
//     * 请求返回的时间
//     */
//    private Date time;
//
//    /**
//     * 会话SessionId
//     */
//    private String sessionId;
//
//    public boolean isStatus() {
//        return status;
//    }
//
//    public void setStatus(boolean status) {
//        this.status = status;
//    }
//
//    public String getSessionId() {
//        return sessionId;
//    }
//
//    public void setSessionId(String sessionId) {
//        this.sessionId = sessionId;
//    }
//
//    public String getDuration() {
//        return duration;
//    }
//
//    public void setDuration(String duration) {
//        this.duration = duration;
//    }
//
//    public Date getTime() {
//        return time;
//    }
//
//    public void setTime(Date time) {
//        this.time = time;
//    }
//
//    public String getClient() {
//        return client;
//    }
//
//    public void setClient(String client) {
//        this.client = client;
//    }
//
//    public String getServer() {
//        return server;
//    }
//
//    public void setServer(String server) {
//        this.server = server;
//    }
//
//    public RetResult<T> setCode(RetCode retCode) {
//        this.code = retCode.code;
//        return this;
//    }
//
//    public int getCode() {
//        return code;
//    }
//
//    public RetResult<T> setCode(int code) {
//        this.code = code;
//        return this;
//    }
//
//    public String getMessage() {
//        return message;
//    }
//
//    public RetResult<T> setMessage(String message) {
//        this.message = message;
//        return this;
//    }
//
//    public T getData() {
//        return data;
//    }
//
//    public RetResult<T> setData(T data) {
//        this.data = data;
//        return this;
//    }
//
//}