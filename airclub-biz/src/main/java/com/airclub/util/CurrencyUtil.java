/**************************************************************************************** 
 Copyright © 2003-2103 ZTEsoft Corporation. All rights reserved. Reproduction or       <br>
 transmission in whole or in part, in any form or by any means, electronic, mechanical <br>
 or otherwise, is prohibited without the prior written consent of the copyright owner. <br>
 ****************************************************************************************/
package com.airclub.util;

import com.airclub.config.ConfigProperties;
import com.airclub.core.ret.BaseException;
import com.airclub.spring.SpringContext;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;


public final class CurrencyUtil {
    /**
     * logger
     */
    static Logger logger = LoggerFactory.getLogger(CurrencyUtil.class);

    /**
     * 系统默认千分位分隔符 <br>
     */
    private static String sysSeparator = "";

    /**
     * 四舍五入 <br>
     */
    private static final int ROUND_HALF_UP = 1;

    /**
     * 截位 <br>
     */
    private static final int ROUND_CUT = 2;

    /**
     * 智能截位 <br>
     */
    private static final int ROUND_SMART_CUT = 3;

    /**
     * 向上取整 <br>
     */
    private static final int ROUND_UP = 4;

    /***
     * 参数配置
     */
    private static ConfigProperties configProperties = SpringContext.getBean(ConfigProperties.class);

    /**
     * constructor
     */
    private CurrencyUtil() {
    }

//    public static void main(String []args) throws ParseException {
//        System.out.println("xxxxxxxxx==" + formatValue("2.38", null, null));
//        System.out.println("xxxxxxxxx==" + display2DbValue("2.38", null, null));
//        System.out.println("xxxxxxxxx==safasd:" + dbValue2Display(2380023232323f, null));
//
//        double contractAmount = 22323208f;
//        System.out.println("yyyyyyyy==" + format4Display(contractAmount, null, null));
//        System.out.println(DigitalUtils.doubleFormat(contractAmount));
//    }

    /**
     * 查询保存精度、处理精度，默认为4
     */
    public static Long qryCurrencyPrecision() {
        Long currencyPrecision = configProperties.getCurrencySavePrecision();
        if (null == currencyPrecision) {
            currencyPrecision = 4L;
        }
        return currencyPrecision;
    }

    /***
     * 查询显示精度
     */
    public static Long qryShowPrecision() {
        Long showPrecisionCache = configProperties.getCurrencyShowPrecision();
        if (null == showPrecisionCache) {
            showPrecisionCache = 2L;
        }
        return showPrecisionCache;
    }

    /***
     * 处理方式，默认是2-截位
     */
    public static Long qryTransferModel() {
        Long transferModel = configProperties.getTransferModel();
        if (null == transferModel) {
            transferModel = 2L;
        }
        return transferModel;
    }


    /**
     * Description: 数字转成金额字符串 <br>
     * @taskId <br>
     * @param value 金额数值
     * @param precision 金额精度,为null时使用系统精度
     * @param thousandsSeparator 千分位分隔符,为null时使用默认分隔符"," <br>
     * @return <br>
     */
    public static String formatValue(String value, Long precision, String thousandsSeparator) {
        Long sysPrecision = qryCurrencyPrecision();
        if (!isNumber(value)) {
            return "";
        }
        if (precision == null) {
            precision = sysPrecision;
        }
        // 根据精度保留小数位数
        NumberFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));
        String formatValue = formatShowPrecision(formatter.format(Double.parseDouble(value) / Math.pow(10, precision)),
            precision.intValue());

        return formatThousands(formatValue, thousandsSeparator);
    }

    /**
     * Description: 将数据库存储的金额(以纯整数存储的)根据系统精度转成真正的金额值 不添加千分位，用于后续计算 <br>
     * @taskId <br>
     * @param value db整数值
     * @param precision 金额精度,为null时使用系统精度
     * @return <br>
     */
    public static double dbValue2calculate(Long value, Long precision) {
        Long sysPrecision = qryCurrencyPrecision();

        if (precision == null) {
            precision = sysPrecision;
        }
        // 根据精度保留小数位数
        DecimalFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));
        // 这里先格式化，再转成double是为了展示的值和实际用于后续的值一致
        String account = formatter.format(value / Math.pow(10, precision));
        return Double.valueOf(account);
    }

    /**
     * Description: 将数据库存储的金额(以纯整数存储的)根据系统精度转成真正的金额值 不添加千分位，用于后续计算 <br>
     * @taskId <br>
     * @param value db整数值
     * @param precision 金额精度,为null时使用系统精度
     * @return <br>
     */
    public static String strValue2calculate(Long value, Long precision) {
        Long sysPrecision = qryCurrencyPrecision();

        if (precision == null) {
            precision = sysPrecision;
        }
        // 根据精度保留小数位数
        DecimalFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));
        // 这里先格式化，再转成double是为了展示的值和实际用于后续的值一致
        String account = formatter.format(value / Math.pow(10, precision));
        return account;
    }

    public static String dbValue2Display(Long value) {
        return dbValue2Display(value, null, null);
    }
    /**
     * Description: 将数据库存储的金额(以纯整数存储的)根据系统精度转成用于展示的值 添加千分位，用于展示<br>
     * @taskId <br>
     * @param value db整数值
     * @param precision 金额精度,为null时使用系统精度
     * @param thousandsSeparator 千分位分隔符,为null时使用默认分隔符"," <br>
     * @return <br>
     */
    public static String dbValue2Display(Long value, Long precision, String thousandsSeparator) {

        if (value == null) {
            value = 0L;
        }
        Long sysPrecision = qryCurrencyPrecision();

        if (precision == null) {
            precision = sysPrecision;
        }
        // 根据精度保留小数位数
        NumberFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));

        // 显示精度格式化
        String formatValue = formatShowPrecision(formatter.format(value / Math.pow(10, precision)),
            precision.intValue());

        return formatThousands(formatValue, thousandsSeparator);
    }

    /**
     * Description: 计算完成的数据(不带千分位)处理下小数位，添加千分位，用于展示<br>
     * @taskId <br>
     * @param value 金额数值
     * @param precision 金额精度,为null时使用系统精度
     * @param thousandsSeparator 千分位符
     * @return <br>
     */
    public static String format4Display(String value, Long precision, String thousandsSeparator) {
        Long sysPrecision = qryCurrencyPrecision();
        if (!isNumber(value)) {
            return "";
        }
        return format4Display(Double.parseDouble(value), sysPrecision, thousandsSeparator);
    }

    /**
     * Description: 计算完成的数据(不带千分位)处理下小数位，添加千分位，用于展示<br>
     * @taskId <br>
     * @param value 金额数值
     * @param precision 金额精度,为null时使用系统精度
     * @param thousandsSeparator 千分位符
     * @return <br>
     */
    public static String format4Display(Double value, Long precision, String thousandsSeparator) {
        Long sysPrecision = qryCurrencyPrecision();

        if (precision == null) {
            precision = sysPrecision;
        }
        NumberFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));

        // 显示精度处理
        String formatValue = formatShowPrecision(formatter.format(value), precision.intValue());

        // 添加千分位
        return formatThousands(formatValue, thousandsSeparator);
    }

    /**
     * Description: 显示精度处理<br>
     * @taskId <br>
     * @param formatValue <br>
     * @param precision <br>
     * @return <br>
     */
    private static String formatShowPrecision(String formatValue, int precision) {
        Long showPrecisionCache = qryShowPrecision();
        int showPrecision = 2;
        if (showPrecisionCache != null) {
            showPrecision = showPrecisionCache.intValue();
        }
//        logger.debug("formatShowPrecision beign, formatValue=[{}], precision=[{}]", formatValue, precision);
        if (showPrecision >= precision) {
            logger.debug("The showPrecision > precision,return formatValue=[{}]", formatValue);
            return formatValue;
        }

        Long transferModel = qryTransferModel();
        if (transferModel == null) {
            transferModel = 2L;
        }

        BigDecimal b = new BigDecimal(formatValue);

        String returnValue = formatValue;
        switch (transferModel.intValue()) {
            case ROUND_HALF_UP:
                // 四舍五入
                returnValue = b.setScale(showPrecision, BigDecimal.ROUND_HALF_UP).toString();
                break;
            case ROUND_CUT:
                // 截位
                returnValue = b.setScale(showPrecision, BigDecimal.ROUND_DOWN).toString();
                break;
            case ROUND_SMART_CUT:
                // 智能截位
                // 比如：显示精度=2；CURRENCY_PERCISION=5，智能截位的时候，小数点后要么是2位，要么是5位
                String[] numArr = formatValue.split("\\.");
                String integer = numArr[0] + ".";
                String decimal = numArr[1];
                // 去掉尾部为0
                decimal = decimal.replaceAll("0*$", "");
                formatValue = integer + decimal;
                if (decimal.length() <= showPrecision) {
                    formatValue = addExtraZero(formatValue, showPrecision - decimal.length());
                }
                else if (decimal.length() < precision) {
                    formatValue = addExtraZero(formatValue, precision - decimal.length());
                }
                returnValue = formatValue;
                break;
            case ROUND_UP:
                // 向上取整
                returnValue = b.setScale(showPrecision, BigDecimal.ROUND_UP).toString();
                break;
            default:
                logger.error("Unsupported transferModel");
                break;
        }
//        logger.debug("formatShowPrecision, formatValue={}, returnValue={}", formatValue, returnValue);
        return returnValue;
    }

    public static Long display2DbValue(String value) throws BaseException {
        return display2DbValue(value, null, null);
    }
    /**
     * Description: <br>
     * @taskId <br>
     * @param value 金额字符串
     * @param precision 金额精度
     * @param thousandsSeparator 千分位符
     * @return <br>
     * @throws ParseException <br>
     */
    public static Long display2DbValue(String value, Long precision, String thousandsSeparator) throws BaseException {
        Long sysPrecision = qryCurrencyPrecision();
        if (precision == null) {
            precision = sysPrecision;
        }
        Double dNum = parseThousands(value, thousandsSeparator);
        return Math.round(dNum * Math.pow(10, precision));
    }

    /**
     * Description: 加0 <br>
     * @taskId <br>
     * @param value
     * @param num <br>
     * @return <br>
     */
    public static String addExtraZero(String value, int num) {
        StringBuffer sb = new StringBuffer(value);
        for (int i = 0; i < num; i++) {
            sb.append("0");
        }
        return sb.toString();
    }

    /**
     * Description: 千分位格式化 <br>
     * 
     * @author zhang.liang39 <br>
     * @taskId <br>
     * @param value 原字符串
     * @param thousandsSeparator 千分位符
     * @return <br>
     */
    private static String formatThousands(String value, String thousandsSeparator) {
        if (thousandsSeparator == null) {
            thousandsSeparator = sysSeparator;
        }
        String[] numArr = value.split("\\.");
        // 整数部分
        Long longStr = Long.parseLong(numArr[0]);
        // 千分位格式化
        NumberFormat formatter = new DecimalFormat("###,###");


        String ret = formatter.format(longStr);
        if (StringUtils.isBlank(thousandsSeparator)) {
            ret = ret.replaceAll("\\,", "");
        }
        else {
            ret = ret.replaceAll("\\,", "\\" + thousandsSeparator);
        }

        if (0 == longStr && numArr[0].contains("-")) {
            ret = "-" + ret;
        }

        // 存在小数部分
        if (numArr.length > 1) {
            return ret + "." + numArr[1];
        }
        return ret;
    }

    /**
     * Description: 解析还原格式化的字符串<br>
     * @taskId <br>
     * @param value 原字符串
     * @param thousandsSeparator 千分位符
     * @return <br>
     * @throws ParseException <br>
     */
    private static Double parseThousands(String value, String thousandsSeparator) throws BaseException {
        if (thousandsSeparator == null) {
            thousandsSeparator = sysSeparator;
        }

        String[] numArr = value.split("\\.");
        // 整数部分格式字符串
        String longStr = numArr[0].replaceAll("\\\\" + thousandsSeparator, "\\,");
        // 千分位格式化
        NumberFormat formatter = new DecimalFormat("###,###");

        Long longNum = null;
        try {
            longNum = formatter.parse(longStr).longValue();
        }
        catch (ParseException parseException) {
            throw new BaseException("500", parseException.getMessage());
        }
        String ret = longNum.toString();

        if (0 == longNum && numArr[0].contains("-")) {
            ret = "-" + ret;
        }

        // 存在小数部分
        if (numArr.length > 1) {
            ret = ret + "." + numArr[1];
        }

        return Double.parseDouble(ret);
    }

    /**
     * Description: 判断字符串是否是整数或浮点数 <br>
     * @taskId <br>
     * @param value 字符串
     * @return <br>
     */
    private static boolean isNumber(String value) {
        String reg = "^[-]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$";
        // if (StringUtil.isNotEmpty(value) || !value.matches(reg)) {
        // return false;
        // }
        // return true;

        return StringUtils.isNotEmpty(value) && value.matches(reg);
    }

    /**
     * Description: <br>
     * @taskId <br>
     * @param value 金额字符串
     * @param precision 金额精度
     * @return <br>
     * @throws ParseException <br>
     */
    public static Long addPrecisionConversion(String value, Long precision) {
        logger.debug("addPrecisionConversion beign, value=[{}], precision=[{}]", value, precision);
        if (precision == null) {
            precision = qryCurrencyPrecision();
        }

        Double dNum = Double.valueOf(value);
        return Math.round(dNum * Math.pow(10, precision));
    }

    public static Long removePrecisionConversion(String value, Long precision) {
        logger.debug("removePrecisionConversion beign, value=[{}], precision=[{}]", value, precision);
        if (precision == null) {
            precision = qryCurrencyPrecision();
        }

        Double dNum = Double.valueOf(value);
        return Math.round(dNum / Math.pow(10, precision));
    }

    /**
     * 根据精度格式化金额，不处理千分位
     * @param value
     * @param precision
     * @return
     */
    public static String dbValue2Display(Long value, Long precision) {
        if (precision == null) {
            precision = qryCurrencyPrecision();
        }
        // 根据精度保留小数位数
        NumberFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));

        // 显示精度格式化
        return formatShowPrecision(formatter.format(value == null ? 0L : value / Math.pow(10, precision)),
                precision.intValue());
    }

    /**
     * 根据精度格式化金额，不处理千分位
     * @param value
     * @param precision
     * @return
     */
    public static String dbValue2Display(Float value, Long precision) {
        if (precision == null) {
            precision = qryCurrencyPrecision();
        }
        // 根据精度保留小数位数
        NumberFormat formatter = new DecimalFormat(addExtraZero("0.", precision.intValue()));
        // 显示精度格式化
        return formatShowPrecision(formatter.format(value == null ? 0L : value / Math.pow(10, precision)), precision.intValue());
    }
}
