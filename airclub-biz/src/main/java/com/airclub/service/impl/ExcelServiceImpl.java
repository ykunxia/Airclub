package com.airclub.service.impl;

import com.airclub.service.ExcelService;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

@Service
public class ExcelServiceImpl implements ExcelService {
    Logger logger = LoggerFactory.getLogger(ExcelServiceImpl.class);

    @Override
    public Sheet getExcelSheet(String excelFilePath, int sheetIndex) {
        File file = new File(excelFilePath);
        if (!file.exists()) {
            logger.error("===File Not Found 404:{}", excelFilePath);
            return null;
        }
        //获取输入流
        InputStream stream = null;
        try {
            stream = new FileInputStream(file);
            Workbook xssfWorkbook = new XSSFWorkbook(stream);
            Sheet sheet = xssfWorkbook.getSheetAt(sheetIndex);
            return sheet;
        }
        catch (FileNotFoundException e) {
            logger.error("==ERROR==FileNotFoundException=={}", e);
        }
        catch (IOException e) {
            logger.error("==ERROR==IOException=={}", e);
        }
        return null;
    }

    @Override
    public Iterator<Sheet> getExcelSheets(String excelFilePath) {
        File file = new File(excelFilePath);
        if (!file.exists()) {
            logger.error("===File Not Found 404:{}", excelFilePath);
            return null;
        }
        //获取输入流
        InputStream stream = null;
        try {
            stream = new FileInputStream(file);
            Workbook xssfWorkbook = new XSSFWorkbook(stream);
            Iterator<Sheet> sheets = xssfWorkbook.sheetIterator();
            return sheets;
        }
        catch (FileNotFoundException e) {
            logger.error("==ERROR==FileNotFoundException=={}", e);
        }
        catch (IOException e) {
            logger.error("==ERROR==IOException=={}", e);
        }
        return null;
    }
}
