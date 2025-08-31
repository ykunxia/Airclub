package com.airclub.generate.util;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/1/29 22:52
 * Description:
 ***/
public class GenerateCommon {
    /**
     * 数据库类型转为java类型
     *
     * @param column
     * @return
     */
    public static String getColumnType(String column) {
        String COLUMN_TYPE = null;
        if ("VARCHAR".equals(column) || "JSON".equalsIgnoreCase(column)) {
            COLUMN_TYPE = "String";
        } else if ("BIGINT".equals(column)) {
            COLUMN_TYPE = "Long";
        } else if ("DATETIME".equals(column)) {
            COLUMN_TYPE = "Date";
        } else if ("INT".equals(column) || "INT UNSIGNED".equals(column)) {
            COLUMN_TYPE = "Integer";
        } else if ("BIGINT UNSIGNED".equals(column)) {
            COLUMN_TYPE = "Long";
        } else if ("TINYINT UNSIGNED".equals(column)) {
            COLUMN_TYPE = "Short";
        } else if ("DECIMAL".equals(column) || "FLOAT".equals(column) || "DOUBLE".equals(column)) {
            COLUMN_TYPE = "Double";
        } else if ("TEXT".equals(column) || "MEDIUMTEXT".equals(column) || "LONGTEXT".equals(column)) {
            COLUMN_TYPE = "String";
        } else if ("TIMESTAMP".equals(column) || "DATE".equals(column) || "DATETIME".equals(column)) {
            COLUMN_TYPE = "Date";
        } else if ("TINYINT".equals(column)) {
            COLUMN_TYPE = "Short";
        } else if ("DECIMAL UNSIGNED".equals(column)) {
            COLUMN_TYPE = "Double";
        } else if ("SMALLINT".equals(column)) {
            COLUMN_TYPE = "Short";
        } else if ("BIT".equals(column)) {
            COLUMN_TYPE = "Short";
        } else if ("CHAR".equals(column)) {
            COLUMN_TYPE = "String";
        } else if ("VARBINARY".equals(column)) {
            COLUMN_TYPE = "byte";
        } else if ("BLOB".equals(column)) {
            COLUMN_TYPE = "byte";
        }
        return COLUMN_TYPE;
    }
}
