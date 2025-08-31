package com.airclub.generate.util;

import com.airclub.core.ret.BaseException;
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
 * Date:2020/7/28 22:59
 * Description:服务的实现类
 ***/
public class GenerateServiceImpl {

//    private String url = "jdbc:mysql://localhost:3306/database";
//    private String username = "root";
//    private String password = "root";
//    private String driverClass = "com.mysql.jdbc.Driver";
//    private DatabaseMetaData dbMetaData = null;
//    private String packageName = "com.csair.test.service.impl;";
//    private String packageNameService = "com.csair.test.service";
//    private String packageNameDto = "com.csair.test.dto";
//    private String packageNameMybatis = "com.csair.test.mybatisRepository";
//    private String path = "C:\\Users\\ppt\\Desktop\\test\\";

    private String url = null;
    private String username = null;
    private String password = null;
    private String driverClass = null;
    private String packageName = null;
    private String servicePackageName = null;
    private String dtoPackageNameDto = null;
    private String doPackageNameDo = null;
    private String mapperPackageName = null;
    private String path = null;
    private DatabaseMetaData dbMetaData = null;

    public GenerateServiceImpl(String url, String username, String password, String driverClass, String packageName, String servicePackageName, String dtoPackageNameDto, String doPackageNameDo, String mapperPackageName, String generateFilePath) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.driverClass = driverClass;
        this.packageName = packageName;
        this.servicePackageName = servicePackageName;
        this.dtoPackageNameDto = dtoPackageNameDto;
        this.doPackageNameDo = doPackageNameDo;
        this.mapperPackageName = mapperPackageName;
        this.path = generateFilePath;
        if (StringUtils.isNotEmpty(this.servicePackageName)) {
            this.servicePackageName = this.servicePackageName.replaceAll(";", "");
        }
        if (StringUtils.isNotEmpty(this.dtoPackageNameDto)) {
            this.dtoPackageNameDto = this.dtoPackageNameDto.replaceAll(";", "");
        }
        if (StringUtils.isNotEmpty(this.doPackageNameDo)) {
            this.doPackageNameDo = this.doPackageNameDo.replaceAll(";", "");
        }
        if (StringUtils.isNotEmpty(this.mapperPackageName)) {
            this.mapperPackageName = this.mapperPackageName.replaceAll(";", "");
        }
        try {
            Class.forName(driverClass);
            Connection conn = DriverManager.getConnection(url, username, password);
            dbMetaData = conn.getMetaData();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public GenerateServiceImpl() {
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
            System.out.println("ServiceImpl文件生成：" + path + fileName);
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

    public void getServiceImpl(List<String> tableList) {
        if (CollectionUtils.isEmpty(tableList)) {
            tableList = getAllTableList();
        }

        String oldIdColumn = "ID";
        String IdColumn = "";
        String varIdColumn = "id";
        String varIdColumnType = "Long";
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
                        IdColumn = varIdColumn.substring(0, 1).toUpperCase() + varIdColumn.substring(1);
                        varIdColumnType = GenerateCommon.getColumnType(columnType);
                        break;
                    }
                }
            }
            catch (Exception ex) {

            }
            String table = getFormatString(tableName, true);
            String mapper = table + "Mapper";
            String entityDTO = table + "DTO";
            String entityDO = table + "DO";
            String varEntityDO = getFormatString(tableName + "_DO", false);
            String varEntityDTO = getFormatString(tableName + "_DTO", false);
            String service = table + "Service";
            String className = service + "Impl";
            StringBuffer sb = new StringBuffer();
            sb.append("package " + packageName + "\n\n");
            sb.append("import com.airclub.core.ret.BaseException;\n");
            sb.append("import " + dtoPackageNameDto + "." + entityDTO + ";\n");
            sb.append("import " + doPackageNameDo + "." + entityDO + ";\n");
            sb.append("import com.airclub.result.obj.PageInfo;\n");
            sb.append("import " + mapperPackageName + "." + mapper + ";\n");
            sb.append("import " + servicePackageName + "." + service + ";\n");
            sb.append("import com.airclub.service.SequenceService;\n");
            sb.append("import com.airclub.util.ACDateUtils;\n");
            sb.append("import com.airclub.util.ConstantUtils;\n");
            sb.append("import com.airclub.util.ObjectConversion;\n");
            sb.append("import com.alibaba.fastjson.JSON;\n");
            sb.append("import org.apache.commons.collections.CollectionUtils;\n");
            sb.append("import org.apache.commons.collections.MapUtils;\n");
            sb.append("import org.slf4j.Logger;\n");
            sb.append("import org.slf4j.LoggerFactory;\n");
            sb.append("import org.springframework.beans.BeanUtils;\n");
            sb.append("import org.springframework.beans.factory.annotation.Autowired;\n");
            sb.append("import org.springframework.stereotype.Service;\n");
            sb.append("import java.util.ArrayList;\n");
            sb.append("import java.util.List;\n");
            sb.append("import java.util.Map;\n\n");

            sb.append("@Service(\""+service.substring(0,1).toLowerCase()+service.substring(1)+"\")\n");
            sb.append("public class " + className + " implements "+ service +" {\n\n");

            sb.append("\tprivate Logger logger = LoggerFactory.getLogger("+className+".class);\n\n");
            String instance = mapper.substring(0,1).toLowerCase() + mapper.substring(1);
            sb.append("\t@Autowired\n");
            sb.append("\tprivate "+mapper+" " + instance +";\n\n");
            sb.append("\t@Autowired\n");
            sb.append("\tSequenceService sequenceService;\n");
            sb.append("\t@Override\n");
            sb.append("\tpublic " + entityDTO + " addEntity(" + entityDTO + " " + varEntityDTO + ") throws BaseException {\n");
            sb.append("\t\t\n");
            sb.append("\t\tlogger.info(\"===addEntity:{}\", JSON.toJSONString(" + varEntityDTO + "));\n");
            sb.append("\t\t" + entityDO + " " + varEntityDO + " = new " + entityDO + "();\n");
            sb.append("\t\tBeanUtils.copyProperties(" + varEntityDTO + ", " + varEntityDO + ");\n");
            sb.append("\t\t" + varEntityDO + ".setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));\n");
            sb.append("\t\tInteger record = " + instance +".checkRepeat(" + varEntityDO + ");\n");
            sb.append("\t\t" + varEntityDO + ".setGmtModified(null);\n");
            sb.append("\t\tif (record > 0) {\n");
            sb.append("\t\t\tthrow new BaseException(\"repeat.check.fail\");\n");
            sb.append("\t\t}\n");
            sb.append("\t\tLong " + varIdColumn + " = sequenceService.getSequenceId(\"" + tableName.toUpperCase() +"." + oldIdColumn.toUpperCase() + "_SEQ\");\n");
            sb.append("\t\t" + varEntityDO + ".set" + IdColumn + "(" + varIdColumn + ");\n");
            sb.append("\t\t" + varEntityDO + ".setGmtCreated(ACDateUtils.getInstance().getCurrentDate());\n");
            sb.append("\t\t" + varEntityDO + ".setVersion(0);\n");

            sb.append("\t\trecord = "+instance+".add(" + varEntityDO + ");\n");
            sb.append("\t\tif (null == record || record <= 0) {\n");
            sb.append("\t\t\treturn null;\n");
            sb.append("\t\t}\n");
            sb.append("\t\tBeanUtils.copyProperties(" + varEntityDO + ", " + varEntityDTO + ");\n");
            sb.append("\t\treturn " + varEntityDTO + ";\n");
            sb.append("\t}\n\n");

            sb.append("\t@Override\n");
            sb.append("\tpublic boolean deleteEntity(" + varIdColumnType + " " + varIdColumn + ") throws BaseException {\n");
            sb.append("\t\tlogger.info(\"deleteEntity\");\n");
            sb.append("\t\t" + entityDO + " " + varEntityDO + " = new " + entityDO + "();\n");
            sb.append("\t\t" + varEntityDO + ".set" + IdColumn + "(" + varIdColumn + ");\n");
            sb.append("\t\t" + varEntityDO + " = " + instance + ".findEntity(" + varEntityDO + ");\n");
            sb.append("\t\tif (null == " + varEntityDO + ") {\n");
            sb.append("\t\t\tthrow new BaseException(\"not.found\");\n");
            sb.append("\t\t}\n");
            sb.append("\t\treturn " + instance +".delEntity(" + varIdColumn + ") == 1 ? true : false;\n");
            sb.append("\t}\n\n");

            sb.append("\t@Override\n");
            sb.append("\tpublic Integer updateEntity(" + entityDTO + " " + varEntityDTO + ") throws BaseException {\n");
            sb.append("\t\tlogger.info(\"updateEntity\");\n");
            sb.append("\t\t" + entityDO + " " + varEntityDO + " = new " + entityDO + "();\n");
            sb.append("\t\tBeanUtils.copyProperties(" + varEntityDTO + ", " + varEntityDO + ");\n");
            sb.append("\t\treturn "+instance+".update(" + varEntityDO + ");\n");
            sb.append("\t}\n\n");

            sb.append("\t@Override\n");
            sb.append("\tpublic "+entityDTO+" findEntity(" + varIdColumnType + " " + varIdColumn + ") throws BaseException {\n");
            sb.append("\t\tlogger.info(\"findEntity\");\n");
            sb.append("\t\t" + entityDO + " " + varEntityDO + " = new " + entityDO + "();\n");
            sb.append("\t\t" + varEntityDO + ".set" + IdColumn + "(" + varIdColumn + ");\n");
            sb.append("\t\t" + varEntityDO + " = " + instance + ".findEntity(" + varEntityDO + ");\n");
            sb.append("\t\tif (null == " + varEntityDO + ") {\n");
            sb.append("\t\t\treturn null;\n");
            sb.append("\t\t}\n");
            sb.append("\t\t" + entityDTO + " " + varEntityDTO + " = new " + entityDTO + "();\n");
            sb.append("\t\tBeanUtils.copyProperties(" + varEntityDO + ", " + varEntityDTO + ");\n");
            sb.append("\t\treturn " + varEntityDTO + ";\n");
            sb.append("\t}\n\n");

            sb.append("\t@Override\n");
            sb.append("\tpublic PageInfo<"+entityDTO+"> findEntityList(Map map) throws BaseException {\n");
            sb.append("\t\tlogger.info(\"findEntityList\");\n");
            sb.append("\t\tList<" + entityDTO + "> dtoList = new ArrayList<>();\n");
            sb.append("\t\tList<" + entityDO +"> doList = "+instance+".find" + table + "List(map);\n");
            sb.append("\t\tif (CollectionUtils.isNotEmpty(doList)) {\n");
            sb.append("\t\t\tdtoList = ObjectConversion.copy(doList, " + entityDTO + ".class);\n");
            sb.append("\t\t}\n");
            sb.append("\t\tInteger totalRecord = " + instance + ".findCount(map);\n");
            sb.append("\t\tInteger pageSize = MapUtils.getIntValue(map, \"pageSize\");\n");
            sb.append("\t\tInteger currentPage = MapUtils.getIntValue(map, \"currentPage\");\n");
            sb.append("\t\tPageInfo<" + entityDTO + "> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);\n");
            sb.append("\t\tpageInfo.setDataList(dtoList);\n");
            sb.append("\t\treturn pageInfo;\n");
            sb.append("\t}\n");

            sb.append("}\n");
//    		System.out.println(sb.toString());
            outputToFile(className+".java", sb.toString());
        }
    }

//    public static void main(String[] agrs) {
//        GenerateServiceImpl aa = new GenerateServiceImpl();
//        aa.getServiceImpl();
//    }

}
