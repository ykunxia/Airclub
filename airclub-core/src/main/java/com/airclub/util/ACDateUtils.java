package com.airclub.util;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

/***
 * AirClub
 * 时间工具类
 */
public class ACDateUtils {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    public static final String PATTERN_DATE = "yyyy-MM-dd";
    public static final String PATTERN_DATE_1 = "yyyy/MM/dd";
    public static final String PATTERN_TIME = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_TIME_DATE_FORMAT = "yyyyMMdd";
    public static final String PATTERN_DATE_YEAR_FORMAT = "yyyy";
    public static final String PATTERN_TIME_MS_FORMAT = "yyyyMMddHHmmssms";

    private static ACDateUtils dateUtils;
    // 单例模式
    public static ACDateUtils getInstance() {
        if (null == dateUtils) {
            dateUtils = new ACDateUtils();
        }
        return dateUtils;
    }
    Calendar calendar;

    /***
     * 获取当前时间
     * @return
     */
    public Date getCurrentDate() {
        calendar = Calendar.getInstance();
        return calendar.getTime();
    }
    public String getCurrentDateFormat(String format) {
        calendar = Calendar.getInstance();
        return date2String(calendar.getTime(), format);
    }

    /***
     * 计算两个时间相隔多久
     * @param date 时间一
     * @param _date 时间二
     * @param unit 间隔单位:
     *             y - 年
     *             M - 月
     *             d - 日
     *             h - 时
     *             m - 分
     *             s - 秒
     * @return
     */
    public Long dateDiff(Date date, Date _date, String unit) {
        Long dataDiffValue = 0L;
        if (null == date || null == _date || StringUtils.isEmpty(unit) || unit.contains("/")) {
            return dataDiffValue;
        }
        if (!"y/M/d/h/m/s".contains(unit)) {
            logger.info("=======传值间隔单位错误:{}", unit);
            return dataDiffValue;
        }
        Long diff;
        diff = (date.compareTo(_date) >= 0) ? (date.getTime() - _date.getTime())
                : (_date.getTime() - date.getTime());
        long nd = 1000 * 24 * 60 * 60;
        long nh = 1000 * 60 * 60;
        long nm = 1000 * 60;
        long ns = 1000;
        switch (unit) {
            case "y":
                dataDiffValue = -1l;
                break;
            case "M":
                dataDiffValue = 0l;
                break;
            case "d":
                dataDiffValue = diff / nd;
                break;
            case "h":
                dataDiffValue = diff % nd / nh;
                break;
            case "m":
                dataDiffValue = diff % nd % nh / nm;
                break;
            case "s":
                dataDiffValue = diff % nd % nh % nm / ns;
                break;
        }

        return dataDiffValue;
    }
    /**
     * 两个时间相差距离多少天多少小时多少分多少秒
     * @param startTime
     * @param endTime
     * @return String 返回值为：xx天xx小时xx分xx秒
     */
    public String getDistanceTime(long startTime, long endTime) {
        long diff;
        if (startTime < endTime) {
            diff = endTime - startTime;
        } else {
            diff = startTime - endTime;
        }
        return getDistanceTime(diff);
    }

    public String getDistanceTime(long diff) {
        String distanceTimeStr = "";
        long day = diff / (24 * 60 * 60 * 1000);
        if (day > 0) {
            distanceTimeStr += (day + "天");
        }
        long hour = (diff / (60 * 60 * 1000) - day * 24);
        if (hour > 0) {
            distanceTimeStr += (hour + "小时");
        }
        long min = ((diff / (60 * 1000)) - day * 24 * 60 - hour * 60);
        if (min > 0) {
            distanceTimeStr += (min + "分");
        }
        long sec = (diff / 1000 - day * 24 * 60 * 60 - hour * 60 * 60 - min * 60);
        if (sec > 0) {
            distanceTimeStr += (sec + "秒");
        }
        long ms = (diff - day * 24 * 60 * 60 * 1000 - hour * 60 * 60 * 1000 - min * 60 * 1000 - sec * 1000);
        distanceTimeStr += (ms + "毫秒");

        return distanceTimeStr;
    }
    /**
     * 判断选择的日期是否是本周
     * @param time
     * @return
     */
    public boolean isThisWeek(long time) {
        calendar = Calendar.getInstance();
        int currentWeek = calendar.get(Calendar.WEEK_OF_YEAR);
        calendar.setTime(new Date(time));
        int paramWeek = calendar.get(Calendar.WEEK_OF_YEAR);
        if (paramWeek == currentWeek){
            return true;
        }
        return false;
    }

    /***
     * 判断选择的日期是否是今天
     * @param time
     * @return
     */
    public boolean isToday(Date time) {
        return isThisTime(time, "yyyy-MM-dd");
    }

    /***
     * 判断选择的日期是否是本月
     * @param time
     * @return
     */
    public boolean isThisMonth(Date time) {
        return isThisTime(time, "yyyy-MM");
    }

    /***
     * 时间匹配
     * @param date
     * @param pattern
     * @return
     */
    private boolean isThisTime(Date date, String pattern) {
        if (null == date) {
            return false;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        //参数时间
        String param = sdf.format(date);
        //当前时间
        String now = sdf.format(new Date());
        if (param.equals(now)) {
            return true;
        }
        return false;
    }

    /**
     * 获取当天开始时间
     * @return
     */
    public Date getDayBegin() {
        calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * 获取当天结束时间
     * @return
     */
    public Date getDayEnd() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        return cal.getTime();
    }

    /**
     * 获取昨天开始时间
     * @return
     */
    public Date getBeginDayOfYesterday() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getDayBegin());
        cal.add(Calendar.DAY_OF_MONTH, -1);
        return cal.getTime();
    }

    /**
     * 获取昨天结束时间
     * @return
     */
    public Date getEndDayOfYesterday() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getDayEnd());
        cal.add(Calendar.DAY_OF_MONTH, -1);
        return cal.getTime();
    }

    /**
     * 获取明天开始时间
     * @return
     */
    public Date getBeginDayOfTomorrow() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getDayBegin());
        cal.add(Calendar.DAY_OF_MONTH, 1);
        return cal.getTime();
    }

    /**
     * 获取明天结束时间
     * @return
     */
    public Date getEndDayOfTomorrow() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(getDayEnd());
        cal.add(Calendar.DAY_OF_MONTH, 1);
        return cal.getTime();
    }

    /**
     * 获取某个日期的开始时间
     * @param d
     * @return
     */
    public Timestamp getDayStartTime(Date d) {
        calendar = Calendar.getInstance();
        if (null != d) {
            calendar.setTime(d);
        }
        calendar.set(calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH), 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return new Timestamp(calendar.getTimeInMillis());
    }

    /**
     * 获取某个日期的结束时间
     * @param d
     * @return
     */
    public Timestamp getDayEndTime(Date d) {
        calendar = Calendar.getInstance();
        if (null != d) {
            calendar.setTime(d);
        }
        calendar.set(calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH), 23, 59, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return new Timestamp(calendar.getTimeInMillis());
    }

    /**
     * 获取本周的开始时间
     * @return
     */
    @SuppressWarnings("unused")
    public Date getBeginDayOfWeek() {
        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        if (dayOfWeek == 1) {
            dayOfWeek += 7;
        }
        cal.add(Calendar.DATE, 2 - dayOfWeek);
        return getDayStartTime(cal.getTime());
    }



    /**
     * 获取今年是哪一年
     * @return
     */
    public Integer getNowYear() {
        Date date = new Date();
        GregorianCalendar gc = (GregorianCalendar) Calendar.getInstance();
        gc.setTime(date);
        return Integer.valueOf(gc.get(1));
    }

    /***
     * 获取当前是哪一个季度
     * @return
     */
    public int getNowQuarter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        String yearMonth = simpleDateFormat.format(new Date());
        String month = yearMonth.substring(5, 7);
        int intMonth = Integer.parseInt(month);
        int quarter = intMonth % 3 == 0 ? intMonth/3 : intMonth/3+1;
        return quarter;
    }


    /**
     * 获取本月是哪一个月
     * @return
     */
    public int getNowMonth() {
        Date date = new Date();
        GregorianCalendar gc = (GregorianCalendar) Calendar.getInstance();
        gc.setTime(date);
        return gc.get(2) + 1;
    }


    /**
     * 获取本月的开始时间
     * @return
     */
    public Date getBeginDayOfMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(getNowYear(), getNowMonth() - 1, 1);
        return getDayStartTime(calendar.getTime());
    }


    /**
     * 获取本月的结束时间
     * @return
     */
    public Date getEndDayOfMonth() {
        calendar = Calendar.getInstance();
        calendar.set(getNowYear(), getNowMonth() - 1, 1);
        int day = calendar.getActualMaximum(5);
        calendar.set(getNowYear(), getNowMonth() - 1, day);
        return getDayEndTime(calendar.getTime());
    }


    /**
     * 获取上月的开始时间
     * @return
     */
    public Date getBeginDayOfLastMonth() {
        calendar = Calendar.getInstance();
        calendar.set(getNowYear(), getNowMonth() - 2, 1);
        return getDayStartTime(calendar.getTime());
    }


    /**
     * 获取上月的结束时间
     * @return
     */
    public Date getEndDayOfLastMonth() {
        calendar = Calendar.getInstance();
        calendar.set(getNowYear(), getNowMonth() - 2, 1);
        int day = calendar.getActualMaximum(5);
        calendar.set(getNowYear(), getNowMonth() - 2, day);
        return getDayEndTime(calendar.getTime());
    }

    /**
     * 获取本年的开始时间
     * @return
     */
    public Date getBeginDayOfYear() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, getNowYear());
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DATE, 1);
        return getDayStartTime(cal.getTime());
    }

    /**
     * 两个日期相减得到的天数
     *
     * @param beginDate
     * @param endDate
     * @return
     */
    public int getDiffDays(Date beginDate, Date endDate) {
        if (beginDate == null || endDate == null) {
            throw new IllegalArgumentException("getDiffDays param is null!");
        }
        long diff = (endDate.getTime() - beginDate.getTime()) / (1000 * 60 * 60 * 24);
        int days = Integer.parseInt(String.valueOf(diff));
        return days;
    }

    /**
     * 返回某个日期后几个月的日期
     * @param date
     * @param i
     * @return
     */
    public Date getNextMonth(Date date, int i) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(date);
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) + i);
        return cal.getTime();
    }

    /**
     * 返回某个日期前几个月的日期
     * @param date
     * @param i
     * @return
     */
    public Date getFrontMonth(Date date, int i) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(date);
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) - i);
        return cal.getTime();
    }

    /**
     * 返回某个日期后几天的日期
     * @param date
     * @param i
     * @return
     */
    public Date getNextDay(Date date, int i) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(date);
        cal.set(Calendar.DATE, cal.get(Calendar.DATE) + i);
        return cal.getTime();
    }

    /**
     * 返回某个日期前几天的日期
     * @param date
     * @param i
     * @return
     */
    public Date getFrontDay(Date date, int i) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(date);
        cal.set(Calendar.DATE, cal.get(Calendar.DATE) - i);
        return cal.getTime();
    }

    /***
     * 当前时间后N秒时间
     * @param second
     * @return
     */
    public Date getNextSecond(int second) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(getCurrentDate());
        cal.set(Calendar.SECOND, cal.get(Calendar.SECOND) + second);
        return cal.getTime();
    }

    /***
     * 当前时间后N分钟时间
     * @param minutes
     * @return
     */
    public Date getNextMinutes(int minutes) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(getCurrentDate());
        cal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE) + minutes);
        return cal.getTime();
    }

    /***
     * 指定时间后N分钟时间
     * @param time
     * @param minutes
     * @return
     */
    public Date getNextMinutes(Date time, int minutes) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(time);
        cal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE) + minutes);
        return cal.getTime();
    }
    /***
     * 当前时间前N秒时间
     * @param second
     * @return
     */
    public Date getFrontSecond(int second) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(getCurrentDate());
        cal.set(Calendar.SECOND, cal.get(Calendar.SECOND) - second);
        return cal.getTime();
    }

    /**
     * 获取某年某月按天切片日期集合（某个月间隔多少天的日期集合）
     * @param beginYear
     * @param beginMonth
     * @param k
     * @return
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List getTimeList(int beginYear, int beginMonth, int k) {
        List list = new ArrayList();
        Calendar begincal = new GregorianCalendar(beginYear, beginMonth, 1);
        int max = begincal.getActualMaximum(Calendar.DATE);
        for (int i = 1; i < max; i = i + k) {
            list.add(begincal.getTime());
            begincal.add(Calendar.DATE, k);
        }
        begincal = new GregorianCalendar(beginYear, beginMonth, max);
        list.add(begincal.getTime());
        return list;
    }


    /**
     * 获取某年某月到某年某月按天的切片日期集合（间隔天数的集合）
     * @param beginYear
     * @param beginMonth
     * @param endYear
     * @param endMonth
     * @param k
     * @return
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List getTimeList(int beginYear, int beginMonth, int endYear, int endMonth, int k) {
        List list = new ArrayList();
        if (beginYear == endYear) {
            for (int j = beginMonth; j <= endMonth; j++) {
                list.add(getTimeList(beginYear, j, k));
            }
        }
        else {
            for (int j = beginMonth; j < 12; j++) {
                list.add(getTimeList(beginYear, j, k));
            }
            for (int i = beginYear + 1; i < endYear; i++) {
                for (int j = 0; j < 12; j++) {
                    list.add(getTimeList(i, j, k));
                }
            }
            for (int j = 0; j <= endMonth; j++) {
                list.add(getTimeList(endYear, j, k));
            }
        }
        return list;
    }


    /**
     * date类型进行格式化输入
     * @param date
     * @return
     */
    public String date2String(Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String dateString = formatter.format(date);
        return dateString;
    }

    /****
     * 生成指定日期以指定格式返回
     * @param date
     * @param format
     * @return
     */
    public String date2String(Date date, String format) {
        String dateString = "";
        if (null == date) {
            return dateString;
        }
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(format);
            dateString = formatter.format(date);
        }
        catch (Exception ex) {
            logger.warn("==dateFormat({},{})", date2String(date), format);
            logger.warn("==dateFormat exception:[{}]", ex.getMessage());
        }
        return dateString;
    }


    /****
     * 字符串转日期，常用格式
     * @param str
     * @return
     * @throws ParseException
     */
    public Date string2Date(String str) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = formatter.parse(str);
        return date;
    }

    /***
     * 字符串转日期，可指定格式
     * @param str
     * @param format
     * @return
     * @throws ParseException
     */
    public Date string2Date(String str, String format) {
        Date date = null;
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(format);
            date = formatter.parse(str);
        }
        catch (ParseException ex) {
            logger.error("=====str:{}, format:{}", str, format);
            logger.error("=====ParseException:", ex);
        }
        return date;
    }

    /**
     * 判断当前日期是否在[startDate, endDate]区间
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return
     * @author
     */
    public boolean isEffectiveDate(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return false;
        }
        long currentTime = new Date().getTime();
        if (currentTime >= startDate.getTime() && currentTime <= endDate.getTime()) {
            return true;
        }
        return false;
    }

    /***
     * 获取指定年份的第一天
     * @param year
     * @return
     */
    public static Date getStartDayOfYear(int year) {
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.DAY_OF_YEAR, cal.getActualMinimum(Calendar.DAY_OF_YEAR));
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份的最后一天
     * @param year
     * @return
     */
    public static Date getLastDayOfYear(int year) {
        // 根据月获取开始时间
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
//        cal.set(Calendar.MONTH, 11);
        cal.set(Calendar.DAY_OF_YEAR, cal.getActualMaximum(Calendar.DAY_OF_YEAR));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份指定季度的第一天
     * @param year
     * @param quarter
     * @return
     */
    public static Date getStartDayOfQuarter(int year, int quarter) {
        int startMonth = (quarter - 1) * 3;
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, startMonth);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份指定季度的最后一天
     * @param year
     * @param quarter
     * @return
     */
    public static Date getLastDayOfQuarter(int year, int quarter) {
        int lastMonth = quarter * 3 - 1;
        // 根据月获取开始时间
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, lastMonth);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份指定月的第一天
     * @param year
     * @param month
     * @return
     */
    public static Date getStartDayOfMonth(int year, int month) {
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份指定月的最后一天
     * @param year
     * @param month
     * @return
     */
    public static Date getLastDayOfMonth(int year, int month) {
        // 根据月获取开始时间
        // 根据月获取开始时间
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month -1);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    private static Calendar getYearWeekCalendar(int year, int week) {
        Calendar c = new GregorianCalendar();
        c.set(Calendar.YEAR, year);
        c.set(Calendar.MONTH, Calendar.JANUARY);
        c.set(Calendar.DATE, 1);
        Calendar cal = (GregorianCalendar) c.clone();
        cal.add(Calendar.DATE, week * 7);
        return cal;
    }

    /***
     * 获取指定年份指定周的第一天
     * @param year
     * @param week
     * @return
     */
    public static Date getStartDayOfWeek(int year, int week) {
        Calendar cal = getYearWeekCalendar(year, week);
        return getFirstDayOfWeek(cal.getTime());
    }

    // 获取当前时间所在周的开始日期
    private static Date getFirstDayOfWeek(Date date) {
        Calendar cal = new GregorianCalendar();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek()); // Monday
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /***
     * 获取指定年份指定周的最后一天
     * @param year
     * @param week
     * @return
     */
    public static Date getLastDayOfWeek(int year, int week) {
        Calendar cal = getYearWeekCalendar(year, week);
        return getLastDayOfWeek(cal.getTime());
    }

    // 获取当前时间所在周的结束日期
    private static Date getLastDayOfWeek(Date date) {
        Calendar cal = new GregorianCalendar();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek() + 6); // Sunday
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
}
