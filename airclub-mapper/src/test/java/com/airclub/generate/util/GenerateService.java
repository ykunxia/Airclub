package com.airclub.generate.util;
import org.apache.commons.collections.CollectionUtils;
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
 * Date:2020/7/28 22:55
 * Description:自动生成服务
 ***/

public class GenerateService {
//    private String url = "jdbc:mysql://116.62.19.255:3306/airclub_portal";
//    private String username = "test";
//    private String password = "123456";
//    private String driverClass = "com.mysql.jdbc.Driver";
//    private String packageName = "com.airclub.domain;";
//    private String packageNameDto = "com.airclub.domain";
//    private String path = "/Users/liminzhi/IdeaProjects/template-project/airclub-mapper/src/main/java/com/airclub/domain/";
//    private DatabaseMetaData dbMetaData = null;

    private String url = null;
    private String username = null;
    private String password = null;
    private String driverClass = null;
    private String packageName = null;
    private String dtoPackageName = null;
    private String path = null;
    private DatabaseMetaData dbMetaData = null;

    public GenerateService(String url, String username, String password, String driverClass, String packageName,String dtoPackageName, String generateFilePath) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.driverClass = driverClass;
        this.packageName = packageName;
        this.dtoPackageName = dtoPackageName;
        if (StringUtils.isNotEmpty(this.dtoPackageName)) {
            this.dtoPackageName = this.dtoPackageName.replaceAll(";", "");
        }
        this.path = generateFilePath;
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public GenerateService() {
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @Description: 获取所有的表
     * @author: ppt
     * @date: 2015-3-16 上午10:12:57
     * @return: void
     */
    public List<String> getAllTableList() {
        List<String> tableList = new ArrayList<String>();
        try {
            String[] types = { "TABLE" };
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
     * @param name
     * @param flag
     * @return
     */
    private String getFormatString(String name, boolean flag) {
        name = name.toLowerCase();
        String[] nameTemp = name.split("_");
        StringBuffer buffer = new StringBuffer();
        int index = 0;
        for(String str : nameTemp) {
            index += 1;
//            if (index == nameTemp.length && !"ID".equalsIgnoreCase(str) && str.length() < 3) {
//                buffer.append(str.toUpperCase());
//                continue;
//            }
            String head = str.substring(0, 1).toUpperCase();
            String tail = str.substring(1);
            buffer.append(head+tail);
        }
        StringBuffer result = null;
        if(!flag) {
            result = new StringBuffer();
            String head = buffer.substring(0, 1).toLowerCase();
            String tail = buffer.substring(1);
            result.append(head+tail);
            return result.toString();
        }
        return buffer.toString();
    }
    /**
     * 把String内容写到文件
     * @param fileName
     * @param content
     */
    private void outputToFile(String fileName, String content) {
        OutputStream os = null;
        try {
            os = new FileOutputStream(path+fileName);
            System.out.println("Service文件生成：" + path + fileName);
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

    public void getService(List<String> tableList) {
        if (CollectionUtils.isEmpty(tableList)) {
            tableList = getAllTableList();
        }

        String varEntityDO;

        String oldIdColumn = "ID";
        String varIdColumn = "id";
        String varIdColumnType = "Long";
        Boolean isFirstBL = Boolean.TRUE;
        for(String tableName : tableList) {
            try {
                ResultSet resultSetColumn = dbMetaData.getColumns(null, null,
                        tableName, null);
                while (resultSetColumn.next()) {
                    String columnName = resultSetColumn.getString("COLUMN_NAME");
                    String columnType = resultSetColumn.getString("TYPE_NAME");
                    String oldColumnName = columnName;
                    columnName = this.getFormatString(columnName, false);
                    if (oldColumnName.endsWith("_ID") && "ID".equalsIgnoreCase(oldIdColumn)) {
                        oldIdColumn = oldColumnName;
                        varIdColumn = columnName;
                        varIdColumnType = GenerateCommon.getColumnType(columnType);
                        break;
                    }
                }
            }
            catch (Exception ex) {

            }
            isFirstBL = false;
            String table = getFormatString(tableName, true);
            String entityDto = table + "DTO";
            varEntityDO = getFormatString(tableName + "_DTO", false);
            String className = table + "Service";
            StringBuffer sb = new StringBuffer();
            sb.append("package " + packageName + "\n\n");
            sb.append("import com.airclub.core.ret.BaseException;\n");
            sb.append("import com.airclub.result.obj.PageInfo;\n");
            sb.append("import " + dtoPackageName + "." + entityDto + ";\n");
            sb.append("import java.util.Map;\n\n");
            sb.append("public interface " + className + " {\n\n");
            sb.append("\t/***\n");
            sb.append("\t * 增加实体\n");
            sb.append("\t * @param " + varEntityDO + "\n");
            sb.append("\t * @return\n");
            sb.append("\t * @throws Exception\n");
            sb.append("\t */\n");
            sb.append("\t" + entityDto + " addEntity(" + entityDto + " " + varEntityDO + ") throws BaseException;\n\n");

            sb.append("\t/***\n");
            sb.append("\t * 删除实体\n");
            sb.append("\t * @param " + varIdColumn + "\n");
            sb.append("\t * @return\n");
            sb.append("\t * @throws Exception\n");
            sb.append("\t */\n");
            sb.append("\tboolean deleteEntity(" + varIdColumnType + " " + varIdColumn + ") throws BaseException;\n\n");

            sb.append("\t/***\n");
            sb.append("\t * 修改实体\n");
            sb.append("\t * @param " + varEntityDO + "\n");
            sb.append("\t * @return\n");
            sb.append("\t * @throws Exception\n");
            sb.append("\t */\n");
            sb.append("\tInteger updateEntity(" + entityDto + " " + varEntityDO + ") throws BaseException;\n\n");

            sb.append("\t/***\n");
            sb.append("\t * 查询实体\n");
            sb.append("\t * @param  " + varIdColumn + "\n");
            sb.append("\t * @return\n");
            sb.append("\t * @throws Exception\n");
            sb.append("\t */\n");
            sb.append("\t"+entityDto+" findEntity(" + varIdColumnType + " " + varIdColumn + ") throws BaseException;\n\n");

            sb.append("\t/***\n");
            sb.append("\t * 查询实体List\n");
            sb.append("\t * @param map\n");
            sb.append("\t * @return\n");
            sb.append("\t * @throws Exception\n");
            sb.append("\t */\n");
            sb.append("\tPageInfo<"+entityDto+"> findEntityList(Map map) throws BaseException;\n\n");

            sb.append("}\n");
            outputToFile(className+".java", sb.toString());
        }
    }

//    public static void main(String[] agrs) {
//        GenerateService aa = new GenerateService();
//        aa.getService();
//    }

}
