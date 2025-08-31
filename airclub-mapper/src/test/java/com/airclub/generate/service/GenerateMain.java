package com.airclub.generate.service;

import com.airclub.generate.util.GenerateController;
import com.airclub.generate.util.GenerateDTOEntity;
import com.airclub.generate.util.GenerateDOEntity;
import com.airclub.generate.util.GenerateMybatisMapper;
import com.airclub.generate.util.GenerateMybatisXml;
import com.airclub.generate.util.GenerateService;
import com.airclub.generate.util.GenerateServiceImpl;

import java.util.ArrayList;
import java.util.List;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/7/28 23:03
 * Description:生成文件主类
 ***/
public class GenerateMain {

    static final String url = "jdbc:mysql://116.62.19.255:3306/airclub_portal";
    static final String username = "test";
    static final String password = "123456";
    static final String driverClass = "com.mysql.jdbc.Driver";
    // DATA OBJECT，简称DO
    static final String doPackageName = "com.airclub.domain;";
    static final String doFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-mapper/src/main/java/com/airclub/domain/";


    static final String mapperPackageName = "com.airclub.mapper;";
    static final String mapperFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-mapper/src/main/java/com/airclub/mapper/";

    static final String mapperXmlFilePaht = "/Users/liminzhi/IdeaProjects/template-project/airclub-mapper/src/main/resources/mybatis/mapper/";

    static final String dtoPackageName = "com.airclub.model;";
    static final String dtoFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-service-intf/src/main/java/com/airclub/model/";

    static final String servicePackageName = "com.airclub.service;";
    static final String serviceFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-service-intf/src/main/java/com/airclub/service/";

    static final String serviceImplPackageName = "com.airclub.service.impl;";
    static final String serviceImplFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-biz/src/main/java/com/airclub/service/impl/";

    static final String controllerPackageName = "com.airclub.controller;";
    static final String controllerFilePath = "/Users/liminzhi/IdeaProjects/template-project/airclub-biz/src/main/java/com/airclub/controller/";

    public static void main(String []args) {
        List<String> tableNameList = new ArrayList();
//        tableNameList.add("portal_tenant");
//        tableNameList.add("sp_tenant_customer");
//        tableNameList.add("sp_warm_area");
//        tableNameList.add("sp_contract");
//        tableNameList.add("sp_brick_class");
//        tableNameList.add("sp_brick_class_series");
//        tableNameList.add("sp_brick_series_type");
//        tableNameList.add("sp_carrier");
//        tableNameList.add("sp_machine");
//        tableNameList.add("sp_kiln_car");
//        tableNameList.add("sp_consignee");
//        tableNameList.add("sp_contract");
//        tableNameList.add("sp_order");
//        tableNameList.add("sp_semi_finished_check");
//        tableNameList.add("sp_encastage_detail");
//        tableNameList.add("sp_warm_record");
//        tableNameList.add("sp_unloaded_kiln_record");
//        tableNameList.add("sp_unloaded_kiln_detail");
//        tableNameList.add("sp_check_in_record");
//        tableNameList.add("sp_check_out_record");
        tableNameList.add("sp_verify_item_template");
        // 生成DO文件开关
        boolean generateDOEntityBl = true;
        // 生成Mapper文件开关
        boolean generateMapperBl = true;
        // 生成MapperXml文件开关
        boolean generateMapperXmlBl = true;
        // 生成DTO文件开关
        boolean generateDTOBl = true;
        // 生成Service文件开关
        boolean generateServiceBl = true;
        // 生成ServiceImpl文件开关
        boolean generateServiceImplBl = true;
        // 生成Controller文件开关
        boolean generateControllerBl = true;


        if (generateDOEntityBl) {
            // 生成DO
            GenerateDOEntity generateDOEntity = new GenerateDOEntity(url, username, password, driverClass, doPackageName, doFilePath);
            for (String string : tableNameList) {
                generateDOEntity.getTableColumns(string);
            }
        }

        if (generateMapperBl) {
            // 生成Mapper
            GenerateMybatisMapper generateMybatisMapper = new GenerateMybatisMapper(url, username, password, driverClass, mapperPackageName, doPackageName, mapperFilePath);
            generateMybatisMapper.getService(tableNameList);
        }

        if (generateMapperXmlBl) {
            // 生成MapperXML
            GenerateMybatisXml generateMybatisXml = new GenerateMybatisXml(url, username, password, driverClass, mapperPackageName,doPackageName, mapperXmlFilePaht);
            for (String tableName : tableNameList) {
                generateMybatisXml.generateMapperXMLFile(tableName);
            }
        }

        if (generateDTOBl) {
            // 生成DTO
            GenerateDTOEntity generateDTOEntity = new GenerateDTOEntity(url, username, password, driverClass, dtoPackageName, dtoFilePath);
            for (String string : tableNameList) {
                generateDTOEntity.getTableColumns(string);
            }
        }

        if (generateServiceBl) {
            // 生成Service
            GenerateService generateService = new GenerateService(url, username, password, driverClass, servicePackageName, dtoPackageName, serviceFilePath);
            generateService.getService(tableNameList);
        }

        if (generateServiceImplBl) {
            // 生成ServiceImpl
            GenerateServiceImpl generateServiceImpl = new GenerateServiceImpl(url, username, password, driverClass, serviceImplPackageName, servicePackageName, dtoPackageName, doPackageName, mapperPackageName, serviceImplFilePath);
            generateServiceImpl.getServiceImpl(tableNameList);
        }

        if (generateControllerBl) {
            // 生成Controller
            GenerateController generateController = new GenerateController(url, username, password, driverClass, controllerPackageName, servicePackageName, dtoPackageName, controllerFilePath);
            generateController.getController(tableNameList);
        }
    }
}
