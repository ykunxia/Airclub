package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.airclub.util.PDFUtils;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Api(tags = "生成PDF文件")
@RestController
@RequestMapping("/generate/pdf")
public class GeneratePDFController {
    Logger logger = LoggerFactory.getLogger(GeneratePDFController.class);

    // 生成pdf文件保存路径
    @Value("${generate.pdf.save.path:}")
    private String generatePdfSavePath;

    // pdf文件生成路径
    @Value("${generate.pdf.read.path:}")
    private String generatePdfReadPath;

    @Value("${image.upload.repository}")
    private String imagePdfSavePath;

    @Value("${image.upload.read.path}")
    private String imagePdfReadPath;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @Autowired
    GeneratePDFService generatePDFService;


    @Autowired
    private SyDailyService syDailyService;

    @Autowired
    private SyHarvestService syHarvestService;

    @Autowired
    private SyPromotionPlanService syPromotionPlanService;

    @Autowired
    private CrStaffService crStaffService;

    @Autowired
    private SyExamApplyService syExamApplyService;

    @Autowired
    private PortalTenantService portalTenantService;

    @Autowired
    private PortalInfoCollectionService portalInfoCollectionService;


    @ApiOperation("我的日报导出")
    @RequestMapping(value = "daily", method = RequestMethod.POST)
    public RetResult exportDaily(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyDailyDTO> syDailyDTOPageInfo = syDailyService.findEntityList(paramsMap);
        List<SyDailyDTO> syDailyDTOList = syDailyDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syDailyDTOPageInfo.getTotalPage();
        if (syDailyDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syDailyDTOPageInfo = syDailyService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syDailyDTOPageInfo.getDataList())) {
                    syDailyDTOList.addAll(syDailyDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syDailyDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = syDailyDTOList.get(syDailyDTOList.size() - 1).getDailyDate();
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalDaily(syDailyDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("日报查询导出")
    @RequestMapping(value = "daily_query", method = RequestMethod.POST)
    public RetResult exportDailyQuery(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyDailyDTO> syDailyDTOPageInfo = syDailyService.findEntityList(paramsMap);
        List<SyDailyDTO> syDailyDTOList = syDailyDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syDailyDTOPageInfo.getTotalPage();
        if (syDailyDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syDailyDTOPageInfo = syDailyService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syDailyDTOPageInfo.getDataList())) {
                    syDailyDTOList.addAll(syDailyDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syDailyDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = syDailyDTOList.get(syDailyDTOList.size() - 1).getDailyDate();
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalDailyQuery(syDailyDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @ApiOperation("我的收获导出")
    @RequestMapping(value = "harvest", method = RequestMethod.POST)
    public RetResult exportHarvest(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyHarvestDTO> syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
        List<SyHarvestDTO> syHarvestDTOList = syHarvestDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syHarvestDTOPageInfo.getTotalPage();
        if (syHarvestDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syHarvestDTOPageInfo.getDataList())) {
                    syHarvestDTOList.addAll(syHarvestDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syHarvestDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = sdf.format(syHarvestDTOList.get(syHarvestDTOList.size() - 1).getGmtCreated());
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalHarvest(syHarvestDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("收获查询导出")
    @RequestMapping(value = "harvest_query", method = RequestMethod.POST)
    public RetResult exportHarvestQuery(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyHarvestDTO> syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
        List<SyHarvestDTO> syHarvestDTOList = syHarvestDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syHarvestDTOPageInfo.getTotalPage();
        if (syHarvestDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syHarvestDTOPageInfo.getDataList())) {
                    syHarvestDTOList.addAll(syHarvestDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syHarvestDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = sdf.format(syHarvestDTOList.get(syHarvestDTOList.size() - 1).getGmtCreated());
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalHarvestQuery(syHarvestDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("收获圈导出")
    @RequestMapping(value = "harvest_circle", method = RequestMethod.POST)
    public RetResult exportHarvestCircle(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyHarvestDTO> syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
        List<SyHarvestDTO> syHarvestDTOList = syHarvestDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syHarvestDTOPageInfo.getTotalPage();
        if (syHarvestDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syHarvestDTOPageInfo = syHarvestService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syHarvestDTOPageInfo.getDataList())) {
                    syHarvestDTOList.addAll(syHarvestDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syHarvestDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = sdf.format(syHarvestDTOList.get(syHarvestDTOList.size() - 1).getGmtCreated());
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalHarvestCircle(syHarvestDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }


    @ApiOperation("提升计划导出")
    @RequestMapping(value = "promotion_plan", method = RequestMethod.POST)
    public RetResult exportPromotionPlan(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyPromotionPlanDTO> syPromotionPlanDTOPageInfo = syPromotionPlanService.findEntityList(paramsMap);
        List<SyPromotionPlanDTO> syPromotionPlanDTOList = syPromotionPlanDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syPromotionPlanDTOPageInfo.getTotalPage();
        if (syPromotionPlanDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syPromotionPlanDTOPageInfo = syPromotionPlanService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syPromotionPlanDTOPageInfo.getDataList())) {
                    syPromotionPlanDTOList.addAll(syPromotionPlanDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syPromotionPlanDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = sdf.format(syPromotionPlanDTOList.get(syPromotionPlanDTOList.size() - 1).getGmtCreated());
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalPromotionPlan(syPromotionPlanDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("计划查询导出")
    @RequestMapping(value = "promotion_plan_query", method = RequestMethod.POST)
    public RetResult exportPromotionPlanQuery(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        String qryStartTime = null;
        if (StringUtils.isNotEmpty(MapUtils.getString(paramsMap,"qryStartTime"))) {
            qryStartTime = MapUtils.getString(paramsMap,"qryStartTime");
        }
        PageInfo<SyPromotionPlanDTO> syPromotionPlanDTOPageInfo = syPromotionPlanService.findEntityList(paramsMap);
        List<SyPromotionPlanDTO> syPromotionPlanDTOList = syPromotionPlanDTOPageInfo.getDataList();
        // 总共多少页
        int totalPage = syPromotionPlanDTOPageInfo.getTotalPage();
        if (syPromotionPlanDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                syPromotionPlanDTOPageInfo = syPromotionPlanService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(syPromotionPlanDTOPageInfo.getDataList())) {
                    syPromotionPlanDTOList.addAll(syPromotionPlanDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(syPromotionPlanDTOList)) {
            if (!StringUtils.isNotEmpty(qryStartTime)) {
                qryStartTime = sdf.format(syPromotionPlanDTOList.get(syPromotionPlanDTOList.size() - 1).getGmtCreated());
            }
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalPromotionPlanQuery(syPromotionPlanDTOList, qryStartTime);
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

    @ApiOperation("我的简历")
    @RequestMapping(value = "student_my_inter_view", method = RequestMethod.POST)
    public RetResult exportStudentMyInterViewList(HttpServletRequest request) throws BaseException, ParseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        CrStaffDTO crStaffDTO = new CrStaffDTO();
//        PortalTenantDTO portalTenantDTO = new PortalTenantDTO();
//        portalTenantDTO = portalTenantService.findEntity(MapUtils.getLong(paramsMap,"tenantId"));
//        Long adjustFactor = portalTenantDTO.getAdjustFactor();
        crStaffDTO = crStaffService.findEntity(MapUtils.getLong(paramsMap,"staffId"));
//        Double comprehensivePoint = (Double.valueOf(crStaffDTO.getGradePoint() * adjustFactor + crStaffDTO.getComprehensiveAbility() * (100 - adjustFactor)) /10000);
        if (null != crStaffDTO) {
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalStudentMyInterView(crStaffDTO);
//            generatePdfFilePath = "/Users/liminzhi/tmp/generate_pdf/10100110/20210117/发货单2021011711.pdf";
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }


    @ApiOperation("准考证")
    @RequestMapping(value = "exam_ticket", method = RequestMethod.POST)
    public RetResult exportExamTicketList(HttpServletRequest request) throws Exception {
        Map paramsMap = ServletUtil.getArrayParams(request);
        SyExamApplyDTO syExamApplyDTO = new SyExamApplyDTO();
//        PortalTenantDTO portalTenantDTO = new PortalTenantDTO();
//        portalTenantDTO = portalTenantService.findEntity(MapUtils.getLong(paramsMap,"tenantId"));
//        Long adjustFactor = portalTenantDTO.getAdjustFactor();
        syExamApplyDTO = syExamApplyService.findEntity(MapUtils.getLong(paramsMap,"applyId"));
//        Double comprehensivePoint = (Double.valueOf(crStaffDTO.getGradePoint() * adjustFactor + crStaffDTO.getComprehensiveAbility() * (100 - adjustFactor)) /10000);
        if (null != syExamApplyDTO) {
            // 生成的的PDF文件路径
            String generatePdfFilePath = generatePDFService.generalExamTicket(syExamApplyDTO);
//            generatePdfFilePath = "/Users/liminzhi/tmp/generate_pdf/10100110/20210117/发货单2021011711.pdf";


                String filePath = generatePdfFilePath;
                List<String> imagePathList = PDFUtils.pdf2Pic(filePath, imagePdfSavePath + "/pdf_image/", syExamApplyDTO.getExamPersonName() + "准考证", 2.5F, 0F);
                logger.info("========imagePathList:{}", JSON.toJSONString(imagePathList));
                String imagePath = imagePathList.get(0);
                imagePath = imagePath.replaceAll("\\\\" , "/");
                imagePath = imagePath.replace(imagePdfSavePath, imagePdfReadPath);
                return RetResponse.makeOKRsp(imagePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

    @ApiOperation("网络报名学生信息导出")
    @RequestMapping(value = "student_info", method = RequestMethod.POST)
    public RetResult exportStudentInfo(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        paramsMap.put("pageSize", 1000);
        paramsMap.put("currentPage", 1);
        PageInfo<PortalInfoCollectionDTO> portalInfoCollectionDTOPageInfo = portalInfoCollectionService.findEntityList(paramsMap);
        List<PortalInfoCollectionDTO> portalInfoCollectionDTOList = portalInfoCollectionDTOPageInfo.getDataList();

        Comparator<PortalInfoCollectionDTO> byUniversitySort = Comparator.comparing(PortalInfoCollectionDTO::getUniversity);
        Comparator<PortalInfoCollectionDTO> byCollegeSort = Comparator.comparing(PortalInfoCollectionDTO::getCollege);
        Comparator<PortalInfoCollectionDTO> byProfessionalSort = Comparator.comparing(PortalInfoCollectionDTO::getProfessional);
        // 先按学校正序->学院正序->专业正序
        portalInfoCollectionDTOList.sort(byUniversitySort.thenComparing(byCollegeSort).thenComparing(byProfessionalSort));
        // 总共多少页
        int totalPage = portalInfoCollectionDTOPageInfo.getTotalPage();
        if (portalInfoCollectionDTOPageInfo.getTotalPage() > 1) {
            for (int currentPage = 2; currentPage <= totalPage; currentPage++) {
                paramsMap.put("currentPage", currentPage);
                portalInfoCollectionDTOPageInfo = portalInfoCollectionService.findEntityList(paramsMap);
                if (CollectionUtils.isNotEmpty(portalInfoCollectionDTOPageInfo.getDataList())) {
                    portalInfoCollectionDTOList.addAll(portalInfoCollectionDTOPageInfo.getDataList());
                }
            }
        }
        if (CollectionUtils.isNotEmpty(portalInfoCollectionDTOList)) {
            String generatePdfFilePath = generatePDFService.generalStudentInfo(portalInfoCollectionDTOList, MapUtils.getLong(paramsMap, "tenantId"));
            generatePdfFilePath = generatePdfFilePath.replace(generatePdfSavePath, generatePdfReadPath);
            return RetResponse.makeOKRsp(generatePdfFilePath);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }

}
