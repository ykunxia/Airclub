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
 * Date:2020/7/28 22:57
 * Description:自动生成Mybatis
 ***/

public class GenerateMybatisMapper {

//    private String url = "jdbc:mysql://localhost:3306/database";
//    private String username = "root";
//    private String password = "root";
//    private String driverClass = "com.mysql.jdbc.Driver";
//    private DatabaseMetaData dbMetaData = null;
//    private String packageName = "com.csair.test.mybatisRepository;";
//    private String packageNameDto = "com.csair.test.dto";
//    private String path = "C:\\Users\\ppt\\Desktop\\test\\";

    private String url = null;
    private String username = null;
    private String password = null;
    private String driverClass = null;
    private String packageName = null;
    private String doPackageName = null;
    private String path = null;
    private DatabaseMetaData dbMetaData = null;

    public GenerateMybatisMapper(String url, String username, String password, String driverClass, String packageName, String doPackageName, String generateFilePath) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.driverClass = driverClass;
        this.packageName = packageName;
        this.doPackageName = doPackageName;
        this.path = generateFilePath;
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

    public GenerateMybatisMapper() {
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch (Exception e) {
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
        int index = 0;
        for (String str : nameTemp) {
            index += 1;
//            if (index == nameTemp.length && !"ID".equalsIgnoreCase(str) && str.length() < 3) {
//                buffer.append(str.toUpperCase());
//                continue;
//            }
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
            System.out.println("Mapper文件生成：" + path + fileName);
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
        String table;
        String className;
        String entityDO;
        String varEntityDO;
        String oldIdColumn = "ID";
        String varIdColumn = "id";
        for (String tableName : tableList) {
            try {
                ResultSet resultSetColumn = dbMetaData.getColumns(null, null,
                        tableName, null);
                while (resultSetColumn.next()) {
                    String columnName = resultSetColumn.getString("COLUMN_NAME");
                    String oldColumnName = columnName;
                    columnName = this.getFormatString(columnName, false);
                    if (oldColumnName.endsWith("_ID") && "ID".equalsIgnoreCase(oldIdColumn)) {
                        oldIdColumn = oldColumnName;
                        varIdColumn = columnName;
                        break;
                    }
                }
            }
            catch (Exception ex) {

            }
            table = getFormatString(tableName, true);
            className = table + "Mapper";
            entityDO = table.concat("DO");
            varEntityDO = getFormatString(tableName + "_DO", false);
            StringBuffer sb = new StringBuffer();
            sb.append("package " + packageName + "\n\n");
            sb.append("import " + doPackageName + "." + entityDO + ";\n");
            sb.append("import tk.mybatis.mapper.common.BaseMapper;\n");
            sb.append("import java.util.List;\n");
            sb.append("import java.util.Map;\n");
            sb.append("import org.apache.ibatis.annotations.Param;");
            sb.append("\npublic interface " + className + " extends BaseMapper<" + entityDO + "> {\n");

            sb.append("\t/***\n");
            sb.append("\t* 新增\n");
            sb.append("\t* @param " + varEntityDO + "\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tInteger add("+ entityDO + " "+ varEntityDO + ");\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 判断是否有重复\n");
            sb.append("\t* @param " + varEntityDO + "\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tInteger checkRepeat("+ entityDO + " "+ varEntityDO + ");\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 删除\n");
            sb.append("\t* @param " + varIdColumn + "\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tInteger delEntity(@Param(\""+  varIdColumn + "\") Long "+ varIdColumn + ");\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 更新\n");
            sb.append("\t* @param " + varEntityDO + "\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tInteger update(" + entityDO + " "+ varEntityDO + ");\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 查询单条\n");
            sb.append("\t* @param " + varEntityDO + "\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\t" + entityDO + " findEntity(" + entityDO + " "+ varEntityDO + ");\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 查询总条数\n");
            sb.append("\t* @param map\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tInteger findCount(Map map);\n\n");

            sb.append("\t/***\n");
            sb.append("\t* 查询列表\n");
            sb.append("\t* @param map\n");
            sb.append("\t* @return\n");
            sb.append("\t*/\n");
            sb.append("\tList<" + entityDO + "> find" + table + "List (Map map);\n");
            sb.append("}\n");
            outputToFile(className + ".java", sb.toString());
        }
    }

//    public static void main(String[] agrs) {
//        GenerateMybatisRepository aa = new GenerateMybatisRepository();
//        aa.getService();
//    }


}
