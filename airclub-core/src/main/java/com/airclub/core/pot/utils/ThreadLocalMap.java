package com.airclub.core.pot.utils;

import com.airclub.common.ThreadLocalVariable;

import java.util.HashMap;
import java.util.Map;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/8/10 10:12
 * Description:Portal登录的信息
 ***/

public class ThreadLocalMap {
    private static ThreadLocal<Map<String, Object>> currentSession = new InheritableThreadLocal();
    private static ThreadLocal<Map<String, Object>> tl = new InheritableThreadLocal<Map<String, Object>>() {
        protected Map<String, Object> initialValue() {
            return new HashMap();
        }
    };

    private ThreadLocalMap() {
    }

    public static void set(String key, Object value) {
        Map<String, Object> session = (Map)currentSession.get();
        if (session != null) {
            session.put(key, value);
        }
    }

    private static void fc() {
        System.out.println(String.format("-当前线程名称: %s, fc方法内获取线程内数据为: %s",
                Thread.currentThread().getName(), tl.get()));
    }

    public static void set(Map<String, Object> mapInfo) throws Exception  {
//        System.out.println("==========当前线程-1：" + Thread.currentThread());
//        tl.set(mapInfo);
        Map userMap = new HashMap();
        userMap.put("user_id", 32);
        tl.set(userMap);
        System.out.println(String.format("当前线程名称: %s, main方法内获取线程内数据为: %s",
                Thread.currentThread().getName(), tl.get()));
        fc();
        for (int i = 0; i < 5; i++ ) {
            new Thread(() -> {
                fc();
            }).start();
            Thread.sleep(500L); //保证下面fc执行一定在上面异步代码之后执行
        }
        fc(); //继续在主线程内执行，验证上面那一步是否对主线程上下文内容造成影响
    }

    public static void remove(String key) {
        Map<String, Object> session = (Map)currentSession.get();
        if (session != null) {
            session.remove(key);
        }

    }

    public static Object get(String key) {
        Map<String, Object> session = (Map)currentSession.get();
        return session != null ? session.get(key) : null;
    }

    public static Long getLong(String key) {
        Map<String, Object> session = (Map)currentSession.get();
//        System.out.println("==========当前线程-2：" + Thread.currentThread());
        fc();
        return session != null && session.get(key) != null ? Long.parseLong(session.get(key).toString()) : null;
    }

    public static String getString(String key) {
        Map<String, Object> session = (Map)currentSession.get();
        return session != null && session.get(key) != null ? session.get(key).toString() : null;
    }

    public static Long getSpId() {
        Long spId = getLong(ThreadLocalVariable.SP_ID.name());
        return spId == null ? 0L : spId;
    }

    public static Long getLoginFail() {
        return getLong(ThreadLocalVariable.LOGIN_FAIL.name());
    }

    public static Long getUserId() {
        return getLong(ThreadLocalVariable.USER_ID.name());
    }

    public static String getLoginIp() {
        return getString(ThreadLocalVariable.LOGIN_IP.name());
    }

    public static Long getStaffId() {
        return getLong(ThreadLocalVariable.STAFF_ID.name());
    }

    public static Long getStaffJobId() {
        return getLong(ThreadLocalVariable.STAFF_JOB_ID.name());
    }

    public static Long getDefaultOrgId() {
        return getLong(ThreadLocalVariable.DEFAULT_ORG_ID.name());
    }

    public static String getDefaultOrgCode() {
        return getString(ThreadLocalVariable.DEFAULT_ORG_CODE.name());
    }

    public static String getUserCode() {
        return getString(ThreadLocalVariable.USER_CODE.name());
    }

    public static String getUserName() {
        return getString(ThreadLocalVariable.USER_NAME.name());
    }

    public static Long getOrgId() {
        return getLong(ThreadLocalVariable.ORG_ID.name());
    }

    public static String getOrgName() {
        return getString(ThreadLocalVariable.ORG_NAME.name());
    }

    public static Long getAreaId() {
        return getLong(ThreadLocalVariable.AREA_ID.name());
    }

    public static Long getJobId() {
        return getLong(ThreadLocalVariable.JOB_ID.name());
    }

    public static String getAreaName() {
        return getString(ThreadLocalVariable.AREA_NAME.name());
    }

    public static String getStaffName() {
        return getString(ThreadLocalVariable.STAFF_NAME.name());
    }

    public static String getOrgCode() {
        return getString(ThreadLocalVariable.ORG_CODE.name());
    }

    public static String getAreaCode() {
        return getString(ThreadLocalVariable.AREA_CODE.name());
    }

    public static String getJobCode() {
        return getString(ThreadLocalVariable.JOB_CODE.name());
    }

    public static String getStaffCode() {
        return getString(ThreadLocalVariable.STAFF_CODE.name());
    }

    public static Boolean isAdmin() {
        String isAdmin = getString(ThreadLocalVariable.IS_ADMIN.name());
        return "TRUE".equalsIgnoreCase(isAdmin);
    }

    public static void clear() {
        currentSession.remove();
    }
}
