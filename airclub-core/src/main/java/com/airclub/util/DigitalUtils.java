package com.airclub.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/5/18 下午10:25
 * Description:
 ***/
public class DigitalUtils {

    public final static int newScale0 = 0;
    public final static int newScale2 = 2;

    /***
     * 四舍五入，保留指定位数小数
     * @param doubleValue
     * @param newScale
     * @return
     */
    public static Double round(Double doubleValue, int newScale) {
        if (null == doubleValue) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(doubleValue);
        return bigDecimal.setScale(newScale, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /***
     * 取有效格式，删除多余的0结尾
     * @param doubleValue
     * @return
     */
    public static String doubleFormat(double doubleValue) {
        DecimalFormat df = new DecimalFormat("0.00");
        String doubleString = df.format(doubleValue);
        while (doubleString.endsWith("0")) {
            doubleString = doubleString.substring(0, doubleString.length() - 1);
        }
        while (doubleString.endsWith(".")) {
            doubleString = doubleString.substring(0, doubleString.length() - 1);
        }
        return doubleString;
    }

    /***
     * 取有效格式，删除多余的0结尾
     * @param doubleString
     * @return
     */
    public static String doubleFormat(String doubleString) {
        while (doubleString.endsWith("0")) {
            doubleString = doubleString.substring(0, doubleString.length() - 1);
        }
        while (doubleString.endsWith(".")) {
            doubleString = doubleString.substring(0, doubleString.length() - 1);
        }
        return doubleString;
    }

    /****
     * 避免大数字导致使用了科学计数法，方法一
     * @param value
     * @return
     */
    public static String formatNum(double value) {
        String retValue = null;
        DecimalFormat df = new DecimalFormat();
        df.setMinimumFractionDigits(0);
        df.setMaximumFractionDigits(2);
        retValue = df.format(value);
        retValue = retValue.replaceAll(",", "");
        return retValue;
    }

    /***
     *
     * 避免大数字导致使用了科学计数法，方法二
     * @param value
     * @return
     */
    public static String formatDouble(double value) {
        String retValue = null;
        NumberFormat format = NumberFormat.getInstance();
        format.setMinimumFractionDigits(0);
        format.setMaximumFractionDigits(2);
        format.setGroupingUsed(false);
        retValue = format.format(value);
        retValue = retValue.replaceAll(",", "");
        return retValue;
    }

}
