package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/20 11:23
 * @Description
 */

@Service("crStudentService")
public class CrStaffServiceImpl implements CrStaffService {

    private Logger logger = LoggerFactory.getLogger(CrStaffServiceImpl.class);

    @Autowired
    public CrStaffMapper crStaffMapper;

    @Autowired
    public PortalUserService portalUserService;

    @Autowired
    public CrStaffExtService crStaffExtService;

    @Autowired
    SequenceService sequenceService;

//    @Autowired
//    public CrCollectionStaffService crCollectionStaffService;
//
//    @Autowired
//    CrCollegeClassGradesService crCollegeClassGradesService;

    @Autowired
    ExcelService excelService;

    @Autowired
    PortalTenantService portalTenantService;

    @Override
    public CrStaffDTO addEntity(CrStaffDTO crStaffDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(crStaffDTO));
        CrStaffDO crStaffDO = new CrStaffDO();
        BeanUtils.copyProperties(crStaffDTO, crStaffDO);
        Integer record = crStaffMapper.checkRepeat(crStaffDO);
        PortalTenantDTO portalTenantDTO =  portalTenantService.findEntity(crStaffDTO.getTenantId());
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long staffId = sequenceService.getSequenceId("PORTAL_STAFF.STAFF_ID_SEQ");
        crStaffDO.setStaffId(staffId);
        crStaffDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        crStaffDO.setVersion(0L);
        crStaffDO.setGraduateInstitutions(portalTenantDTO.getOrgName());
        crStaffDO.setStaffState("0AA");
        record = crStaffMapper.add(crStaffDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);

        PortalUserDTO portalUserDTO = new PortalUserDTO();
        portalUserDTO.setStaffId(staffId);
        portalUserDTO.setRoleId(crStaffDTO.getRoleId());
        portalUserDTO.setUserCode(crStaffDTO.getStaffTel());
        portalUserDTO.setTenantId(crStaffDTO.getTenantId());
        portalUserDTO.setUserName(crStaffDTO.getStaffName());
        portalUserService.addPortalUser(portalUserDTO);

        return crStaffDTO;
    }

    @Override
    public CrStaffDTO addEntityNotUser(CrStaffDTO crStaffDTO) throws BaseException {
        logger.info("===addEntityNotUser:{}", JSON.toJSONString(crStaffDTO));
        CrStaffDO crStaffDO = new CrStaffDO();
        BeanUtils.copyProperties(crStaffDTO, crStaffDO);
        // Integer record = crStaffMapper.checkRepeat(crStaffDO);
        PortalTenantDTO portalTenantDTO =  portalTenantService.findEntity(crStaffDTO.getTenantId());
        // if (record > 0) {
        //     throw new BaseException("repeat.check.fail");
        // }
        Long staffId = sequenceService.getSequenceId("PORTAL_STAFF.STAFF_ID_SEQ");
        crStaffDO.setStaffId(staffId);
        crStaffDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        crStaffDO.setVersion(0L);
        crStaffDO.setGraduateInstitutions(portalTenantDTO.getOrgName());
        crStaffDO.setStaffState("0AA");
        Integer record = crStaffMapper.add(crStaffDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);
        return crStaffDTO;
    }

    @Override
    public int batchAdd(List<CrStaffDTO> crStaffDTOList) throws BaseException {
        if (logger.isInfoEnabled()) {
            logger.info("=======crStaffDTOList:{}", JSON.toJSONString(crStaffDTOList));
        }
        if (CollectionUtils.isEmpty(crStaffDTOList)) {
            return 0;
        }
        // 查询租户对应的调节系数
        PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(crStaffDTOList.get(0).getTenantId());
        Long adjustFactor = portalTenantDTO.getAdjustFactor();

        // 批量检验
        batchAddCheck(crStaffDTOList);

        List<CrStaffDO> crStaffDOList = new ArrayList<>();
        List<PortalUserDTO> portalUserDTOList = new ArrayList<>();
        CrStaffDO crStaffDO;
        int staffRecord;
        int portalUserRecord;
        for (CrStaffDTO crStaffDTO : crStaffDTOList) {
            crStaffDO = ObjectConversion.copy(crStaffDTO, CrStaffDO.class);
            Long staffId = sequenceService.getSequenceId("PORTAL_STAFF.STAFF_ID_SEQ");
            crStaffDO.setStaffId(staffId);
            crStaffDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
            crStaffDO.setVersion(0L);
            crStaffDO.setStaffState("0AA");
            Long comprehensivePoint = 0L;
            if ((null != crStaffDTO.getGradePoint() || null != crStaffDTO.getComprehensiveAbility()) && null != adjustFactor) {
                comprehensivePoint = (crStaffDTO.getGradePoint() * 10 * 10 + crStaffDTO.getComprehensiveAbility() * adjustFactor) / 100;
            }
            crStaffDO.setComprehensivePoint(comprehensivePoint);
            crStaffDOList.add(crStaffDO);

            PortalUserDTO portalUserDTO = new PortalUserDTO();
            portalUserDTO.setStaffId(staffId);
            portalUserDTO.setRoleId(crStaffDTO.getRoleId());
            portalUserDTO.setUserCode(crStaffDTO.getStaffTel());
            portalUserDTO.setTenantId(crStaffDTO.getTenantId());
            portalUserDTO.setUserName(crStaffDTO.getStaffName());
            portalUserDTO.setExcelRowIndex(crStaffDTO.getExcelRowIndex());
            portalUserDTOList.add(portalUserDTO);
        }
        portalUserRecord = portalUserService.batchAdd(portalUserDTOList);
        staffRecord = crStaffMapper.batchAdd(crStaffDOList);
        if (logger.isInfoEnabled()) {
            logger.info("=======batchUser===portalUserRecord:{}", portalUserRecord);
        }
        return staffRecord;
    }

    /**
     * 批量新增检验
     * @param crStaffDTOList
     * @return
     * @throws BaseException
     */
    private boolean batchAddCheck(List<CrStaffDTO> crStaffDTOList) throws BaseException {
        Long tenantId = null;
        for (CrStaffDTO crStaffDTO : crStaffDTOList) {
            if (org.apache.commons.lang3.StringUtils.isBlank(crStaffDTO.getStaffName())) {
                String[] args = {crStaffDTO.getExcelRowIndex(), "学生姓名"};
                throw new BaseException("excel.data.check.cannot.empty", args);
            }
            if (org.apache.commons.lang3.StringUtils.isBlank(crStaffDTO.getStaffTel())) {
                String[] args = {crStaffDTO.getExcelRowIndex(), "学生电话"};
                throw new BaseException("excel.data.check.cannot.empty", args);
            }
            if (null == crStaffDTO.getStaffSort()) {
                String[] args = {crStaffDTO.getExcelRowIndex(), "学生排序"};
                throw new BaseException("excel.data.check.cannot.empty", args);
            }
            if (null == tenantId && null != crStaffDTO.getTenantId()) {
                tenantId = crStaffDTO.getTenantId();
            }
        }
        if (null == tenantId) {
            throw new BaseException("non-empty.validate.fail", "租户标识");
        }

        List<String> staffTelList = crStaffDTOList.stream().map(CrStaffDTO::getStaffTel).collect(Collectors.toList());
        Map qryStaffMap = new HashMap();
        qryStaffMap.put("tenantId", tenantId);
        qryStaffMap.put("staffTelList", staffTelList);
        List<CrStaffDTO> staffDTOList = findList(qryStaffMap);
        if (CollectionUtils.isNotEmpty(staffDTOList)) {
            staffTelList = staffDTOList.stream().map(CrStaffDTO::getStaffTel).collect(Collectors.toList());
            throw new BaseException("excel.data.check.student.tel.repeat", String.join(",", staffTelList));
        }

        return true;
    }

    @Override
    public boolean deleteEntity(Long staffId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(staffId));
        CrStaffDO crStaffDO = new CrStaffDO();
        crStaffDO.setStaffId(staffId);
        crStaffDO = crStaffMapper.findEntity(crStaffDO);
        if (null == crStaffDO) {
            throw new BaseException("not.found");
        }
        Map map = new HashMap();
        map.put("tenantId", crStaffDO.getTenantId());
        map.put("staffId", crStaffDO.getStaffId());
        List<PortalUserDTO> portalUserDTOList = portalUserService.qryEntityList(map);
        if (CollectionUtils.isNotEmpty(portalUserDTOList) && portalUserDTOList.size() == 1) {
            portalUserService.deletePortalUser(portalUserDTOList.get(0).getUserId());
        }
        return crStaffMapper.delEntity(staffId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(CrStaffDTO crStaffDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(crStaffDTO));
        Map paramMap = new HashMap();
        paramMap.put("tenantId", crStaffDTO.getTenantId());
        paramMap.put("staffId", crStaffDTO.getStaffId());
        List<PortalUserDTO> list = portalUserService.qryEntityList(paramMap);
        if (CollectionUtils.isEmpty(list)) {
            throw new BaseException("select.user.not_exist", MapUtils.getString(paramMap, "staffId"));
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.user.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
            throw new BaseException("select.user.no_the_only", MapUtils.getString(paramMap, "staffId"));
        }
        PortalUserDTO portalUserDTO = new PortalUserDTO();
        BeanUtils.copyProperties(list.get(0), portalUserDTO);
        portalUserDTO.setRoleId(crStaffDTO.getRoleId());
        if (StringUtils.isBlank(crStaffDTO.getExt())) {
            portalUserDTO.setUserCode(crStaffDTO.getStaffTel());
        }
        portalUserDTO.setUserName(crStaffDTO.getStaffName());
        Integer record = portalUserService.updatePortalUser(portalUserDTO);
        if (record <= 0) {
            throw new BaseException("update.user.failed");
        }
        CrStaffDO crStaffDO = new CrStaffDO();
        if (StringUtils.isNotBlank(crStaffDTO.getExt()) && crStaffDTO.getExt().equals("Y")) {
            Map map = new HashMap();
            map.put("tenantId", crStaffDTO.getTenantId());
            map.put("staffId", crStaffDTO.getStaffId());
            if (CollectionUtils.isNotEmpty(crStaffExtService.findList(map))) {
                crStaffExtService.deleteEntityByStaffId(crStaffDTO.getStaffId());
            }
            if (crStaffDTO.getCrStaffExtDTOList() != null) {
                for (CrStaffExtDTO crStaffExtDTO : crStaffDTO.getCrStaffExtDTOList()) {
                    crStaffExtDTO.setStaffId(crStaffDTO.getStaffId());
                    crStaffExtService.addEntity(crStaffExtDTO);
                }
            }
        }
        BeanUtils.copyProperties(crStaffDTO, crStaffDO);
        return crStaffMapper.update(crStaffDO);
    }

    @Override
    public CrStaffDTO findEntity(Long staffId) throws BaseException {
        logger.info("findEntity");
        CrStaffDO crStaffDO = new CrStaffDO();
        crStaffDO.setStaffId(staffId);

        crStaffDO = crStaffMapper.findEntity(crStaffDO);
        if (null == crStaffDO) {
            return null;
        }
        CrStaffDTO crStaffDTO = new CrStaffDTO();
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);
        crStaffDTO.setEnglishLevelName(EnglishLevelEnum.getEnglishLevelEnum(crStaffDTO.getEnglishLevel()).getDescribe());
        crStaffDTO.setEducation(EducationEnum.getEducationEnum(crStaffDTO.getEducation()).getDescribe());
        setExtList(crStaffDTO);
        return crStaffDTO;
    }

    private void setExtList(CrStaffDTO crStaffDTO) throws BaseException {
        Map paraMap = new HashMap();
        paraMap.put("staffId", crStaffDTO.getStaffId());
        paraMap.put("currentPage", 1);
        paraMap.put("pageSize", 1000);

        List<CrStaffExtDTO> crExtList = crStaffExtService.findList(paraMap);
        if (CollectionUtils.isEmpty(crExtList)) {
            crStaffDTO.setCrStaffExtDTOList(new ArrayList<>());
        }
        else {
            crStaffDTO.setCrStaffExtDTOList(crExtList);
        }
    }

    @Override
    public List<CrStaffDTO> findList(Map map) throws BaseException {
        List<CrStaffDTO> dtoList = new ArrayList<>();
        List<CrStaffDO> doList = crStaffMapper.findCrStaffList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, CrStaffDTO.class);
        }
//        //查询简历收藏状态
//        String qryCollection = MapUtils.getString(map, "qryCollection");
//        if (StringUtils.isNotBlank(qryCollection) && ("Y").equals(qryCollection)) {
//            for (CrStaffDTO crStaffDTO : dtoList) {
//                Map hashMap = new HashMap();
//                hashMap.put("tenantId", crStaffDTO.getTenantId());
//                hashMap.put("staffId", crStaffDTO.getStaffId());
//                hashMap.put("enterpriseId", MapUtils.getString(map, "enterpriseId"));
//                List<CrCollectionStaffDTO> crCollectionStaffDTOList = crCollectionStaffService.getEntityList(hashMap);
//                if (CollectionUtils.isEmpty(crCollectionStaffDTOList)) {
//                    crStaffDTO.setCollectionStaff("N");
//                    crStaffDTO.setInviteStaff("N");
//                }
//                else if (crCollectionStaffDTOList.size() == 1) {
//                    crStaffDTO.setCollectionStaff(crCollectionStaffDTOList.get(0).getCollectionStaff());
//                    crStaffDTO.setInviteStaff(crCollectionStaffDTOList.get(0).getInviteStaff());
//                }
//            }
//        }
        return dtoList;
    }

    @Override
    public PageInfo<CrStaffDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<CrStaffDTO> dtoList = findList(map);
        Integer totalRecord = crStaffMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<CrStaffDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<CrStaffDTO> findStudentList(Map map) throws BaseException {
        List<CrStaffDTO> dtoList = new ArrayList<>();
        List<CrStaffDO> doList = crStaffMapper.findCrStudentList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, CrStaffDTO.class);
        }
        //查询简历收藏状态
        String qryCollection = MapUtils.getString(map, "qryCollection");
        if (StringUtils.isNotBlank(qryCollection) && ("Y").equals(qryCollection)) {
            for (CrStaffDTO crStaffDTO : dtoList) {
                Map hashMap = new HashMap();
                hashMap.put("tenantId", crStaffDTO.getTenantId());
                hashMap.put("staffId", crStaffDTO.getStaffId());
                hashMap.put("enterpriseId", MapUtils.getString(map, "enterpriseId"));
//                List<CrCollectionStaffDTO> crCollectionStaffDTOList = crCollectionStaffService.getEntityList(hashMap);
//                if (CollectionUtils.isEmpty(crCollectionStaffDTOList)) {
//                    crStaffDTO.setCollectionStaff("N");
//                    crStaffDTO.setInviteStaff("N");
//                }
//                else if (crCollectionStaffDTOList.size() == 1) {
//                    crStaffDTO.setCollectionStaff(crCollectionStaffDTOList.get(0).getCollectionStaff());
//                    crStaffDTO.setInviteStaff(crCollectionStaffDTOList.get(0).getInviteStaff());
//                }
            }
        }
        return dtoList;
    }

    @Override
    public PageInfo<CrStaffDTO> findStudentEntityList(Map map) throws BaseException {
        logger.info("findStudentEntityList");
        List<CrStaffDTO> dtoList = findStudentList(map);
        Integer totalRecord = crStaffMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<CrStaffDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

//    @Override
//    public List<CrStaffDTO> excelTransformList(String excelFilePath, Long classId, Long tenantId) throws BaseException {
//        Sheet sheet = excelService.getExcelSheet(excelFilePath, 0);
//        List<CrStaffDTO> crStaffDTOList = new ArrayList<>();
//        CrStaffDTO crStaffDTO;
//        DataFormatter formatter = new DataFormatter();
//
//        // 查询班级对应的角色
//        CrCollegeClassGradesDTO crCollegeClassGradesDTO = crCollegeClassGradesService.findEntity(classId);
//        Long roleId = crCollegeClassGradesDTO.getRoleId();
//        int rowIndex = 0;
//        for (Row row : sheet) {
//            rowIndex++;
//            if (rowIndex < 5) {
//                continue;
//            }
//            crStaffDTO = new CrStaffDTO();
//            crStaffDTO.setClassId(classId);
//            crStaffDTO.setTenantId(tenantId);
//            crStaffDTO.setRoleId(roleId);
//            crStaffDTO.setComprehensiveAbility(0L);
//            crStaffDTO.setStaffSort(0F);
//            for (Cell cell : row) {
//                //通过获取单元格值并应用任何数据格式（Date，0.00，1.23e9，$ 1.23等），获取单元格中显示的文本
//                String text = formatter.formatCellValue(cell);
//
//                CellReference cellRef = new CellReference(row.getRowNum(), cell.getColumnIndex());
//
//                if (cellRef.getCol() == 0) {
//                    crStaffDTO.setExcelRowIndex(String.valueOf(row.getRowNum() + 1));
//                }
//                if (cellRef.getCol() == 1) {
//                    crStaffDTO.setStaffName(text);
//                }
//                else if (cellRef.getCol() == 2) {
//                    crStaffDTO.setStaffTel(text);
//                }
//                else if (cellRef.getCol() == 3) {
//                    if (CoreUtils.isNumeric(text)) {
//                        crStaffDTO.setGradePoint((long) (Double.valueOf(text) * 10 * 10));
//                    }
//                }
//                else if (cellRef.getCol() == 4) {
//                    crStaffDTO.setPersonalHonor(text);
//
//                }
//                else if (cellRef.getCol() == 5) {
//                    crStaffDTO.setCollegeEvaluation(text);
//                }
//            }
//            crStaffDTOList.add(crStaffDTO);
//        }
//        return crStaffDTOList;
//    }

    @Override
    public List<EnglishLevelDTO> findEnglishLevelList(Map map) throws BaseException {
        List<EnglishLevelDTO> englishLevelDTOList = new ArrayList<>();
        EnglishLevelDTO a = new EnglishLevelDTO();
        a.setLevelId(0L);
        a.setEnglishLevel("N");
        englishLevelDTOList.add(a);

        EnglishLevelDTO b = new EnglishLevelDTO();
        b.setLevelId(1L);
        b.setEnglishLevel("4");
        englishLevelDTOList.add(b);

        EnglishLevelDTO c = new EnglishLevelDTO();
        c.setLevelId(2L);
        c.setEnglishLevel("5");
        englishLevelDTOList.add(c);

        EnglishLevelDTO d = new EnglishLevelDTO();
        d.setLevelId(3L);
        d.setEnglishLevel("6");
        englishLevelDTOList.add(d);

        EnglishLevelDTO e = new EnglishLevelDTO();
        e.setLevelId(4L);
        e.setEnglishLevel("9");
        englishLevelDTOList.add(e);

        for (EnglishLevelDTO englishLevelDTO : englishLevelDTOList) {
            englishLevelDTO.setEnglishLevelName(EnglishLevelEnum.getEnglishLevelEnum(englishLevelDTO.getEnglishLevel()).getDescribe());
        }

        return englishLevelDTOList;
    }

    @Override
    public EnglishLevelDTO findEnglishLevelByName(Map map) throws BaseException {
        List<EnglishLevelDTO> englishLevelDTOList = findEnglishLevelList(map);
        EnglishLevelDTO englishLevelDTO = new EnglishLevelDTO();
        for (EnglishLevelDTO englishLevelDTO1 : englishLevelDTOList) {
            if (englishLevelDTO1.getEnglishLevelName().equals(MapUtils.getString(map, "englishLevelName"))) {
                englishLevelDTO = englishLevelDTO1;
            }
        }

        return englishLevelDTO;
    }

}
