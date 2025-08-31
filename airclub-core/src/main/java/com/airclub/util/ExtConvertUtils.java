package com.airclub.util;

import com.alibaba.fastjson.JSON;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cglib.beans.BeanMap;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/***
 * 对象转化
 */
public final class ExtConvertUtils {
    /**
     * logger <br>
     */
    private static Logger logger = LoggerFactory.getLogger(ExtConvertUtils.class);

    private static Pattern linePattern = Pattern.compile("_(\\w)");

    private static Pattern humpPattern = Pattern.compile("[A-Z]");

    /**
     * Description: 私有构造器
     * @author luo.qi<br>
     * JAVA PMD修改
     * All methods are static. Consider using a utility class instead.
     * Alternatively, you could add a private constructor or make the class abstract to silence this warning.
     */
    private ExtConvertUtils() {

    }

    /**
     * 空对象
     */
    private static final String NULL_VALUE = "$ZTESOFT_CVT_NULL_VALUE$";
    /**
     * Description: map转dto<br>
     * @param map
     * @return <br>
     * @author XXX<br>
     * @taskId <br>
     */
    @SuppressWarnings("rawtypes")
    public static <T> T transMap2DTO(Map map, Class<T> obj)  {
        T intance = null;
        Set keyList = map.keySet();
        logger.info("keyList:[{}]", keyList);
        try {
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            intance = obj.newInstance();
            Field[] fields = obj.getDeclaredFields();
            for (Field field : fields) {

                int mod = field.getModifiers();
                if (Modifier.isStatic(mod) || Modifier.isFinal(mod)) {
                    continue;
                }
                field.setAccessible(true);
                String fieldName = field.getName();

                //Boolean类型特殊处理
                if (field.getType() == Boolean.class || field.getType() == boolean.class) {
                    if (fieldName.startsWith("is") && fieldName.length() > 0) {
                        fieldName = fieldName.substring(2, 3).toLowerCase() + fieldName.substring(3);
                    }
                }

                if (keyList.contains(fieldName)) {
                    Object napVal = map.get(fieldName);
                    if (napVal == null) {
                        continue;
                    }
                    String val = String.valueOf(napVal);
                    Object finalVal;
                    Class clz = field.getType();

                    if (NULL_VALUE.equals(val)) {
                        finalVal = null;
                    }
                    else if (clz == java.sql.Date.class) {
                        finalVal = new java.sql.Date(Long.parseLong(val));
                    }
                    else if (clz == Date.class && val.contains("-") && val.contains(":") && val.length() == 19) {
                        //格式化的时间字符串
                        finalVal = dateFormat.parse(val);
                    }
                    else if (clz == Date.class && StringUtils.isNumeric(val)) {
                        //时间戳
                        finalVal = new Date(Long.parseLong(val));
                    }
                    else if (clz == Long.class || clz == long.class) {
                        finalVal = Long.parseLong(val);
                    }
                    else if (clz == Integer.class || clz == int.class) {
                        finalVal = Integer.parseInt(val);
                    }
                    else if (clz == String.class) {
                        finalVal = val;
                    }
                    else if (clz == Boolean.class || clz == boolean.class) {
                        finalVal = Boolean.valueOf(val);
                    }
                    else {
                        finalVal = JSON.toJSONString(val);
                    }
                    field.set(intance, finalVal);
                }
            }
        }
        catch (Exception e) {
            logger.error("Fail to transMap2Dto", e);
        }

        return intance;

    }

    /**
     * Description: dto转map<br>
     *
     * @param obj
     * @return
     * @author XXX<br>
     * @taskId <br>
     */
    @SuppressWarnings("rawtypes")
    public static Map transDto2Map(Object obj) {
        Map<String, String> map = new HashMap<>();
        if (obj != null) {
            BeanMap beanMap = BeanMap.create(obj);
            for (Object key : beanMap.keySet()) {
                Object value = beanMap.get(key);
                if (value == null) {
                    continue;
                }
                map.put(String.valueOf(key), transFiled2JsonString(value));

            }
        }
        return map;
    }

    /**
     *
     * @param fieldsValues
     * @return
     */
    public static Map<String, String> tranArray2Map(Serializable... fieldsValues) {
        Map<String, String> mFieldValue = new HashMap();
        int i;
        for (i = 0; i + 1 < fieldsValues.length; i += 2) {
            mFieldValue.put(String.valueOf(fieldsValues[i]), transFiled2JsonString(fieldsValues[i + 1]));
        }
        return mFieldValue;
    }


    /**
     * 转化每个Filed为String
     * @param value
     * @return
     */
    public static String transFiled2JsonString(Object value) {

        String finalValue = null;
        if (value == null) {
            finalValue = NULL_VALUE;
        }
        else if (value instanceof Date) {
            finalValue = String.valueOf(((Date) value).getTime());
        }
        else if (value.getClass().isPrimitive()) {
            finalValue = String.valueOf(value);
        }
        else if (value instanceof String) {
            finalValue = String.valueOf(value);
        }
        else {
            finalValue = JSON.toJSONString(value);
        }

        return finalValue;
    }

    /**下划线转驼峰*/
    public static String lineToHump(String str) {
        str = str.toLowerCase();
        Matcher matcher = linePattern.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, matcher.group(1).toUpperCase());
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    /**驼峰转下划线*/
    public static String humpToLine(String str) {
        Matcher matcher = humpPattern.matcher(str);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(sb, "_" + matcher.group(0).toLowerCase());
        }
        matcher.appendTail(sb);
        return sb.toString().toUpperCase();
    }

}
