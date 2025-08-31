package com.airclub.service;

import org.apache.poi.ss.usermodel.Sheet;

import java.util.Iterator;

public interface ExcelService {

    /***
     * 获取Excel文件指定的Sheet
     * @param excelFilePath
     * @param sheetIndex
     * @return
     */
    public Sheet getExcelSheet(String excelFilePath, int sheetIndex);

    /***
     * 获取Excel文件所有的的Sheet
     * @param excelFilePath
     * @return
     */
    Iterator<Sheet> getExcelSheets(String excelFilePath);
}
