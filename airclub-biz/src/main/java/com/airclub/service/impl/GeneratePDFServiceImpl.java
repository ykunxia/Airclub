package com.airclub.service.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
import java.util.List;
import com.airclub.domain.PortalTenantConfigDO;
import com.airclub.mapper.PortalTenantConfigMapper;
import com.airclub.model.*;
import com.airclub.service.GeneratePDFService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.RandomValueUtil;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPRow;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/1/17 14:27
 * Description:
 ***/
@Service
public class GeneratePDFServiceImpl implements GeneratePDFService {
    Logger logger = LoggerFactory.getLogger(GeneratePDFServiceImpl.class);

    // 生成pdf文件保存路径
    @Value("${generate.pdf.font.path:}")
    private String generatePdfFontPath;

    // 生成pdf文件保存路径
    @Value("${generate.pdf.save.path:}")
    private String generatePdfSavePath;

    @Value("${image.upload.read.path}")
    private String imagePath;

    @Autowired
    PortalTenantConfigMapper portalTenantConfigMapper;

    @Autowired
    RandomValueUtil randomValueUtil;

    /***
     * 获取登录人信息
     * @return
     */
    private PortalUserDTO getLogonInfo() {
        PortalUserDTO loginUserDTO = null;
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        if (null != object && object instanceof PortalUserDTO) {
            loginUserDTO = (PortalUserDTO) object;
        }
        return loginUserDTO;
    }

    private BaseFont getBaseFont() throws IOException, DocumentException {
        // 微软雅黑
        File ttfFile = new File(generatePdfFontPath + "msyh.ttf");
        if (!ttfFile.exists()) {
            return null;
        }
        BaseFont bfCNHei = BaseFont.createFont(ttfFile.getAbsolutePath(), BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        return bfCNHei;
    }
    private Font getHeaderFont() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 18, Font.BOLD);
        return fontChinese;
    }
    private Font getTitleFont() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 11, Font.BOLD);
        return fontChinese;
    }
     private Font getHeaderCenterFont() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 40, Font.BOLD);
        return fontChinese;
    }
    private Font getHeaderCenterFont2() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 35, Font.BOLD);
        return fontChinese;
    }
    private Font getHeaderBottomFont() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 25, Font.BOLD);
        return fontChinese;
    }

    private Font getNormalFont() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 11, Font.NORMAL);
        return fontChinese;
    }
    private Font getNormalFontBold() throws IOException, DocumentException {
        BaseFont bfChinese = getBaseFont();
        Font fontChinese = new Font(bfChinese, 11, Font.BOLD);
        return fontChinese;
    }


    @Override
    public String generalDaily(List<SyDailyDTO> syDailyDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "工作总结"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("工作总结" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

            //中部-姓名
            PdfPCell cells0_3[]= new PdfPCell[4];
            PdfPRow row0_3 = new PdfPRow(cells0_3);
            //单元格
            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_3[0].setBorderWidth(0);
            cells0_3[0].setPaddingBottom(10);
            // 合并单元格式
            cells0_3[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(210);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (SyDailyDTO syDailyDTO : syDailyDTOList) {
                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("提交日期 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(syDailyDTO.getDailyDate(), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("审核时间 :", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                if (syDailyDTO.getAuditScore() != null) {
                    cells2[3] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syDailyDTO.getAuditTime(), ACDateUtils.PATTERN_TIME), getNormalFont()));
                }
                else{
                    cells2[3] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("审 核 人 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syDailyDTO.getAuditOperator(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("审核得分 :", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                if (syDailyDTO.getAuditScore() != null) {
                    cells3[3] = new PdfPCell(new Paragraph(String.valueOf(syDailyDTO.getAuditScore()), getNormalFont()));
                }
                else{
                    cells3[3] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells3[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[3].setBorderWidth(0);
                cells3[3].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("审核意见", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syDailyDTO.getAuditScore() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syDailyDTO.getAuditOpinion(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(10);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("完成工作", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[0].setColspan(4);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph(syDailyDTO.getFinishedWork(), getNormalFont()));
                cells7[0].setLeading(10,1);
                cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                // cells7[0].setPaddingTop(10);
                cells7[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);

                PdfPCell cells8[]= new PdfPCell[4];
                PdfPRow row8 = new PdfPRow(cells8);
                cells8[0] = new PdfPCell(new Paragraph("工作计划", getTitleFont()));
                cells8[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells8[0].setBorderWidth(0);
                cells8[0].setPaddingTop(10);
                // cells8[0].setPaddingBottom(10);
                cells8[0].setColspan(4);
                listRow.add(row8);

                PdfPCell cells9[]= new PdfPCell[4];
                PdfPRow row9 = new PdfPRow(cells9);
                cells9[0] = new PdfPCell(new Paragraph(syDailyDTO.getWorkPlan(), getNormalFont()));
                cells9[0].setLeading(10,1);
                cells9[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells9[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells9[0].setBorderWidth(0);
                // cells9[0].setPaddingTop(10);
                cells9[0].setPaddingBottom(10);
                cells9[0].setColspan(4);
                listRow.add(row9);

                if (StringUtils.isNotEmpty(syDailyDTO.getUnfinishedWork()) && !syDailyDTO.getUnfinishedWork().equals("无")) {
                    PdfPCell cells10[]= new PdfPCell[4];
                    PdfPRow row10 = new PdfPRow(cells10);
                    cells10[0] = new PdfPCell(new Paragraph("未完成工作", getTitleFont()));
                    cells10[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells10[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells10[0].setBorderWidth(0);
                    cells10[0].setPaddingTop(10);
                    // cells10[0].setPaddingBottom(10);
                    cells10[0].setColspan(4);
                    listRow.add(row10);

                    PdfPCell cells11[]= new PdfPCell[4];
                    PdfPRow row11 = new PdfPRow(cells11);
                    cells11[0] = new PdfPCell(new Paragraph(syDailyDTO.getUnfinishedWork(), getNormalFont()));
                    cells11[0].setLeading(10,1);
                    cells11[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells11[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells11[0].setBorderWidth(0);
                    // cells11[0].setPaddingTop(10);
                    cells11[0].setPaddingBottom(10);
                    cells11[0].setColspan(4);
                    listRow.add(row11);

                }

                if (StringUtils.isNotEmpty(syDailyDTO.getRequiresCoordinationWork()) && !syDailyDTO.getRequiresCoordinationWork().equals("无")) {
                    PdfPCell cells12[]= new PdfPCell[4];
                    PdfPRow row12 = new PdfPRow(cells12);
                    cells12[0] = new PdfPCell(new Paragraph("需协调工作", getTitleFont()));
                    cells12[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells12[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells12[0].setBorderWidth(0);
                    cells12[0].setPaddingTop(10);
                    // cells12[0].setPaddingBottom(10);
                    cells12[0].setColspan(4);
                    listRow.add(row12);

                    PdfPCell cells13[]= new PdfPCell[4];
                    PdfPRow row13 = new PdfPRow(cells13);
                    cells13[0] = new PdfPCell(new Paragraph(syDailyDTO.getRequiresCoordinationWork(), getNormalFont()));
                    cells13[0].setLeading(10,1);
                    cells13[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells13[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells13[0].setBorderWidth(0);
                    // cells13[0].setPaddingTop(10);
                    cells13[0].setPaddingBottom(10);
                    cells13[0].setColspan(4);
                    listRow.add(row13);
                }


                PdfPCell cells14[]= new PdfPCell[4];
                PdfPRow row14 = new PdfPRow(cells14);
                cells14[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells14[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells14[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells14[0].setBorderWidth(0);
                cells14[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells14[0].setColspan(4);
                listRow.add(row14);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalDailyQuery(List<SyDailyDTO> syDailyDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "工作总结"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("工作总结" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

//            //中部-姓名
//            PdfPCell cells0_3[]= new PdfPCell[4];
//            PdfPRow row0_3 = new PdfPRow(cells0_3);
//            //单元格
//            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
//            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
//            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells0_3[0].setBorderWidth(0);
//            cells0_3[0].setPaddingBottom(10);
//            // 合并单元格式
//            cells0_3[0].setColspan(4);
//            //把第一行添加到集合
//            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(260);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (SyDailyDTO syDailyDTO : syDailyDTOList) {
                PdfPCell cells2_0[]= new PdfPCell[4];
                PdfPRow row2_0 = new PdfPRow(cells2_0);
                cells2_0[0] = new PdfPCell(new Paragraph("提 交 人 :", getTitleFont()));
                cells2_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[0].setBorderWidth(0);
                cells2_0[0].setPaddingTop(10);
                cells2_0[1] = new PdfPCell(new Paragraph(syDailyDTO.getUserName(), getNormalFont()));
                cells2_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[1].setBorderWidth(0);
                cells2_0[1].setPaddingTop(10);
                cells2_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[2].setBorderWidth(0);
                cells2_0[2].setPaddingTop(10);
                cells2_0[2].setColspan(2);
                listRow.add(row2_0);


                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("提交日期 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(syDailyDTO.getDailyDate(), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("审核时间 :", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                if (syDailyDTO.getAuditScore() != null) {
                    cells2[3] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syDailyDTO.getAuditTime(), ACDateUtils.PATTERN_TIME), getNormalFont()));
                }
                else{
                    cells2[3] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("审 核 人 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syDailyDTO.getAuditOperator(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("审核得分 :", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                if (syDailyDTO.getAuditScore() != null) {
                    cells3[3] = new PdfPCell(new Paragraph(String.valueOf(syDailyDTO.getAuditScore()), getNormalFont()));
                }
                else{
                    cells3[3] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells3[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[3].setBorderWidth(0);
                cells3[3].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("审核意见", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syDailyDTO.getAuditScore() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syDailyDTO.getAuditOpinion(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(10);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("完成工作", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[0].setColspan(4);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph(syDailyDTO.getFinishedWork(), getNormalFont()));
                cells7[0].setLeading(10,1);
                cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                // cells7[0].setPaddingTop(10);
                cells7[0].setPaddingBottom(10);

                cells7[0].setColspan(4);
                listRow.add(row7);

                PdfPCell cells8[]= new PdfPCell[4];
                PdfPRow row8 = new PdfPRow(cells8);
                cells8[0] = new PdfPCell(new Paragraph("工作计划", getTitleFont()));
                cells8[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells8[0].setBorderWidth(0);
                cells8[0].setPaddingTop(10);
                // cells8[0].setPaddingBottom(10);
                cells8[0].setColspan(4);
                listRow.add(row8);

                PdfPCell cells9[]= new PdfPCell[4];
                PdfPRow row9 = new PdfPRow(cells9);
                cells9[0] = new PdfPCell(new Paragraph(syDailyDTO.getWorkPlan(), getNormalFont()));
                cells9[0].setLeading(10,1);
                cells9[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells9[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells9[0].setBorderWidth(0);
                // cells9[0].setPaddingTop(10);
                cells9[0].setPaddingBottom(10);
                cells9[0].setColspan(4);
                listRow.add(row9);

                if (StringUtils.isNotEmpty(syDailyDTO.getUnfinishedWork()) && !syDailyDTO.getUnfinishedWork().equals("无")) {
                    PdfPCell cells10[]= new PdfPCell[4];
                    PdfPRow row10 = new PdfPRow(cells10);
                    cells10[0] = new PdfPCell(new Paragraph("未完成工作", getTitleFont()));
                    cells10[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells10[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells10[0].setBorderWidth(0);
                    cells10[0].setPaddingTop(10);
                    // cells10[0].setPaddingBottom(10);
                    cells10[0].setColspan(4);
                    listRow.add(row10);

                    PdfPCell cells11[]= new PdfPCell[4];
                    PdfPRow row11 = new PdfPRow(cells11);
                    cells11[0] = new PdfPCell(new Paragraph(syDailyDTO.getUnfinishedWork(), getNormalFont()));
                    cells11[0].setLeading(10,1);
                    cells11[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells11[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells11[0].setBorderWidth(0);
                    // cells11[0].setPaddingTop(10);
                    cells11[0].setPaddingBottom(10);
                    cells11[0].setColspan(4);
                    listRow.add(row11);

                }

                if (StringUtils.isNotEmpty(syDailyDTO.getRequiresCoordinationWork()) && !syDailyDTO.getRequiresCoordinationWork().equals("无")) {
                    PdfPCell cells12[]= new PdfPCell[4];
                    PdfPRow row12 = new PdfPRow(cells12);
                    cells12[0] = new PdfPCell(new Paragraph("需协调工作", getTitleFont()));
                    cells12[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells12[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells12[0].setBorderWidth(0);
                    cells12[0].setPaddingTop(10);
                    // cells12[0].setPaddingBottom(10);
                    cells12[0].setColspan(4);
                    listRow.add(row12);

                    PdfPCell cells13[]= new PdfPCell[4];
                    PdfPRow row13 = new PdfPRow(cells13);
                    cells13[0] = new PdfPCell(new Paragraph(syDailyDTO.getRequiresCoordinationWork(), getNormalFont()));
                    cells13[0].setLeading(10,1);
                    cells13[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells13[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells13[0].setBorderWidth(0);
                    // cells13[0].setPaddingTop(10);
                    cells13[0].setPaddingBottom(10);
                    cells13[0].setColspan(4);
                    listRow.add(row13);
                }

                PdfPCell cells14[]= new PdfPCell[4];
                PdfPRow row14 = new PdfPRow(cells14);
                cells14[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells14[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells14[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells14[0].setBorderWidth(0);
                cells14[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells14[0].setColspan(4);
                listRow.add(row14);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }


    @Override
    public String generalHarvest(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "成果总结"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("成果总结" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

            //中部-姓名
            PdfPCell cells0_3[]= new PdfPCell[4];
            PdfPRow row0_3 = new PdfPRow(cells0_3);
            //单元格
            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_3[0].setBorderWidth(0);
            cells0_3[0].setPaddingBottom(10);
            // 合并单元格式
            cells0_3[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(210);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (int i = 0;i<syHarvestDTOList.size();i++) {
                SyHarvestDTO syHarvestDTO = syHarvestDTOList.get(i);
                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("序      号 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(String.valueOf(i + 1), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                cells2[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("标      题 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestTitle(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("内      容", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syHarvestDTO.getHarvestContent() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestContent(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(5);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("提交时间 :", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[1] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syHarvestDTO.getGmtCreated()), getNormalFont()));
                cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[1].setBorderWidth(0);
                cells6[1].setPaddingTop(10);
                cells6[1].setColspan(3);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells7[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                cells7[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalHarvestCircle(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "成果总结"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("成果总结" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

//            //中部-姓名
//            PdfPCell cells0_3[]= new PdfPCell[4];
//            PdfPRow row0_3 = new PdfPRow(cells0_3);
//            //单元格
//            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
//            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
//            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells0_3[0].setBorderWidth(0);
//            cells0_3[0].setPaddingBottom(10);
//            // 合并单元格式
//            cells0_3[0].setColspan(4);
//            //把第一行添加到集合
//            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(260);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (int i = 0;i<syHarvestDTOList.size();i++) {
                SyHarvestDTO syHarvestDTO = syHarvestDTOList.get(i);

                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("序      号 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(String.valueOf(i + 1), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                cells2[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells2_0[]= new PdfPCell[4];
                PdfPRow row2_0 = new PdfPRow(cells2_0);
                cells2_0[0] = new PdfPCell(new Paragraph("提 交 人 :", getTitleFont()));
                cells2_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[0].setBorderWidth(0);
                cells2_0[0].setPaddingTop(10);
                cells2_0[1] = new PdfPCell(new Paragraph(syHarvestDTO.getUserName(), getNormalFont()));
                cells2_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[1].setBorderWidth(0);
                cells2_0[1].setPaddingTop(10);
                cells2_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[2].setBorderWidth(0);
                cells2_0[2].setPaddingTop(10);
                cells2_0[2].setColspan(2);
                listRow.add(row2_0);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("标      题 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestTitle(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("内      容", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syHarvestDTO.getHarvestContent() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestContent(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(5);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("提交时间 :", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[1] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syHarvestDTO.getGmtCreated()), getNormalFont()));
                cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[1].setBorderWidth(0);
                cells6[1].setPaddingTop(10);
                cells6[1].setColspan(3);
                listRow.add(row6);


                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells7[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                cells7[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }


    @Override
    public String generalHarvestQuery(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "成果总结"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("成果总结" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

//            //中部-姓名
//            PdfPCell cells0_3[]= new PdfPCell[4];
//            PdfPRow row0_3 = new PdfPRow(cells0_3);
//            //单元格
//            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
//            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
//            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells0_3[0].setBorderWidth(0);
//            cells0_3[0].setPaddingBottom(10);
//            // 合并单元格式
//            cells0_3[0].setColspan(4);
//            //把第一行添加到集合
//            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(260);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (int i = 0;i<syHarvestDTOList.size();i++) {
                SyHarvestDTO syHarvestDTO = syHarvestDTOList.get(i);

                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("序      号 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(String.valueOf(i + 1), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                cells2[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells2_0[]= new PdfPCell[4];
                PdfPRow row2_0 = new PdfPRow(cells2_0);
                cells2_0[0] = new PdfPCell(new Paragraph("提 交 人 :", getTitleFont()));
                cells2_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[0].setBorderWidth(0);
                cells2_0[0].setPaddingTop(10);
                cells2_0[1] = new PdfPCell(new Paragraph(syHarvestDTO.getUserName(), getNormalFont()));
                cells2_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[1].setBorderWidth(0);
                cells2_0[1].setPaddingTop(10);
                cells2_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[2].setBorderWidth(0);
                cells2_0[2].setPaddingTop(10);
                cells2_0[2].setColspan(2);
                listRow.add(row2_0);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("标      题 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestTitle(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("内      容", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syHarvestDTO.getHarvestContent() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syHarvestDTO.getHarvestContent(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(5);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("提交时间 :", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[1] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syHarvestDTO.getGmtCreated()), getNormalFont()));
                cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[1].setBorderWidth(0);
                cells6[1].setPaddingTop(10);
                cells6[1].setColspan(3);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells7[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                cells7[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }


    @Override
    public String generalPromotionPlan(List<SyPromotionPlanDTO> syPromotionPlanDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "任务跟踪"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("任务跟踪" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

            //中部-姓名
            PdfPCell cells0_3[]= new PdfPCell[4];
            PdfPRow row0_3 = new PdfPRow(cells0_3);
            //单元格
            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_3[0].setBorderWidth(0);
            cells0_3[0].setPaddingBottom(10);
            // 合并单元格式
            cells0_3[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(210);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (int i = 0;i<syPromotionPlanDTOList.size();i++) {
                SyPromotionPlanDTO syPromotionPlanDTO = syPromotionPlanDTOList.get(i);
                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("序        号 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(String.valueOf(i + 1), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                cells2[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("标        题 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlanTitle(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells3_0[]= new PdfPCell[4];
                PdfPRow row3_0 = new PdfPRow(cells3_0);
                cells3_0[0] = new PdfPCell(new Paragraph("类        别 :", getTitleFont()));
                cells3_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[0].setBorderWidth(0);
                cells3_0[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3_0[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getBelongClassName(), getNormalFont()));
                cells3_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[1].setBorderWidth(0);
                cells3_0[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[2].setBorderWidth(0);
                cells3_0[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[2].setBorderWidth(0);
                cells3_0[2].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3_0);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("内        容", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syPromotionPlanDTO.getPlanContent() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlanContent(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(5);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells5_1[]= new PdfPCell[4];
                PdfPRow row5_1 = new PdfPRow(cells5_1);
                cells5_1[0] = new PdfPCell(new Paragraph("当前进展 :", getTitleFont()));
                cells5_1[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_1[0].setBorderWidth(0);
                cells5_1[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                if (syPromotionPlanDTO.getCompletionState().equals("I")) {
                    cells5_1[1] = new PdfPCell(new Paragraph("未完成", getNormalFont()));
                }
                if (syPromotionPlanDTO.getCompletionState().equals("C")) {
                    cells5_1[1] = new PdfPCell(new Paragraph("已完成", getNormalFont()));

                }
                cells5_1[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_1[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_1[1].setBorderWidth(0);
                cells5_1[1].setPaddingTop(10);
                cells5_1[1].setColspan(3);
                listRow.add(row5_1);

                PdfPCell cells5_2[]= new PdfPCell[4];
                PdfPRow row5_2 = new PdfPRow(cells5_2);
                cells5_2[0] = new PdfPCell(new Paragraph("计划完成时间 :", getTitleFont()));
                cells5_2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_2[0].setBorderWidth(0);
                cells5_2[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells5_2[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlannedCompletionTime(), getNormalFont()));
                cells5_2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_2[1].setBorderWidth(0);
                cells5_2[1].setPaddingTop(10);
                cells5_2[1].setColspan(3);
                listRow.add(row5_2);

                PdfPCell cells5_3[]= new PdfPCell[4];
                PdfPRow row5_3 = new PdfPRow(cells5_3);
                cells5_3[0] = new PdfPCell(new Paragraph("实际完成时间 :", getTitleFont()));
                cells5_3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_3[0].setBorderWidth(0);
                cells5_3[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                if(syPromotionPlanDTO.getPlannedCompletionTime() != null) {
                    cells5_3[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlannedCompletionTime(), getNormalFont()));
                }
                else {
                    cells5_3[1] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5_3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_3[1].setBorderWidth(0);
                cells5_3[1].setPaddingTop(10);
                cells5_3[1].setColspan(3);
                listRow.add(row5_3);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("创建时间 :", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[1] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syPromotionPlanDTO.getGmtCreated()), getNormalFont()));
                cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[1].setBorderWidth(0);
                cells6[1].setPaddingTop(10);
                cells6[1].setColspan(3);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph("任务跟踪", getTitleFont()));
                cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                cells7[0].setPaddingTop(10);
//                cells7[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);
                if (syPromotionPlanDTO.getPortalTrackDetailDTOList() != null && syPromotionPlanDTO.getPortalTrackDetailDTOList().size() >0) {
                    Collections.reverse(syPromotionPlanDTO.getPortalTrackDetailDTOList());
                    for (int n = 0;n < syPromotionPlanDTO.getPortalTrackDetailDTOList().size();n++){
                        PortalTrackDetailDTO portalTrackDetailDTO = syPromotionPlanDTO.getPortalTrackDetailDTOList().get(n);
                        PdfPCell cells7_0[]= new PdfPCell[4];
                        PdfPRow row7_0 = new PdfPRow(cells7_0);
                        cells7_0[0] = new PdfPCell(new Paragraph((n+1) + "、" + portalTrackDetailDTO.getTrackRemark(), getNormalFont()));
                        cells7_0[0].setLeading(10,1);
                        cells7_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                        cells7_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cells7_0[0].setBorderWidth(0);
//                        cells7_0[0].setPaddingTop(10);
                        cells7_0[0].setPaddingBottom(10);
                        cells7_0[0].setColspan(4);
                        listRow.add(row7_0);

                        PdfPCell cells7_1[]= new PdfPCell[4];
                        PdfPRow row7_1 = new PdfPRow(cells7_1);
                        cells7_1[0] = new PdfPCell(new Paragraph("提交时间：" + ACDateUtils.getInstance().date2String(portalTrackDetailDTO.getGmtCreated()), getNormalFont()));
//                        cells7_1[0].setLeading(10,1);
                        cells7_1[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                        cells7_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cells7_1[0].setBorderWidth(0);
//                        cells7_1[0].setPaddingTop(10);
                        cells7_1[0].setPaddingBottom(5);
                        cells7_1[0].setColspan(4);
                        listRow.add(row7_1);
                    }
                }
                else{
                    PdfPCell cells7_0[]= new PdfPCell[4];
                    PdfPRow row7_0 = new PdfPRow(cells7_0);
                    cells7_0[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                    cells7_0[0].setLeading(10,1);
                    cells7_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells7_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells7_0[0].setBorderWidth(0);
//                        cells7_0[0].setPaddingTop(10);
                    cells7_0[0].setPaddingBottom(10);
                    cells7_0[0].setColspan(4);
                    listRow.add(row7_0);
                }

                PdfPCell cells8[]= new PdfPCell[4];
                PdfPRow row8 = new PdfPRow(cells8);
                cells8[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells8[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells8[0].setBorderWidth(0);
                cells8[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells8[0].setColspan(4);
                listRow.add(row8);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalPromotionPlanQuery(List<SyPromotionPlanDTO> syPromotionPlanDTOList, String qryStartTime) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "任务跟踪"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 8列的表.
            PdfPTable headerTable = new PdfPTable(6);
            headerTable.setWidthPercentage(100); // 宽度100%填充
            headerTable.setSpacingBefore(10f); // 前间距
            headerTable.setSpacingAfter(10f); // 后间距
            headerTable.setSplitLate(false);
            headerTable.setSplitRows(true);
            headerTable.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> headerListRow = headerTable.getRows();
            //设置列宽
            float[] headerColumnWidths = { 20f, 10f, 20f, 20f, 10f, 20f};
            headerTable.setWidths(headerColumnWidths);

            //页眉
            PdfPCell cells0[]= new PdfPCell[6];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell();//单元格内容
            Image businessImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jiangsu_digital_economy_chamber.png");
            businessImage.setAlignment(Image.ALIGN_CENTER);
            businessImage.setAbsolutePosition(30,60);
            businessImage.scalePercent(60); //依照比例缩放
            cells0[0].setImage(businessImage);
            cells0[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidthBottom(1);
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingTop(10);
            cells0[0].setPaddingBottom(5);
            cells0[1] = new PdfPCell(new Paragraph("  " , getNormalFont()));//单元格内容
            cells0[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[1].setBorderWidthBottom(1);
            cells0[1].setBorderWidth(0);
            cells0[1].setPaddingTop(10);
            cells0[1].setPaddingBottom(5);
            cells0[1].setColspan(4);
            cells0[5] = new PdfPCell();//单元格内容
            Image jzgkImage = Image.getInstance("http://lmz-beijing.oss-cn-beijing.aliyuncs.com/liminshan/react-native-network-app-images/images/page_header_jzgk.png");
            jzgkImage.setAlignment(Image.ALIGN_CENTER);
            jzgkImage.scalePercent(0.5f); //依照比例缩放
            // jzgkImage.setAbsolutePosition(30,60);
            cells0[5].setImage(jzgkImage);
            cells0[5].setHorizontalAlignment(Element.ALIGN_RIGHT);//水平居中
            cells0[5].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[5].setBorderWidthBottom(1);
            cells0[5].setBorderWidth(0);
            cells0[5].setPaddingTop(10);
            cells0[5].setPaddingBottom(5);
            headerListRow.add(row0);
            //把表格添加到文件中
            document.add(headerTable);

            // 8列的表.
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 38f, 12f, 38f};
            table.setWidths(columnWidths);

            //中部-数字员工报告
            PdfPCell cells0_1[]= new PdfPCell[4];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("数字员工报告" , getHeaderCenterFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingBottom(35);
            cells0_1[0].setPaddingTop(170);
            //把第一行添加到集合
            listRow.add(row0_1);


            // 合并单元格式
            cells0_1[0].setColspan(4);

            //中部-工作总结
            PdfPCell cells0_2[]= new PdfPCell[4];
            PdfPRow row0_2 = new PdfPRow(cells0_2);
            //单元格
            cells0_2[0] = new PdfPCell(new Paragraph("任务跟踪" , getHeaderCenterFont2()));//单元格内容
            cells0_2[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_2[0].setBorderWidth(0);
            cells0_2[0].setPaddingBottom(35);
            // 合并单元格式
            cells0_2[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_2);

//            //中部-姓名
//            PdfPCell cells0_3[]= new PdfPCell[4];
//            PdfPRow row0_3 = new PdfPRow(cells0_3);
//            //单元格
//            cells0_3[0] = new PdfPCell(new Paragraph(portalUserDTO.getUserName(), getHeaderCenterFont2()));//单元格内容
//            cells0_3[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
//            cells0_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells0_3[0].setBorderWidth(0);
//            cells0_3[0].setPaddingBottom(10);
//            // 合并单元格式
//            cells0_3[0].setColspan(4);
//            //把第一行添加到集合
//            listRow.add(row0_3);

            //底部-导出月份
            PdfPCell cells0_4[]= new PdfPCell[4];
            PdfPRow row0_4 = new PdfPRow(cells0_4);
            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            month = month + 1;
            //单元格
            cells0_4[0] = new PdfPCell(new Paragraph(year + "年" + month +"月", getHeaderBottomFont()));//单元格内容
            cells0_4[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_4[0].setBorderWidth(0);
            cells0_4[0].setPaddingBottom(100);
            cells0_4[0].setPaddingTop(260);
            // 合并单元格式
            cells0_4[0].setColspan(4);
            //把第一行添加到集合
            listRow.add(row0_4);

            //行2
            for (int i = 0;i<syPromotionPlanDTOList.size();i++) {
                SyPromotionPlanDTO syPromotionPlanDTO = syPromotionPlanDTOList.get(i);
                PdfPCell cells2[]= new PdfPCell[4];
                PdfPRow row2 = new PdfPRow(cells2);
                cells2[0] = new PdfPCell(new Paragraph("序        号 :", getTitleFont()));
                cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[0].setBorderWidth(0);
                cells2[0].setPaddingTop(10);
                // cells2[0].setPaddingBottom(10);
                cells2[1] = new PdfPCell(new Paragraph(String.valueOf(i + 1), getNormalFont()));
                cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[1].setBorderWidth(0);
                cells2[1].setPaddingTop(10);
                // cells2[1].setPaddingBottom(10);
                cells2[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[2].setBorderWidth(0);
                cells2[2].setPaddingTop(10);
                // cells2[2].setPaddingBottom(10);
                cells2[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2[3].setBorderWidth(0);
                cells2[3].setPaddingTop(10);
                // cells2[3].setPaddingBottom(10);
                listRow.add(row2);

                PdfPCell cells2_0[]= new PdfPCell[4];
                PdfPRow row2_0 = new PdfPRow(cells2_0);
                cells2_0[0] = new PdfPCell(new Paragraph("提  交  人 :", getTitleFont()));
                cells2_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[0].setBorderWidth(0);
                cells2_0[0].setPaddingTop(10);
                // cells2_0[0].setPaddingBottom(10);
                cells2_0[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getUserName(), getNormalFont()));
                cells2_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[1].setBorderWidth(0);
                cells2_0[1].setPaddingTop(10);
                // cells2_0[1].setPaddingBottom(10);
                cells2_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[2].setBorderWidth(0);
                cells2_0[2].setPaddingTop(10);
                // cells2_0[2].setPaddingBottom(10);
                cells2_0[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells2_0[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells2_0[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells2_0[3].setBorderWidth(0);
                cells2_0[3].setPaddingTop(10);
                // cells2_0[3].setPaddingBottom(10);
                listRow.add(row2_0);

                PdfPCell cells3[]= new PdfPCell[4];
                PdfPRow row3 = new PdfPRow(cells3);
                cells3[0] = new PdfPCell(new Paragraph("标        题 :", getTitleFont()));
                cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[0].setBorderWidth(0);
                cells3[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlanTitle(), getNormalFont()));
                cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[1].setBorderWidth(0);
                cells3[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[2].setBorderWidth(0);
                cells3[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3[3].setBorderWidth(0);
                cells3[3].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3);

                PdfPCell cells3_0[]= new PdfPCell[4];
                PdfPRow row3_0 = new PdfPRow(cells3_0);
                cells3_0[0] = new PdfPCell(new Paragraph("类        别 :", getTitleFont()));
                cells3_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[0].setBorderWidth(0);
                cells3_0[0].setPaddingTop(10);
                // cells3[0].setPaddingBottom(10);
                cells3_0[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getBelongClassName(), getNormalFont()));
                cells3_0[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[1].setBorderWidth(0);
                cells3_0[1].setPaddingTop(10);
                // cells3[1].setPaddingBottom(10);
                cells3_0[2] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3_0[2].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[2].setBorderWidth(0);
                cells3_0[2].setPaddingTop(10);
                // cells3[2].setPaddingBottom(10);
                cells3_0[3] = new PdfPCell(new Paragraph("", getTitleFont()));
                cells3_0[3].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells3_0[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells3_0[3].setBorderWidth(0);
                cells3_0[3].setPaddingTop(10);
                // cells3[3].setPaddingBottom(10);
                listRow.add(row3_0);

                PdfPCell cells4[]= new PdfPCell[4];
                PdfPRow row4 = new PdfPRow(cells4);
                cells4[0] = new PdfPCell(new Paragraph("内        容", getTitleFont()));
                cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells4[0].setBorderWidth(0);
                cells4[0].setPaddingTop(10);
                // cells4[0].setPaddingBottom(10);
                cells4[0].setColspan(4);
                listRow.add(row4);

                PdfPCell cells5[]= new PdfPCell[4];
                PdfPRow row5 = new PdfPRow(cells5);
                if (syPromotionPlanDTO.getPlanContent() != null) {
                    cells5[0] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlanContent(), getNormalFont()));
                }
                else{
                    cells5[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5[0].setLeading(10,1);
                cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5[0].setBorderWidth(0);
                // cells5[0].setPaddingTop(10);
                cells5[0].setPaddingBottom(5);
                cells5[0].setColspan(4);
                listRow.add(row5);

                PdfPCell cells5_1[]= new PdfPCell[4];
                PdfPRow row5_1 = new PdfPRow(cells5_1);
                cells5_1[0] = new PdfPCell(new Paragraph("当前进展 :", getTitleFont()));
                cells5_1[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_1[0].setBorderWidth(0);
                cells5_1[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                if (syPromotionPlanDTO.getCompletionState().equals("I")) {
                    cells5_1[1] = new PdfPCell(new Paragraph("未完成", getNormalFont()));
                }
                if (syPromotionPlanDTO.getCompletionState().equals("C")) {
                    cells5_1[1] = new PdfPCell(new Paragraph("已完成", getNormalFont()));

                }
                cells5_1[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_1[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_1[1].setBorderWidth(0);
                cells5_1[1].setPaddingTop(10);
                cells5_1[1].setColspan(3);
                listRow.add(row5_1);

                PdfPCell cells5_2[]= new PdfPCell[4];
                PdfPRow row5_2 = new PdfPRow(cells5_2);
                cells5_2[0] = new PdfPCell(new Paragraph("计划完成时间 :", getTitleFont()));
                cells5_2[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_2[0].setBorderWidth(0);
                cells5_2[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells5_2[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlannedCompletionTime(), getNormalFont()));
                cells5_2[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_2[1].setBorderWidth(0);
                cells5_2[1].setPaddingTop(10);
                cells5_2[1].setColspan(3);
                listRow.add(row5_2);

                PdfPCell cells5_3[]= new PdfPCell[4];
                PdfPRow row5_3 = new PdfPRow(cells5_3);
                cells5_3[0] = new PdfPCell(new Paragraph("实际完成时间 :", getTitleFont()));
                cells5_3[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_3[0].setBorderWidth(0);
                cells5_3[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                if(syPromotionPlanDTO.getPlannedCompletionTime() != null) {
                    cells5_3[1] = new PdfPCell(new Paragraph(syPromotionPlanDTO.getPlannedCompletionTime(), getNormalFont()));
                }
                else {
                    cells5_3[1] = new PdfPCell(new Paragraph("无", getNormalFont()));
                }
                cells5_3[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells5_3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells5_3[1].setBorderWidth(0);
                cells5_3[1].setPaddingTop(10);
                cells5_3[1].setColspan(3);
                listRow.add(row5_3);

                PdfPCell cells6[]= new PdfPCell[4];
                PdfPRow row6 = new PdfPRow(cells6);
                cells6[0] = new PdfPCell(new Paragraph("创建时间 :", getTitleFont()));
                cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[0].setBorderWidth(0);
                cells6[0].setPaddingTop(10);
                // cells6[0].setPaddingBottom(10);
                cells6[1] = new PdfPCell(new Paragraph(ACDateUtils.getInstance().date2String(syPromotionPlanDTO.getGmtCreated()), getNormalFont()));
                cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells6[1].setBorderWidth(0);
                cells6[1].setPaddingTop(10);
                cells6[1].setColspan(3);
                listRow.add(row6);

                PdfPCell cells7[]= new PdfPCell[4];
                PdfPRow row7 = new PdfPRow(cells7);
                cells7[0] = new PdfPCell(new Paragraph("任务跟踪", getTitleFont()));
                cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells7[0].setBorderWidth(0);
                cells7[0].setPaddingTop(10);
//                cells7[0].setPaddingBottom(10);
                cells7[0].setColspan(4);
                listRow.add(row7);
                if (syPromotionPlanDTO.getPortalTrackDetailDTOList() != null && syPromotionPlanDTO.getPortalTrackDetailDTOList().size() >0) {
                    Collections.reverse(syPromotionPlanDTO.getPortalTrackDetailDTOList());
                    for (int n = 0;n < syPromotionPlanDTO.getPortalTrackDetailDTOList().size();n++){
                        PortalTrackDetailDTO portalTrackDetailDTO = syPromotionPlanDTO.getPortalTrackDetailDTOList().get(n);
                        PdfPCell cells7_0[]= new PdfPCell[4];
                        PdfPRow row7_0 = new PdfPRow(cells7_0);
                        cells7_0[0] = new PdfPCell(new Paragraph((n+1) + "、" + portalTrackDetailDTO.getTrackRemark(), getNormalFont()));
                        cells7_0[0].setLeading(10,1);
                        cells7_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                        cells7_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cells7_0[0].setBorderWidth(0);
//                        cells7_0[0].setPaddingTop(10);
                        cells7_0[0].setPaddingBottom(10);
                        cells7_0[0].setColspan(4);
                        listRow.add(row7_0);

                        PdfPCell cells7_1[]= new PdfPCell[4];
                        PdfPRow row7_1 = new PdfPRow(cells7_1);
                        cells7_1[0] = new PdfPCell(new Paragraph("提交时间：" + ACDateUtils.getInstance().date2String(portalTrackDetailDTO.getGmtCreated()), getNormalFont()));
//                        cells7_1[0].setLeading(10,1);
                        cells7_1[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                        cells7_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cells7_1[0].setBorderWidth(0);
//                        cells7_1[0].setPaddingTop(10);
                        cells7_1[0].setPaddingBottom(5);
                        cells7_1[0].setColspan(4);
                        listRow.add(row7_1);
                    }
                }
                else{
                    PdfPCell cells7_0[]= new PdfPCell[4];
                    PdfPRow row7_0 = new PdfPRow(cells7_0);
                    cells7_0[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                    cells7_0[0].setLeading(10,1);
                    cells7_0[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells7_0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells7_0[0].setBorderWidth(0);
//                        cells7_0[0].setPaddingTop(10);
                    cells7_0[0].setPaddingBottom(10);
                    cells7_0[0].setColspan(4);
                    listRow.add(row7_0);
                }

                PdfPCell cells8[]= new PdfPCell[4];
                PdfPRow row8 = new PdfPRow(cells8);
                cells8[0] = new PdfPCell(new Paragraph("    ", getNormalFont()));
                cells8[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                cells8[0].setBorderWidth(0);
                cells8[0].setPaddingTop(10);
                // cells14[0].setPaddingBottom(10);
                cells8[0].setColspan(4);
                listRow.add(row8);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalStudentMyInterView(CrStaffDTO crStaffDTO) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(portalUserDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "我的简历"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 4列的表.
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 28f, 12f, 28f, 20f};
            table.setWidths(columnWidths);

            //行0
            PdfPCell cells0[]= new PdfPCell[5];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell(new Paragraph("个人简历" , getHeaderFont()));//单元格内容
            cells0[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingBottom(10);
            // 合并单元格式
            cells0[0].setColspan(5);
            //把第零行添加到集合
            listRow.add(row0);

            //行0_1
            PdfPCell cells0_1[]= new PdfPCell[5];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("    " , getNormalFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingTop(5);
            // 合并单元格式
            cells0_1[0].setColspan(5);
            //把第零点一行添加到集合
            listRow.add(row0_1);

            //行1 基本信息
            PdfPCell cells1[]= new PdfPCell[5];
            PdfPRow row1 = new PdfPRow(cells1);
            //单元格
            cells1[0] = new PdfPCell(new Paragraph("基本信息" , getTitleFont()));//单元格内容
            cells1[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[0].setBorderWidth(0);
            cells1[0].setBorderWidthBottom(1);
            cells1[0].setPaddingBottom(10);
            // 合并单元格式
            cells1[0].setColspan(5);
            //把第一行添加到集合
            listRow.add(row1);

            //行2 姓名、性别
            PdfPCell cells2[]= new PdfPCell[5];
            PdfPRow row2 = new PdfPRow(cells2);
            //单元格
            cells2[0] = new PdfPCell(new Paragraph("姓       名 :" , getNormalFontBold()));//单元格内容
            cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[0].setBorderWidth(0);
            cells2[0].setPaddingTop(5);
            cells2[0].setPaddingBottom(10);
            cells2[1] = new PdfPCell(new Paragraph(crStaffDTO.getStaffName() , getNormalFont()));//单元格内容
            cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[1].setBorderWidth(0);
            cells2[1].setPaddingTop(5);
            cells2[1].setPaddingBottom(10);
            cells2[2] = new PdfPCell(new Paragraph("性       别 :" , getNormalFontBold()));//单元格内容
            cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[2].setBorderWidth(0);
            cells2[2].setPaddingTop(5);
            cells2[2].setPaddingBottom(10);
            if (crStaffDTO.getStaffSex() != null) {
                if (crStaffDTO.getStaffSex().equals("M")) {
                    cells2[3] = new PdfPCell(new Paragraph("男", getNormalFont()));//单元格内容
                }
                if (crStaffDTO.getStaffSex().equals("L")) {
                    cells2[3] = new PdfPCell(new Paragraph("女", getNormalFont()));//单元格内容
                }
            }
            else {
                cells2[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[3].setBorderWidth(0);
            cells2[3].setPaddingTop(5);
            cells2[3].setPaddingBottom(10);

            cells2[4] = new PdfPCell();
            if (StringUtils.isNotEmpty(crStaffDTO.getElectronicPhotos())) {
                String staffImage = imagePath + crStaffDTO.getElectronicPhotos();
                Image image = Image.getInstance(staffImage);
                image.setAlignment(Image.ALIGN_CENTER);
                image.scalePercent(60); //依照比例缩放
                image.setAbsolutePosition(30,60);
                cells2[4].setImage(image);

            }
            else {
                cells2[4] = new PdfPCell(new Paragraph("暂无照片" , getNormalFont()));//单元格内容
            }
            cells2[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[4].setBorderWidth(0);
            cells2[4].setPaddingTop(10);
            cells2[4].setPaddingBottom(10);
            cells2[4].setPaddingLeft(-10);
            cells2[4].setRowspan(6);

//            cells2[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
//            cells2[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
//            cells2[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells2[4].setBorderWidth(0);
//            cells2[4].setPaddingTop(5);
//            cells2[4].setPaddingBottom(10);
            //把第二行添加到集合
            listRow.add(row2);

            //行3 出生年月、民族
            PdfPCell cells3[]= new PdfPCell[5];
            PdfPRow row3 = new PdfPRow(cells3);
            //单元格
            cells3[0] = new PdfPCell(new Paragraph("出生年月 :" , getNormalFontBold()));//单元格内容
            cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[0].setBorderWidth(0);
            cells3[0].setPaddingBottom(10);
            if (crStaffDTO.getStaffBirthday() != null) {
                cells3[1] = new PdfPCell(new Paragraph(crStaffDTO.getStaffBirthday() , getNormalFont()));//单元格内容
            }
           else {
                cells3[1] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[1].setBorderWidth(0);
            cells3[1].setPaddingBottom(10);
            cells3[2] = new PdfPCell(new Paragraph("民       族 :" , getNormalFontBold()));//单元格内容
            cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[2].setBorderWidth(0);
            cells3[2].setPaddingBottom(10);
            if (StringUtils.isNotBlank(crStaffDTO.getNationality())) {
                cells3[3] = new PdfPCell(new Paragraph(crStaffDTO.getNationality() , getNormalFont()));//单元格内容
            }
            else {
                cells3[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells3[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[3].setBorderWidth(0);
            cells3[3].setPaddingBottom(10);

            cells3[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells3[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[4].setBorderWidth(0);
            cells3[4].setPaddingTop(5);
            cells3[4].setPaddingBottom(10);

//            cells3[4] = new PdfPCell();
//            if (StringUtils.isNotEmpty(crStaffDTO.getElectronicPhotos())) {
//                Image image = Image.getInstance(crStaffDTO.getElectronicPhotos());
//                image.setAlignment(Image.ALIGN_CENTER);
//                image.scalePercent(50); //依照比例缩放
//                image.setAbsolutePosition(40,60);
//                cells3[4].setImage(image);
//            }
//            else {
//                cells3[4] = new PdfPCell(new Paragraph("暂无照片" , getNormalFont()));//单元格内容
//            }
//            cells3[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
//            cells3[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells3[4].setBorderWidth(0);
//            cells3[4].setPaddingBottom(10);
//            cells3[4].setRowspan(6);
            //把第三行添加到集合
            listRow.add(row3);

            //行4 身高、政治面貌
            PdfPCell cells4[]= new PdfPCell[5];
            PdfPRow row4 = new PdfPRow(cells4);
            //单元格
            cells4[0] = new PdfPCell(new Paragraph("身       高 :" , getNormalFontBold()));//单元格内容
            cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[0].setBorderWidth(0);
            cells4[0].setPaddingBottom(10);
            if (crStaffDTO.getHeight() != null) {
                cells4[1] = new PdfPCell(new Paragraph(String.valueOf(crStaffDTO.getHeight()) + "cm" , getNormalFont()));//单元格内容
            }
            else {
                cells4[1] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells4[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[1].setBorderWidth(0);
            cells4[1].setPaddingBottom(10);
            cells4[2] = new PdfPCell(new Paragraph("政治面貌 :" , getNormalFontBold()));//单元格内容
            cells4[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[2].setBorderWidth(0);
            cells4[2].setPaddingBottom(10);
            if (crStaffDTO.getPoliticsStatus() != null) {
                cells4[3] = new PdfPCell(new Paragraph(crStaffDTO.getPoliticsStatus() , getNormalFont()));//单元格内容
            }
            else {
                cells4[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells4[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[3].setBorderWidth(0);
            cells4[3].setPaddingBottom(10);
            cells4[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells4[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[4].setBorderWidth(0);
            cells4[4].setPaddingBottom(10);
            //把第四行添加到集合
            listRow.add(row4);

            //行5 专业、绩点
            PdfPCell cells5[]= new PdfPCell[5];
            PdfPRow row5 = new PdfPRow(cells5);
            //单元格
            cells5[0] = new PdfPCell(new Paragraph("专       业 :" , getNormalFontBold()));//单元格内容
            cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[0].setBorderWidth(0);
            cells5[0].setPaddingBottom(10);
            cells5[1] = new PdfPCell(new Paragraph(crStaffDTO.getProfessionalName() , getNormalFont()));//单元格内容
            cells5[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[1].setBorderWidth(0);
            cells5[1].setPaddingBottom(10);
            cells5[2] = new PdfPCell(new Paragraph("综合绩点 :" , getNormalFontBold()));//单元格内容
            cells5[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[2].setBorderWidth(0);
            cells5[2].setPaddingBottom(10);
            if (crStaffDTO.getComprehensivePoint() != null) {
                cells5[3] = new PdfPCell(new Paragraph(String.valueOf(Double.valueOf(crStaffDTO.getComprehensivePoint()) / 100) , getNormalFont()));//单元格内容
            }
            else {
                cells5[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells5[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[3].setBorderWidth(0);
            cells5[3].setPaddingBottom(10);
            cells5[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells5[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[4].setBorderWidth(0);
            cells5[4].setPaddingBottom(10);
            //把第五行添加到集合
            listRow.add(row5);

            //行6 英语能力、毕业院校
            PdfPCell cells6[]= new PdfPCell[5];
            PdfPRow row6 = new PdfPRow(cells6);
            //单元格
            cells6[0] = new PdfPCell(new Paragraph("英语能力 :" , getNormalFontBold()));//单元格内容
            cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[0].setBorderWidth(0);
            cells6[0].setPaddingBottom(10);
            if (crStaffDTO.getEnglishLevel() != null) {
                crStaffDTO.setEnglishLevelName(EnglishLevelEnum.getEnglishLevelEnum(crStaffDTO.getEnglishLevel()).getDescribe());
                cells6[1] = new PdfPCell(new Paragraph(crStaffDTO.getEnglishLevelName() , getNormalFont()));//单元格内容
            }
            else {
                cells6[1] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[1].setBorderWidth(0);
            cells6[1].setPaddingBottom(10);
            cells6[2] = new PdfPCell(new Paragraph("毕业院校 :" , getNormalFontBold()));//单元格内容
            cells6[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[2].setBorderWidth(0);
            cells6[2].setPaddingBottom(10);
            if (StringUtils.isNotBlank(crStaffDTO.getGraduateInstitutions())) {
                cells6[3] = new PdfPCell(new Paragraph(crStaffDTO.getGraduateInstitutions() , getNormalFont()));//单元格内容
            }
            else {
                cells6[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells6[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[3].setBorderWidth(0);
            cells6[3].setPaddingBottom(10);
            cells6[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells6[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[4].setBorderWidth(0);
            cells6[4].setPaddingBottom(10);
            //把第六行添加到集合
            listRow.add(row6);

            //行7 学历、籍贯
            PdfPCell cells7[]= new PdfPCell[5];
            PdfPRow row7 = new PdfPRow(cells7);
            //单元格
            cells7[0] = new PdfPCell(new Paragraph("学       历 :" , getNormalFontBold()));//单元格内容
            cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells7[0].setBorderWidth(0);
            cells7[0].setPaddingBottom(10);
            cells7[1] = new PdfPCell(new Paragraph(crStaffDTO.getEducation() , getNormalFont()));//单元格内容
            cells7[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells7[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells7[1].setBorderWidth(0);
            cells7[1].setPaddingBottom(10);
            cells7[2] = new PdfPCell(new Paragraph("籍       贯 :" , getNormalFontBold()));//单元格内容
            cells7[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells7[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells7[2].setBorderWidth(0);
            cells7[2].setPaddingBottom(10);
            if (StringUtils.isNotBlank(crStaffDTO.getNativePlace())) {
                cells7[3] = new PdfPCell(new Paragraph(crStaffDTO.getNativePlace() , getNormalFont()));//单元格内容
            }
            else {
                cells7[3] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells7[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells7[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells7[3].setBorderWidth(0);
            cells7[3].setPaddingBottom(10);
            cells7[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells7[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells7[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells7[4].setBorderWidth(0);
            cells7[4].setPaddingBottom(10);
            //把第七行添加到集合
            listRow.add(row7);

            //行8 邮箱、联系电话
            PdfPCell cells8[]= new PdfPCell[5];
            PdfPRow row8 = new PdfPRow(cells8);
            //单元格
            cells8[0] = new PdfPCell(new Paragraph("邮       箱 :" , getNormalFontBold()));//单元格内容
            cells8[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[0].setBorderWidth(0);
            cells8[0].setPaddingBottom(10);
            if (StringUtils.isNotBlank(crStaffDTO.getEmail())) {
                cells8[1] = new PdfPCell(new Paragraph(crStaffDTO.getEmail() , getNormalFont()));//单元格内容
            }
            else {
                cells8[1] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells8[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[1].setBorderWidth(0);
            cells8[1].setPaddingBottom(10);
            cells8[2] = new PdfPCell(new Paragraph("联系电话 :" , getNormalFontBold()));//单元格内容
            cells8[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[2].setBorderWidth(0);
            cells8[2].setPaddingBottom(10);
            cells8[3] = new PdfPCell(new Paragraph(crStaffDTO.getStaffTel() , getNormalFont()));//单元格内容
            cells8[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[3].setBorderWidth(0);
            cells8[3].setPaddingBottom(10);
            cells8[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells8[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[4].setBorderWidth(0);
            cells8[4].setPaddingBottom(10);
            //把第八行添加到集合
            listRow.add(row8);

            //行9 住址
            PdfPCell cells9[]= new PdfPCell[5];
            PdfPRow row9 = new PdfPRow(cells9);
            //单元格
            cells9[0] = new PdfPCell(new Paragraph("住       址 :" , getNormalFontBold()));//单元格内容
            cells9[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells9[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells9[0].setBorderWidth(0);
            cells9[0].setPaddingBottom(10);
            if (crStaffDTO.getAddress() != null) {
                cells9[1] = new PdfPCell(new Paragraph(crStaffDTO.getAddress() , getNormalFont()));//单元格内容
            }
            else {
                cells9[1] = new PdfPCell(new Paragraph("无" , getNormalFont()));//单元格内容
            }
            cells9[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells9[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells9[1].setBorderWidth(0);
            cells9[1].setPaddingBottom(10);
            cells9[1].setColspan(3);
            cells9[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells9[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells9[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells9[4].setBorderWidth(0);
            cells9[4].setPaddingBottom(10);
            //把第九行添加到集合
            listRow.add(row9);

            //行10 个人荣誉
            PdfPCell cells10[]= new PdfPCell[5];
            PdfPRow row10 = new PdfPRow(cells10);
            //单元格
            cells10[0] = new PdfPCell(new Paragraph("个人荣誉" , getTitleFont()));//单元格内容
            cells10[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells10[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells10[0].setBorderWidth(0);
            cells10[0].setPaddingTop(10);
            cells10[0].setBorderWidthBottom(1);
            cells10[0].setPaddingBottom(10);
            // 合并单元格式
            cells10[0].setColspan(5);
            //把第一行添加到集合
            listRow.add(row10);

            //行11 个人荣誉内容
            PdfPCell cells11[]= new PdfPCell[5];
            PdfPRow row11 = new PdfPRow(cells11);
            if (StringUtils.isNotBlank(crStaffDTO.getPersonalHonor())) {
                cells11[0] = new PdfPCell(new Paragraph(crStaffDTO.getPersonalHonor(), getNormalFont()));
            }
            else{
                cells11[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
            }
            cells11[0].setLeading(10,1);
            cells11[0].setHorizontalAlignment(Element.ALIGN_LEFT);
            cells11[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells11[0].setBorderWidth(0);
            cells11[0].setPaddingBottom(10);
            cells11[0].setColspan(5);
            listRow.add(row11);

            //行12 学校评价
            PdfPCell cells12[]= new PdfPCell[5];
            PdfPRow row12 = new PdfPRow(cells12);
            //单元格
            cells12[0] = new PdfPCell(new Paragraph("学校评价" , getTitleFont()));//单元格内容
            cells12[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells12[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells12[0].setBorderWidth(0);
            cells12[0].setPaddingTop(10);
            cells12[0].setBorderWidthBottom(1);
            cells12[0].setPaddingBottom(10);
            // 合并单元格式
            cells12[0].setColspan(5);
            //把第一行添加到集合
            listRow.add(row12);

            //行13 学校评价内容
            PdfPCell cells13[]= new PdfPCell[5];
            PdfPRow row13 = new PdfPRow(cells13);
            if (StringUtils.isNotBlank(crStaffDTO.getCollegeEvaluation())) {
                cells13[0] = new PdfPCell(new Paragraph(crStaffDTO.getCollegeEvaluation(), getNormalFont()));
            }
            else{
                cells13[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
            }
            cells13[0].setLeading(10,1);
            cells13[0].setHorizontalAlignment(Element.ALIGN_LEFT);
            cells13[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells13[0].setBorderWidth(0);
            cells13[0].setPaddingBottom(10);
            cells13[0].setColspan(5);
            listRow.add(row13);

//            //行14 新增项目
//            PdfPCell cells14[]= new PdfPCell[5];
//            PdfPRow row14 = new PdfPRow(cells14);
//            //单元格
//            cells14[0] = new PdfPCell(new Paragraph("新增项目" , getTitleFont()));//单元格内容
//            cells14[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
//            cells14[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//            cells14[0].setBorderWidth(0);
//            cells14[0].setBorderWidthBottom(1);
//            cells14[0].setPaddingBottom(10);
//            // 合并单元格式
//            cells14[0].setColspan(5);
//            //把第一行添加到集合
//            listRow.add(row14);

            if (null != crStaffDTO.getCrStaffExtDTOList()) {
                for (int i = 0; i < crStaffDTO.getCrStaffExtDTOList().size(); i++) {
                    CrStaffExtDTO crStaffExtDTO = crStaffDTO.getCrStaffExtDTOList().get(i);

                    //行15
                    PdfPCell cells15[] = new PdfPCell[5];
                    PdfPRow row15 = new PdfPRow(cells15);
//                cells15[0] = new PdfPCell(new Paragraph("标       题 :", getNormalFontBold()));
//                cells15[0].setHorizontalAlignment(Element.ALIGN_LEFT);
//                cells15[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
//                cells15[0].setBorderWidth(0);
//                cells15[0].setPaddingTop(10);
                    if (StringUtils.isNotBlank(crStaffExtDTO.getExtTitle())) {
                        cells15[0] = new PdfPCell(new Paragraph(crStaffExtDTO.getExtTitle(), getTitleFont()));
                    } else {
                        cells15[0] = new PdfPCell(new Paragraph("无", getTitleFont()));
                    }
                    cells15[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells15[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells15[0].setBorderWidth(0);
                    cells15[0].setBorderWidthBottom(1);
                    cells15[0].setPaddingTop(10);
                    cells15[0].setPaddingBottom(10);
                    cells15[0].setColspan(5);
                    listRow.add(row15);

//                PdfPCell cells16[]= new PdfPCell[5];
//                PdfPRow row16 = new PdfPRow(cells16);
//                cells16[0] = new PdfPCell(new Paragraph("内       容 :", getNormalFontBold()));
//                cells16[0].setHorizontalAlignment(Element.ALIGN_LEFT);
//                cells16[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
//                cells16[0].setBorderWidth(0);
//                cells16[0].setPaddingTop(10);
//                cells16[0].setColspan(5);
//                listRow.add(row16);

                    PdfPCell cells17[] = new PdfPCell[5];
                    PdfPRow row17 = new PdfPRow(cells17);
                    if (StringUtils.isNotBlank(crStaffExtDTO.getExtContent())) {
                        cells17[0] = new PdfPCell(new Paragraph(crStaffExtDTO.getExtContent(), getNormalFont()));
                    } else {
                        cells17[0] = new PdfPCell(new Paragraph("无", getNormalFont()));
                    }
                    cells17[0].setHorizontalAlignment(Element.ALIGN_LEFT);
                    cells17[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cells17[0].setLeading(10, 1);
                    cells17[0].setBorderWidth(0);
                    cells17[0].setPaddingTop(3);
                    cells17[0].setPaddingBottom(10);
                    cells17[0].setColspan(5);
                    listRow.add(row17);
                }
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalExamTicket(SyExamApplyDTO syExamApplyDTO) {
        PortalUserDTO portalUserDTO = getLogonInfo();
        Map map = new HashMap();
        map.put("tenantId",syExamApplyDTO.getTenantId());
        map.put("paramCode","ADMISSION_TICKET_NOTICE");
        List<PortalTenantConfigDO> portalTenantConfigDOList = portalTenantConfigMapper.findPortalTenantConfigList(map);
        PortalTenantConfigDO portalTenantConfigDO = portalTenantConfigDOList.get(0);
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(syExamApplyDTO.getTenantId()) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "准考证"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try{
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            // rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 5列的表.
            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setSplitLate(false);
            table.setSplitRows(true);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 12f, 32f, 12f, 28f, 16f};
            table.setWidths(columnWidths);

            //获取年份
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            //行0
            PdfPCell cells0[]= new PdfPCell[5];
            PdfPRow row0 = new PdfPRow(cells0);
            //单元格
            cells0[0] = new PdfPCell(new Paragraph(year + "年ACCA考试准考证" , getHeaderFont()));//单元格内容
            cells0[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0[0].setBorderWidth(0);
            cells0[0].setPaddingBottom(10);
            // 合并单元格式
            cells0[0].setColspan(5);
            //把第零行添加到集合
            listRow.add(row0);

            //行0_1
            PdfPCell cells0_1[]= new PdfPCell[5];
            PdfPRow row0_1 = new PdfPRow(cells0_1);
            //单元格
            cells0_1[0] = new PdfPCell(new Paragraph("    " , getNormalFont()));//单元格内容
            cells0_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[0].setBorderWidth(0);
            cells0_1[0].setPaddingTop(10);
            cells0_1[0].setPaddingBottom(10);
            // 合并单元格式
            cells0_1[0].setColspan(4);

            if (("Y").equals(syExamApplyDTO.getInternalFlag())) {
                cells0_1[4] = new PdfPCell(new Paragraph(" ——  经川财经 " , getNormalFontBold()));//单元格内容
            }
            else{
                cells0_1[4] = new PdfPCell(new Paragraph("    " , getNormalFont()));//单元格内容
            }
            cells0_1[4].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells0_1[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells0_1[4].setBorderWidth(0);
            cells0_1[4].setPaddingTop(10);
            cells0_1[4].setPaddingBottom(10);
            //把第零点一行添加到集合
            listRow.add(row0_1);

            //行1 姓名、出生日期
            PdfPCell cells1[]= new PdfPCell[5];
            PdfPRow row1 = new PdfPRow(cells1);
            //单元格
            cells1[0] = new PdfPCell(new Paragraph("姓       名 :" , getNormalFontBold()));//单元格内容
            cells1[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[0].setBorderWidth(0);
            cells1[0].setPaddingBottom(10);

            cells1[1] = new PdfPCell(new Paragraph(syExamApplyDTO.getExamPersonName() , getNormalFont()));//单元格内容
            cells1[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[1].setBorderWidth(0);
            cells1[1].setBorderWidthBottom(0);
            cells1[1].setPaddingBottom(10);

            cells1[2] = new PdfPCell(new Paragraph("出生年月 :" , getNormalFontBold()));//单元格内容
            cells1[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[2].setBorderWidth(0);
            cells1[2].setPaddingBottom(10);

            cells1[3] = new PdfPCell(new Paragraph(syExamApplyDTO.getBirthAte() , getNormalFont()));//单元格内容
            cells1[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[3].setBorderWidth(0);
            cells1[3].setPaddingBottom(10);

            cells1[4] = new PdfPCell();
            if (StringUtils.isNotEmpty(syExamApplyDTO.getExamPersonPhoto())) {
                String examImage = imagePath + syExamApplyDTO.getExamPersonPhoto();
                Image image = Image.getInstance(examImage);
                image.setAlignment(Image.ALIGN_CENTER);
                image.scalePercent(60); //依照比例缩放
                image.setAbsolutePosition(30,60);
                cells1[4].setImage(image);

            }
            else {
                cells1[4] = new PdfPCell(new Paragraph("暂无照片" , getNormalFont()));//单元格内容
            }
            cells1[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells1[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1[4].setBorderWidth(0);
            cells1[4].setPaddingTop(10);
            cells1[4].setPaddingBottom(10);
            cells1[4].setPaddingLeft(0);
            cells1[4].setRowspan(5);
            //把第一行添加到集合
            listRow.add(row1);

            //行2 联系方式、注册号
            PdfPCell cells2[]= new PdfPCell[5];
            PdfPRow row2 = new PdfPRow(cells2);
            //单元格
            cells2[0] = new PdfPCell(new Paragraph("联系方式 :" , getNormalFontBold()));//单元格内容
            cells2[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[0].setBorderWidth(0);
            cells2[0].setPaddingTop(5);
            cells2[0].setPaddingBottom(10);
            cells2[1] = new PdfPCell(new Paragraph(syExamApplyDTO.getContactNbr() , getNormalFont()));//单元格内容
            cells2[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[1].setBorderWidth(0);
            cells2[1].setPaddingTop(5);
            cells2[1].setPaddingBottom(10);
            cells2[2] = new PdfPCell(new Paragraph("注 册 号 :" , getNormalFontBold()));//单元格内容
            cells2[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[2].setBorderWidth(0);
            cells2[2].setPaddingTop(5);
            cells2[2].setPaddingBottom(10);

            cells2[3] = new PdfPCell(new Paragraph(syExamApplyDTO.getRegistrationNumber(), getNormalFont()));//单元格内容
            cells2[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[3].setBorderWidth(0);
            cells2[3].setPaddingTop(5);
            cells2[3].setPaddingBottom(10);

            cells2[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells2[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells2[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells2[4].setBorderWidth(0);
            cells2[4].setPaddingTop(5);
            cells2[4].setPaddingBottom(10);
            //把第二行添加到集合
            listRow.add(row2);

            //行3 证件类型、报考科目
            PdfPCell cells3[]= new PdfPCell[5];
            PdfPRow row3 = new PdfPRow(cells3);
            //单元格
            cells3[0] = new PdfPCell(new Paragraph("证件类型 :" , getNormalFontBold()));//单元格内容
            cells3[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[0].setBorderWidth(0);
            cells3[0].setPaddingBottom(10);
            cells3[1] = new PdfPCell(new Paragraph("中华人民共和国居民身份证" , getNormalFont()));//单元格内容
            cells3[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[1].setBorderWidth(0);
            cells3[1].setPaddingBottom(10);
            cells3[2] = new PdfPCell(new Paragraph("报考科目 :" , getNormalFontBold()));//单元格内容
            cells3[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[2].setBorderWidth(0);
            cells3[2].setPaddingBottom(10);
            cells3[3] = new PdfPCell(new Paragraph(syExamApplyDTO.getExamCourse() , getNormalFont()));//单元格内容
            cells3[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[3].setBorderWidth(0);
            cells3[3].setPaddingBottom(10);

            cells3[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells3[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells3[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells3[4].setBorderWidth(0);
            cells3[4].setPaddingTop(5);
            cells3[4].setPaddingBottom(10);

            //把第三行添加到集合
            listRow.add(row3);

            //行4 身份证号、考试日期
            PdfPCell cells4[]= new PdfPCell[5];
            PdfPRow row4 = new PdfPRow(cells4);
            //单元格
            cells4[0] = new PdfPCell(new Paragraph("身份证号 :" , getNormalFontBold()));//单元格内容
            cells4[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[0].setBorderWidth(0);
            cells4[0].setPaddingBottom(10);
            cells4[1] = new PdfPCell(new Paragraph(syExamApplyDTO.getIdentityCardNbr() , getNormalFont()));//单元格内容
            cells4[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[1].setBorderWidth(0);
            cells4[1].setPaddingBottom(10);
            cells4[2] = new PdfPCell(new Paragraph("考试日期 :" , getNormalFontBold()));//单元格内容
            cells4[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[2].setBorderWidth(0);
            cells4[2].setPaddingBottom(10);

            cells4[3] = new PdfPCell(new Paragraph(syExamApplyDTO.getExamDate() , getNormalFont()));//单元格内容
            cells4[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[3].setBorderWidth(0);
            cells4[3].setPaddingBottom(10);
            cells4[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells4[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells4[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells4[4].setBorderWidth(0);
            cells4[4].setPaddingBottom(10);
            //把第四行添加到集合
            listRow.add(row4);

            //行5 邮箱、考试时间
            PdfPCell cells5[]= new PdfPCell[5];
            PdfPRow row5 = new PdfPRow(cells5);
            //单元格
            cells5[0] = new PdfPCell(new Paragraph("邮       箱 :" , getNormalFontBold()));//单元格内容
            cells5[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[0].setBorderWidth(0);
            cells5[0].setBorderWidthBottom(1);
            cells5[0].setPaddingBottom(10);
            cells5[1] = new PdfPCell(new Paragraph(syExamApplyDTO.getExamPersonEmail() , getNormalFont()));//单元格内容
            cells5[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[1].setBorderWidth(0);
            cells5[1].setBorderWidthBottom(1);
            cells5[1].setPaddingBottom(10);
            cells5[2] = new PdfPCell(new Paragraph("考试时间 :" , getNormalFontBold()));//单元格内容
            cells5[2].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[2].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[2].setBorderWidth(0);
            cells5[2].setBorderWidthBottom(1);
            cells5[2].setPaddingBottom(10);

            cells5[3] = new PdfPCell(new Paragraph(syExamApplyDTO.getExamTime() , getNormalFont()));//单元格内容
            cells5[3].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[3].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[3].setBorderWidth(0);
            cells5[3].setBorderWidthBottom(1);
            cells5[3].setPaddingBottom(10);
            cells5[4] = new PdfPCell(new Paragraph("" , getNormalFont()));//单元格内容
            cells5[4].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells5[4].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells5[4].setBorderWidth(0);
            cells5[4].setBorderWidthBottom(1);
            cells5[4].setPaddingBottom(10);
            //把第五行添加到集合
            listRow.add(row5);


            //行6 考试地址
            PdfPCell cells6[]= new PdfPCell[5];
            PdfPRow row6 = new PdfPRow(cells6);
            //单元格
            cells6[0] = new PdfPCell(new Paragraph("考试地址 :" , getTitleFont()));//单元格内容
            cells6[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居左
            cells6[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[0].setBorderWidth(0);
            cells6[0].setPaddingTop(10);
            cells6[0].setPaddingBottom(10);
            cells6[1] = new PdfPCell(new Paragraph("南京市栖霞区甘家边东 108 号金港科技园二期 03 幢 A 座 5 楼 509 室" , getNormalFont()));//单元格内容
            cells6[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells6[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells6[1].setBorderWidth(0);
            cells6[1].setPaddingTop(10);
            cells6[1].setPaddingBottom(10);
            // 合并单元格式
            cells6[1].setColspan(4);
            //把第一行添加到集合
            listRow.add(row6);

            //行7 考试须知
            PdfPCell cells7[]= new PdfPCell[5];
            PdfPRow row7 = new PdfPRow(cells7);
            cells7[0] = new PdfPCell(new Paragraph("考试须知 :", getTitleFont()));
            cells7[0].setHorizontalAlignment(Element.ALIGN_LEFT);
            cells7[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells7[0].setBorderWidth(0);
            cells7[0].setPaddingBottom(10);

            if (StringUtils.isNotBlank(portalTenantConfigDO.getParamValue())) {
                cells7[1] = new PdfPCell(new Paragraph(String.valueOf(portalTenantConfigDO.getParamValue()), getNormalFont()));
            }
            else{
                cells7[1] = new PdfPCell(new Paragraph("无", getNormalFont()));
            }
            cells7[1].setLeading(10,1);
            cells7[1].setHorizontalAlignment(Element.ALIGN_LEFT);
            cells7[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells7[1].setBorderWidth(0);
            cells7[1].setPaddingBottom(10);

            cells7[1].setColspan(4);
            listRow.add(row7);

            //行8 报名单位
            PdfPCell cells8[]= new PdfPCell[5];
            PdfPRow row8 = new PdfPRow(cells8);
            //单元格
            cells8[0] = new PdfPCell(new Paragraph("报名单位 :" , getTitleFont()));//单元格内容
            cells8[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[0].setBorderWidth(0);
            cells8[0].setPaddingTop(10);
            cells8[0].setPaddingBottom(10);

            cells8[1] = new PdfPCell(new Paragraph(portalUserDTO.getTenantName() , getNormalFont()));//单元格内容
            cells8[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells8[1].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells8[1].setBorderWidth(0);
            cells8[1].setPaddingTop(10);
            cells8[1].setPaddingBottom(10);
            // 合并单元格式
            cells8[1].setColspan(4);
            //把第一行添加到集合
            listRow.add(row8);

            //行9 联系单位
            PdfPCell cells9[]= new PdfPCell[5];
            PdfPRow row9 = new PdfPRow(cells9);
            //单元格
            cells9[0] = new PdfPCell(new Paragraph("联系单位 :" , getTitleFont()));//单元格内容
            cells9[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells9[0].setVerticalAlignment(Element.ALIGN_TOP);//顶部
            cells9[0].setBorderWidth(0);
            cells9[0].setPaddingTop(5);
            cells9[0].setPaddingBottom(5);
            cells9[0].setRowspan(2);

            cells9[1] = new PdfPCell(new Paragraph("机考中心姚老师 025-68362987" , getNormalFont()));//单元格内容
            cells9[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells9[1].setVerticalAlignment(Element.ALIGN_TOP);//顶部
            cells9[1].setBorderWidth(0);
            cells9[1].setPaddingTop(5);
            cells9[1].setPaddingBottom(5);
            // 合并单元格式
            cells9[1].setColspan(4);
            //把第一行添加到集合
            listRow.add(row9);

            //行10 联系单位
            PdfPCell cells10[]= new PdfPCell[5];
            PdfPRow row10 = new PdfPRow(cells10);
            //单元格
            cells10[0] = new PdfPCell(new Paragraph("" , getTitleFont()));//单元格内容
            cells10[0].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells10[0].setVerticalAlignment(Element.ALIGN_TOP);//顶部
            cells10[0].setBorderWidth(0);
            cells10[0].setPaddingTop(5);
            cells10[0].setPaddingBottom(5);

            cells10[1] = new PdfPCell(new Paragraph("微信：18100615459" , getNormalFont()));//单元格内容
            cells10[1].setHorizontalAlignment(Element.ALIGN_LEFT);//水平居中
            cells10[1].setVerticalAlignment(Element.ALIGN_TOP);//顶部
            cells10[1].setBorderWidth(0);
            cells10[1].setPaddingTop(5);
            cells10[1].setPaddingBottom(5);
            // 合并单元格式
            cells10[1].setColspan(4);
            //把第一行添加到集合
            listRow.add(row10);




            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }

    @Override
    public String generalStudentInfo(List<PortalInfoCollectionDTO> portalInfoCollectionDTOList, Long tenantId) {
        // 转成二进制
        String tenantIdToBinaryString = Long.toBinaryString(tenantId) + "0110";
        // 生成的PDF最终保存路径：/yyyy/tenantId/
        String savePdfFolder = generatePdfSavePath + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_DATE_YEAR_FORMAT) + "/" + tenantIdToBinaryString + "/";
        File fileFolder = new File(savePdfFolder);
        if (!fileFolder.exists()) {
            fileFolder.mkdirs();
        }
        // 生成的的PDF文件路径
        String generatePdfFilePath = savePdfFolder + "学生信息名单"+ ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + randomValueUtil.getRandomString(2) +".pdf";
        try {
            //创建文件
            Rectangle rectangle = PageSize.A4;
            // 旋转90度
            rectangle = rectangle.rotate();
            Document document = new Document(rectangle);
            //建立一个书写器
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(generatePdfFilePath));
            //打开文件
            document.open();

            // 7列的表.
            PdfPTable table = new PdfPTable(7);
            table.setWidthPercentage(100); // 宽度100%填充
            table.setSpacingBefore(10f); // 前间距
            table.setSpacingAfter(10f); // 后间距
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            List<PdfPRow> listRow = table.getRows();
            //设置列宽
            float[] columnWidths = { 5f, 10f, 15f, 15f, 15f, 20f, 20f};
            table.setWidths(columnWidths);

            //行1
//             PdfPCell cells1[]= new PdfPCell[7];
//             PdfPRow row1 = new PdfPRow(cells1);
//             //单元格
//             cells1[0] = new PdfPCell(new Paragraph(portalUserDTO.getTenantName() , getHeaderFont()));//单元格内容
//             cells1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
//             cells1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
//             cells1[0].setBorderWidth(0);
// //            cells1[0].setPaddingTop(10);
//             cells1[0].setPaddingBottom(10);
//             // 合并单元格式
//             cells1[0].setColspan(7);
//             //把第一行添加到集合
//             listRow.add(row1);

            //行1
            PdfPCell cells1_1[]= new PdfPCell[7];
            PdfPRow row1_1 = new PdfPRow(cells1_1);
            //单元格
            cells1_1[0] = new PdfPCell(new Paragraph("报名学生信息表", getHeaderFont()));//单元格内容
            cells1_1[0].setHorizontalAlignment(Element.ALIGN_CENTER);//水平居中
            cells1_1[0].setVerticalAlignment(Element.ALIGN_MIDDLE);//垂直居中
            cells1_1[0].setBorderWidth(0);
            cells1_1[0].setPaddingTop(10);
            cells1_1[0].setPaddingBottom(20);
            // 合并单元格式
            cells1_1[0].setColspan(7);
            //把第一行添加到集合
            listRow.add(row1_1);


            //行2
            PdfPCell cells2[]= new PdfPCell[7];
            PdfPRow row2 = new PdfPRow(cells2);
            cells2[0] = new PdfPCell(new Paragraph("序号", getTitleFont()));
            cells2[0].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[0].setPaddingTop(10);
            cells2[0].setPaddingBottom(10);
            cells2[1] = new PdfPCell(new Paragraph("姓名", getTitleFont()));
            cells2[1].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[1].setPaddingTop(10);
            cells2[1].setPaddingBottom(10);
            cells2[2] = new PdfPCell(new Paragraph("学号", getTitleFont()));
            cells2[2].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[2].setPaddingTop(10);
            cells2[2].setPaddingBottom(10);
            cells2[3] = new PdfPCell(new Paragraph("联系电话", getTitleFont()));
            cells2[3].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[3].setPaddingTop(10);
            cells2[3].setPaddingBottom(10);
            cells2[4] = new PdfPCell(new Paragraph("学校", getTitleFont()));
            cells2[4].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[4].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[4].setPaddingTop(10);
            cells2[4].setPaddingBottom(10);
            cells2[5] = new PdfPCell(new Paragraph("学院", getTitleFont()));
            cells2[5].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[5].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[5].setPaddingTop(10);
            cells2[5].setPaddingBottom(10);
            cells2[6] = new PdfPCell(new Paragraph("专业", getTitleFont()));
            cells2[6].setHorizontalAlignment(Element.ALIGN_CENTER);
            cells2[6].setVerticalAlignment(Element.ALIGN_MIDDLE);
            cells2[6].setPaddingTop(10);
            cells2[6].setPaddingBottom(10);
            listRow.add(row2);

            PortalInfoCollectionDTO portalInfoCollectionDTO;
            for (int index = 0; index < portalInfoCollectionDTOList.size(); index ++) {
                portalInfoCollectionDTO = portalInfoCollectionDTOList.get(index);
                PdfPCell infoCollectionCells[] = new PdfPCell[7];
                PdfPRow infoCollectionRow = new PdfPRow(infoCollectionCells);
                infoCollectionCells[0] = new PdfPCell(new Paragraph(String.valueOf(index + 1), getNormalFont()));
                infoCollectionCells[0].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[0].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[0].setPaddingTop(10);
                infoCollectionCells[0].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getUserName())) {
                    infoCollectionCells[1] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getUserName(), getNormalFont()));
                }
                else {
                    infoCollectionCells[1] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[1].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[1].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[1].setPaddingTop(10);
                infoCollectionCells[1].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getStudentNo())) {
                    infoCollectionCells[2] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getStudentNo(), getNormalFont()));
                }
                else {
                    infoCollectionCells[2] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[2].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[2].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[2].setPaddingTop(10);
                infoCollectionCells[2].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getTel())) {
                    infoCollectionCells[3] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getTel(), getNormalFont()));
                }
                else {
                    infoCollectionCells[3] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[3].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[3].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[3].setPaddingTop(10);
                infoCollectionCells[3].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getUniversity())) {
                    infoCollectionCells[4] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getUniversity(), getNormalFont()));
                }
                else {
                    infoCollectionCells[4] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[4].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[4].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[4].setPaddingTop(10);
                infoCollectionCells[4].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getCollege())) {
                    infoCollectionCells[5] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getCollege(), getNormalFont()));
                }
                else {
                    infoCollectionCells[5] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[5].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[5].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[5].setPaddingTop(10);
                infoCollectionCells[5].setPaddingBottom(10);
                if (StringUtils.isNotBlank(portalInfoCollectionDTO.getProfessional())) {
                    infoCollectionCells[6] = new PdfPCell(new Paragraph(portalInfoCollectionDTO.getProfessional(), getNormalFont()));
                }
                else {
                    infoCollectionCells[6] = new PdfPCell(new Paragraph("-", getNormalFont()));
                }
                infoCollectionCells[6].setHorizontalAlignment(Element.ALIGN_CENTER);
                infoCollectionCells[6].setVerticalAlignment(Element.ALIGN_MIDDLE);
                infoCollectionCells[6].setPaddingTop(10);
                infoCollectionCells[6].setPaddingBottom(10);
                listRow.add(infoCollectionRow);
            }

            //把表格添加到文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        }
        catch (DocumentException documentException) {
            logger.error("=========DocumentException:", documentException);
        }
        catch (IOException ioException) {
            logger.error("=========IOException:", ioException);
        }
        return generatePdfFilePath;
    }


}
