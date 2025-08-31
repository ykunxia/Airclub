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
 * Date:2020/8/2 00:42
 * Description:生成Controller
 ***/
public class GenerateController {

    private String url = null;
    private String username = null;
    private String password = null;
    private String driverClass = null;
    private String packageName = null;
    private String servicePackageName = null;
    private String dtoPackageNameDto = null;
    private String path = null;
    private DatabaseMetaData dbMetaData = null;

    public GenerateController(String url, String username, String password, String driverClass, String packageName, String servicePackageName, String dtoPackageNameDto, String generateFilePath) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.driverClass = driverClass;
        this.packageName = packageName;
        this.servicePackageName = servicePackageName;
        this.dtoPackageNameDto = dtoPackageNameDto;
        this.path = generateFilePath;
        if (StringUtils.isNotEmpty(this.servicePackageName)) {
            this.servicePackageName = this.servicePackageName.replaceAll(";", "");
        }
        if (StringUtils.isNotEmpty(this.dtoPackageNameDto)) {
            this.dtoPackageNameDto = this.dtoPackageNameDto.replaceAll(";", "");
        }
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
            System.out.println("Controller文件生成：" + path + fileName);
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

    public void getController(List<String> tableList) {
        if (CollectionUtils.isEmpty(tableList)) {
            tableList = getAllTableList();
        }
        String oldIdColumn = "ID";
        String IdColumn = "";
        String varIdColumn = "id";
        for(String tableName : tableList) {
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
                        IdColumn = varIdColumn.substring(0, 1).toUpperCase() + varIdColumn.substring(1);
                        break;
                    }
                }
            }
            catch (Exception ex) {

            }
            String reqUrl = tableName;
            if (reqUrl.indexOf("_") > 0) {
                reqUrl = reqUrl.substring(reqUrl.indexOf("_") + 1);
            }
            reqUrl = reqUrl.replace("_", "/");
            String table = getFormatString(tableName, true);
            String entityDTO = table + "DTO";
            String varEntityDTO = getFormatString(tableName + "_DTO", false);
            String service = table + "Service";
            String varService = getFormatString(tableName + "_Service", false);
            String className = table.replaceAll("Portal", "Portal")
                    .replaceAll("Service", "");
            className += "Controller";
            StringBuffer sb = new StringBuffer();
            sb.append("package " + packageName + "\n\n");
            sb.append("import com.airclub.core.ret.BaseException;\n");
            sb.append("import com.airclub.core.ret.obj.RetResponse;\n");
            sb.append("import com.airclub.result.obj.PageInfo;\n");
            sb.append("import com.airclub.result.obj.RetResult;\n");
            sb.append("import " + dtoPackageNameDto + "." + entityDTO + ";\n");
            sb.append("import " + servicePackageName + "." + service + ";\n");
            sb.append("import com.airclub.service.ThreadI18NMessage;\n");
            sb.append("import com.airclub.util.ServletUtil;\n");
            sb.append("import io.swagger.annotations.Api;\n");
            sb.append("import io.swagger.annotations.ApiOperation;\n");
            sb.append("import org.slf4j.Logger;\n");
            sb.append("import org.slf4j.LoggerFactory;\n");
            sb.append("import org.springframework.beans.factory.annotation.Autowired;\n");
            sb.append("import org.springframework.transaction.annotation.Transactional;\n");
            sb.append("import org.springframework.web.bind.annotation.RequestBody;\n");
            sb.append("import org.springframework.web.bind.annotation.RequestMapping;\n");
            sb.append("import org.springframework.web.bind.annotation.RequestMethod;\n");
            sb.append("import org.springframework.web.bind.annotation.RestController;\n");
            sb.append("import javax.servlet.http.HttpServletRequest;\n");
            sb.append("import java.util.Map;\n\n");
            sb.append("@Api(tags = \"Interface\", description = \"/" + reqUrl +"\")\n");
            sb.append("@Transactional\n");
            sb.append("@RestController\n");
            sb.append("@RequestMapping(\"/" + reqUrl + "\")\n");
            sb.append("public class " + className + " {\n\n");

            sb.append("\tprivate Logger logger = LoggerFactory.getLogger("+className+".class);\n\n");

            sb.append("\t@Autowired\n");
            sb.append("\tprivate " + service + " " + varService +";\n\n");

            sb.append("\t@Autowired\n");
            sb.append("\tThreadI18NMessage threadI18NMessage;\n\n");

            sb.append("\t@ApiOperation(\"添加\")\n");
            sb.append("\t@RequestMapping(value = \"add\", method = RequestMethod.POST)\n");
            sb.append("\tpublic RetResult add(@RequestBody " + entityDTO + " " + varEntityDTO + ") throws BaseException {\n");
            sb.append("\t\t" + varEntityDTO + " = " + varService + ".addEntity(" + varEntityDTO + ");\n");
            sb.append("\t\tif (null == " + varEntityDTO + ") {\n");
            sb.append("\t\t\treturn RetResponse.makeErrRsp(threadI18NMessage.getMessage(\"save.fail\"));\n");
            sb.append("\t\t}\n");
            sb.append("\t\telse {\n");
            sb.append("\t\t\treturn RetResponse.makeOKRsp(" + varEntityDTO + ");\n");
            sb.append("\t\t}\n");
            sb.append("\t}\n\n");

            sb.append("\t@ApiOperation(\"删除\")\n");
            sb.append("\t@RequestMapping(value = \"delete\", method = RequestMethod.DELETE)\n");
            sb.append("\tpublic RetResult delete(@RequestBody " + entityDTO + " " + varEntityDTO + ") throws BaseException  {\n");
            String varIdColumnFormate = varIdColumn.substring(0,1).toUpperCase() + varIdColumn.substring(1);
            varIdColumnFormate = varIdColumnFormate.substring(0, varIdColumnFormate.length() - 1) + varIdColumnFormate.substring(varIdColumnFormate.length() - 1).toLowerCase();
            sb.append("\t\tboolean delReturnBl = " + varService +".deleteEntity(" + varEntityDTO + ".get" + varIdColumnFormate + "());\n");
            sb.append("\t\tif (delReturnBl) {\n");
            sb.append("\t\t\treturn RetResponse.makeOKRsp(" + varEntityDTO + ");\n");
            sb.append("\t\t}\n");
            sb.append("\t\telse {\n");
            sb.append("\t\t\treturn RetResponse.makeErrRsp(threadI18NMessage.getMessage(\"delete.fail\"));\n");
            sb.append("\t\t}\n");
            sb.append("\t}\n\n");

            sb.append("\t@ApiOperation(\"查单条数据\")\n");
            sb.append("\t@RequestMapping(value = \"get\", method = RequestMethod.POST)\n");
            sb.append("\tpublic RetResult get" + table + "ById(@RequestBody " + entityDTO + " " + varEntityDTO + ") throws BaseException {\n");
//            sb.append("\t\t" + entityDTO + " " + varEntityDTO + " = new " + entityDTO + "();\n");
//            sb.append("\t\t" + varEntityDTO + ".set" + varIdColumnFormate +"(" + varIdColumn + ");\n");
            sb.append("\t\t" + varEntityDTO + " = " + varService + ".findEntity(" + varEntityDTO + ".get" + varIdColumnFormate + "());\n");
            sb.append("\t\tif (null != " + varEntityDTO + ") {\n");
            sb.append("\t\t\treturn RetResponse.makeOKRsp(" + varEntityDTO + ");\n");
            sb.append("\t\t}\n");
            sb.append("\t\telse {\n");
            sb.append("\t\t\treturn RetResponse.makeErrRsp(threadI18NMessage.getMessage(\"not.found\"));\n");
            sb.append("\t\t}\n");
            sb.append("\t}\n\n");

            sb.append("\t@ApiOperation(\"修改\")\n");
            sb.append("\t@RequestMapping(value = \"modify\", method = RequestMethod.POST)\n");
            sb.append("\tpublic RetResult modify(@RequestBody " + entityDTO + " " + varEntityDTO + ")  throws BaseException {\n");
            sb.append("\t\tint record = " + varService +".updateEntity(" + varEntityDTO + ");\n");
            sb.append("\t\tif (record == 1) {\n");
            sb.append("\t\t\treturn RetResponse.makeOKRsp(" + varService + ".findEntity(" + varEntityDTO + ".get" + IdColumn + "()));\n");
            sb.append("\t\t}\n");
            sb.append("\t\telse {\n");
            sb.append("\t\t\treturn RetResponse.makeErrRsp(threadI18NMessage.getMessage(\"modify.fail\"));\n");
            sb.append("\t\t}\n");
            sb.append("\t}\n\n");

            sb.append("\t@ApiOperation(\"查看列表\")\n");
            sb.append("\t@RequestMapping(value = \"list\", method = RequestMethod.POST)\n");
            sb.append("\tpublic RetResult get" + table + "List(HttpServletRequest request) throws BaseException {\n");
            sb.append("\t\tMap paramsMap = ServletUtil.getArrayParams(request);\n");
            sb.append("\t\tPageInfo<" + entityDTO +"> " + varEntityDTO + "List = " + varService + ".findEntityList(paramsMap);\n");
            sb.append("\t\tif (null != " + varEntityDTO + "List) {\n");
            sb.append("\t\t\treturn RetResponse.makeOKRsp(" + varEntityDTO + "List);\n");
            sb.append("\t\t}\n");
            sb.append("\t\telse {\n");
            sb.append("\t\t\treturn RetResponse.makeErrRsp(threadI18NMessage.getMessage(\"no.data\"));\n");
            sb.append("\t\t}\n");
            sb.append("\t}\n\n");

            sb.append("}\n");
            outputToFile(className+".java", sb.toString());
        }
    }
}
