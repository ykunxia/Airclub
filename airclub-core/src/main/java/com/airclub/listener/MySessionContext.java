package com.airclub.listener;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/7/15 12:20
 * Description:Session管理
 ***/
public class MySessionContext {
    private static HashMap mySessionMap = new HashMap();
    public static synchronized void AddSession(HttpSession session) {
        if (session != null) {
            mySessionMap.put(session.getId(), session);
        }
    }
    public static synchronized void DelSession(HttpSession session) {
        if (session != null) {
            mySessionMap.remove(session.getId());
        }
    }
    public static synchronized Object delSession(String session_id) {
        return mySessionMap.remove(session_id);
    }
    public static synchronized HttpSession getSession(String session_id) {
        if (session_id == null)
            return null;
        return (HttpSession) mySessionMap.get(session_id);
    }
    public static synchronized Map getAllSession() {
        return mySessionMap;
    }
}
