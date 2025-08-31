package com.airclub.util;

import java.util.HashMap;
import java.util.Map;

public class ParamUtil {

    public static Map transStringToMap(String[] args, String pairSeparator) {
        Map<String, Object> map = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (args[i] == null || args[i].length() == 0) {
                continue;
            }
            String[] sSplit = args[i].split(pairSeparator);
            String value = args[i].substring(args[i].indexOf('=') + 1, args[i].length());
            map.put(sSplit[0], value);
        }
        return map;
    }
}
