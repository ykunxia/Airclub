package com.airclub.generate.util;

import org.apache.commons.lang3.StringUtils;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/7/28 23:01
 * Description:自动生成mybatis.xml
 ***/

public class GenerateMybatisXml {

//    private String url = "jdbc:mysql://localhost:3306/jdz";
//    private String username = "root";
//    private String password = "root";
//    private String driverClass = "com.mysql.jdbc.Driver";
//    private DatabaseMetaData dbMetaData = null;
//    private String packageNameMybatisDao = "com.csair.test.mybatisRepository";
//    //	private String path = "C:\\Users\\ppt\\Desktop\\test\\";
//    private String path = "/Users/liminzhi/IdeaProjects/template-project/airclub-mapper/src/main/resources/mybatis/mapper";


    private String url = null;
    private String username = null;
    private String password = null;
    private String driverClass = null;
    private String mapperPackageName = null;
    private String doPackageName = null;
    private String path = null;
    private DatabaseMetaData dbMetaData = null;

    public GenerateMybatisXml(String url, String username, String password, String driverClass, String mapperPackageName, String doPackageName, String generateFilePath) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.driverClass = driverClass;
        this.mapperPackageName = mapperPackageName;
        this.doPackageName = doPackageName;
        this.path = generateFilePath;
        if (StringUtils.isNotEmpty(this.mapperPackageName)) {
            this.mapperPackageName = this.mapperPackageName.replaceAll(";", "");
        }
        if (StringUtils.isNotEmpty(this.doPackageName)) {
            this.doPackageName = this.doPackageName.replaceAll(";", "");
        }
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public GenerateMybatisXml() {
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @param tableName
     * @Description: 获取表对应的所有列
     * @author: ppt
     * @date: 2015-3-16 上午10:13:17
     * @return: void
     */
    public void generateMapperXMLFile(String tableName) {
        try {
            ResultSet resultSetColumn = dbMetaData.getColumns(null, null,
                    tableName, null);
            String tableJavaObj = getFormatString(tableName, true);//表名
            String fileName = tableJavaObj + "Mapper";//文件名
            String thisFileName = tableJavaObj + "Mapper";//接口地址
            StringBuffer header = new StringBuffer(
                    "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
            header.append("<!DOCTYPE mapper PUBLIC \"-//mybatis.org//DTD Mapper 3.0//EN\" \n\t\t\"http://mybatis.org/dtd/mybatis-3-mapper.dtd\">\n");
            header.append("<mapper namespace=\"");
            header.append(mapperPackageName + "." + thisFileName);
            header.append("\">\n\n");
            StringBuffer footer = new StringBuffer("\n</mapper>");
            StringBuffer add = new StringBuffer();
            String entityDO = tableJavaObj.concat("DO");
            add.append("\t<parameterMap id=\"" + entityDO + "\" type=\""+ doPackageName + "." + entityDO +"\"/>\n\n");
            //增加数据
            add.append("\t<insert id=\"add\" parameterType=\"" + doPackageName + "." + entityDO + "\">\n");
            String insert = "\t\tinsert into " + tableName + "(";
            String insertColumn = "";
            String insertValues = "";

            // 判断重复
            StringBuffer checkRepeat = new StringBuffer();
            checkRepeat.append("\t<select id=\"checkRepeat\" resultType=\"int\" parameterType=\"" + doPackageName + "." + entityDO + "\">\n");
            checkRepeat.append("\t\tselect count(1)\n");
            checkRepeat.append("\t\tfrom " + tableName + "\n");
            checkRepeat.append("\t\twhere 1 = 3 or (\n");

            //删除数据
            StringBuffer delete = new StringBuffer();
            delete.append("\t<delete id=\"delEntity\" parameterType=\"java.lang.Long\">\n");
            delete.append("\t\tdelete from " + tableName);

            //更新数据
            StringBuffer update = new StringBuffer();
            StringBuffer updateColumn = new StringBuffer();
            update.append("\t<update id=\"update\" parameterType=\"" + doPackageName + "." + entityDO + "\">\n");
            update.append("\t\tupdate " + tableName + " set GMT_MODIFIED = NOW(), VERSION = VERSION + 1\n");

            //查找单条数据
            StringBuffer findEntity = new StringBuffer();
            findEntity.append("\t<select id=\"findEntity\" parameterType=\"" + doPackageName + "." + entityDO + "\" resultType=\"" + doPackageName + "." + entityDO + "\">\n");
            String selectContent = "\t\tselect\n";

            // 查询总条数
            StringBuffer findCount = new StringBuffer();
            findCount.append("\t<select id=\"findCount\" resultType=\"int\" parameterType=\"java.util.Map\">\n");
            findCount.append("\t\tselect count(1)\n");
            findCount.append("\t\tfrom " + tableName + "\n");

            //查找数据list
            StringBuffer findEntityList = new StringBuffer();

            findEntityList.append("\t<select id=\"find" + tableJavaObj + "List\" parameterType=\"java.util.Map\" resultType=\"" + doPackageName + "." + entityDO + "\">\n");
            String oldIdColumn = "ID";
            String varIdColumn = "id";
            Boolean isFirstBL = Boolean.TRUE;
            Boolean isFirstQueryColumnBL = Boolean.TRUE;
            // 精确查询-判断是否重复
            StringBuffer queryPreciseCondition = new StringBuffer();
            // 精确查询-判断是否重复
            StringBuffer queryFuzzyCondition = new StringBuffer();


            int index  = 0;
            while (resultSetColumn.next()) {
                String columnName = resultSetColumn.getString("COLUMN_NAME");
                String columnType = resultSetColumn.getString("TYPE_NAME");
                String COLUMN_TYPE = getColumnType(columnType);
                insertColumn += (isFirstBL ? (columnName + ",") : (" " + columnName + ","));
                String oldColumnName = columnName;
                columnName = this.getFormatString(columnName, false);
                //增加数据
                if (oldColumnName.endsWith("_ID") && "ID".equalsIgnoreCase(oldIdColumn)) {
                    oldIdColumn = oldColumnName;
                    varIdColumn = columnName;
                }
                if ("ID".equals(columnName.toUpperCase())) {
                    continue;
                }
                if ("gmtCreated".equalsIgnoreCase(columnName)) {
                    insertValues += "#{" + columnName + "},";
                }
                else if ("gmtModified".equalsIgnoreCase(columnName)) {
                    insertValues += " NULL,";
                }
                else if ("version".equalsIgnoreCase(columnName)) {
                    insertValues += " 0,";
                }
                else if (isFirstBL) {
                    insertValues += "#{" + columnName + "},";
                }
                else {
                    insertValues += " #{" + columnName + "},";
                }
                //删除数据


                // 更新、查询条件，主键、创建时间、修改
                if (index > 0 && !"GMT_CREATED".equalsIgnoreCase(oldColumnName)
                        && !"GMT_MODIFIED".equalsIgnoreCase(oldColumnName)
                        && !"VERSION".equalsIgnoreCase(oldColumnName)) {
                    if (isFirstQueryColumnBL) {
                        queryPreciseCondition.append("\t\t\t" + oldColumnName + " = #{" + columnName + "} \n");
                        if (columnTypeIsDigtial(COLUMN_TYPE)) {
                            queryFuzzyCondition.append("\t\t\t" + oldColumnName + " = #{" + columnName + "} \n");
                        }
                        else {
                            queryFuzzyCondition.append("\t\t\tupper(" + oldColumnName + ") like concat(concat('%', upper(#{" + columnName + "})),'%')\n");
                        }
                    }
                    else {
                        queryPreciseCondition.append("\t\t\t<if test=\"" + columnName + " != null\">\n");
                        queryPreciseCondition.append("\t\t\t\tand " + oldColumnName + " = #{" + columnName + "} \n");
                        queryPreciseCondition.append("\t\t\t</if>\n");

                        queryFuzzyCondition.append("\t\t\t<if test=\"" + columnName + " != null\">\n");
                        if (oldColumnName.endsWith("_ID")) {
                            queryFuzzyCondition.append("\t\t\t\tand " + oldColumnName + " = #{" + columnName + "}\n");
                        }
                        else {
                            queryFuzzyCondition.append("\t\t\t\tand upper(" + oldColumnName + ") like concat(concat('%', upper(#{" + columnName + "})),'%')\n");
                        }
                        queryFuzzyCondition.append("\t\t\t</if>\n");
                    }
                    updateColumn.append("\t\t<if test=\"" + columnName + " != null\">\n");
                    updateColumn.append("\t\t\t, " + oldColumnName + " = #{" + columnName + "} \n");
                    updateColumn.append("\t\t</if>\n");
                    isFirstQueryColumnBL = false;
                }

                //查找数据
                selectContent += "\t\t" + oldColumnName + " AS " + columnName + ",\n";
                isFirstBL = false;
                index ++;

            }

            String queryConditionString = queryPreciseCondition.toString();
            queryConditionString = queryConditionString.substring(0, queryConditionString.length() - 1);
            queryPreciseCondition = new StringBuffer(queryConditionString);

            queryConditionString = queryFuzzyCondition.toString();
            queryConditionString = queryConditionString.substring(0, queryConditionString.length() - 1);
            queryFuzzyCondition = new StringBuffer(queryConditionString);


            delete.append(" where 1 = 3 or " + oldIdColumn + " = #{" + varIdColumn + "}\n");
            delete.append("\t</delete>\n\n");
            selectContent = selectContent.substring(0, selectContent.length() - 2);
            selectContent += "\n\t\tfrom " + tableName + "\n";

            update.append(updateColumn);
            update.append("\t\twhere 1=3 or " + oldIdColumn + " = #{" + varIdColumn + "}\n");
            update.append("\t</update>\n\n");

            checkRepeat.append(queryPreciseCondition);
            checkRepeat.append("\n");
            checkRepeat.append("\t\t\t<if test=\"gmtCreated != null\">\n");
            checkRepeat.append("\t\t\t\tand GMT_CREATED > #{gmtCreated} \n");
            checkRepeat.append("\t\t\t</if>\n");
            checkRepeat.append("\n\t\t)\n");
            checkRepeat.append("\t</select>\n\n");

            findEntity.append(selectContent);
            findEntity.append("\t\twhere 1 = 3 or " + oldIdColumn + " = #{" + varIdColumn + "}\n");
            findEntity.append("\t</select>\n\n");

            findCount.append("\t\t<where>\n");
            findCount.append("\t\t\t1 = 3 or (\n");
            findCount.append(queryPreciseCondition);
            findCount.append("\n\t\t\t)\n");
            findCount.append("\t\t</where>\n");
            findCount.append("\t</select>\n\n");

            findEntityList.append(selectContent);
            findEntityList.append("\t\t<where>\n");
            findEntityList.append("\t\t\t1 = 3 or (\n");
            findEntityList.append(queryPreciseCondition);
            findEntityList.append("\n\t\t\t)\n");
            findEntityList.append("\t\t</where>\n");
            findEntityList.append("\t\torder by " + oldIdColumn +" desc\n");
            findEntityList.append("\t\t<!--分页-->\n");
            findEntityList.append("\t\t<if test=\"pageSize != null and offset != null \">\n");
            findEntityList.append("\t\t\tlimit ${pageSize} offset ${offset}\n");
            findEntityList.append("\t\t</if>\n");
            findEntityList.append("\t</select>\n");


            insertColumn = insertColumn.substring(0, insertColumn.length() - 1);
            insertValues = insertValues.substring(0, insertValues.length() - 1);
            String statement = insert + insertColumn + ") \n\t\tvalues(" + insertValues + ")\n";
            add.append(statement);
            add.append("\t</insert>\n\n");
            header.append(add);
            header.append(checkRepeat);
            header.append(delete);
            header.append(update);
            header.append(findEntity);
            header.append(findCount);
            header.append(findEntityList);
            header.append(footer);
            this.outputToFile(fileName + ".xml", header.toString());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean columnTypeIsDigtial(String columnObjType) {
        boolean isDigital = false;
        switch (columnObjType) {
            case "Long":
                isDigital = true;
                break;
            case "Integer":
                isDigital = true;
                break;
            case "INT":
                isDigital = true;
                break;
            default:
                isDigital = false;
                break;
        }
        return isDigital;
    }

    /**
     * 数据库类型转为java类型
     *
     * @param column
     * @return
     */
    private String getColumnType(String column) {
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


    /**
     * @Description: 获取所以的表
     * @author: ppt
     * @date: 2015-3-16 上午10:12:57
     * @return: void
     */
    public List<String> getAllTableList() {
        List<String> tableList = new ArrayList<String>();
        try {
            String[] types = {"TABLE"};
            ResultSet rs = dbMetaData.getTables(null, null, "%", types);
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");  //表名
                tableList.add(tableName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tableList;
    }

    /**
     * 处理字符串，去掉下划线“_”，并且把下划线的下一个字符变大写，flag为true，表示首字母要大写
     *
     * @param name
     * @param flag
     * @return
     */
    private String getFormatString(String name, boolean flag) {
        name = name.toLowerCase();
        String[] nameTemp = name.split("_");
        StringBuffer buffer = new StringBuffer();
        for (String str : nameTemp) {
            String head = str.substring(0, 1).toUpperCase();
            String tail = str.substring(1);
            buffer.append(head + tail);
        }
        StringBuffer result = null;
        if (!flag) {
            result = new StringBuffer();
            String head = buffer.substring(0, 1).toLowerCase();
            String tail = buffer.substring(1);
            result.append(head + tail);
            return result.toString();
        }
        return buffer.toString();
    }

    /**
     * 把String内容写到文件
     *
     * @param fileName
     * @param content
     */
    private void outputToFile(String fileName, String content) {
        OutputStream os = null;
        try {
            os = new FileOutputStream(path + fileName);
            System.out.println("MapperXML文件生成：" + path + fileName);
        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        }
        byte[] b = content.getBytes();
        try {
            os.write(b);
            os.flush();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                os.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


//    public static void main(String[] agrs) {
//        GenerateMybatisXml aa = new GenerateMybatisXml();
//        List<String> tableList = aa.getAllTableList();
//        for (String tableName : tableList) {
//            aa.generateMapperXMLFile(tableName);
//        }
//    }


}
