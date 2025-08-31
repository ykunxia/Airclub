//package com.airclub.service.impl;
//
//import com.airclub.core.ret.BaseException;
//import com.airclub.domain.PortalEnterpriseDO;
//import com.airclub.mapper.PortalEnterpriseMapper;
//import com.airclub.model.*;
//import com.airclub.result.obj.PageInfo;
//import com.airclub.service.*;
//import com.airclub.spring.SpringContext;
//import com.airclub.util.ACDateUtils;
//import com.airclub.util.ObjectConversion;
//import com.alibaba.fastjson.JSON;
//import org.apache.commons.collections.CollectionUtils;
//import org.apache.commons.collections.MapUtils;
//import org.apache.commons.lang3.StringUtils;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.util.CellReference;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Component
//public class PortalEnterpriseServiceImpl implements PortalEnterpriseService {
//    private Logger logger = LoggerFactory.getLogger(PortalEnterpriseServiceImpl.class);
//
//    @Autowired
//    public PortalEnterpriseMapper portalEnterpriseMapper;
//
//    @Autowired
//    SequenceService sequenceService;
//
//    @Autowired
//    ExcelService excelService;
//
//    @Autowired
//    PortalTenantService portalTenantService;
//
//    @Autowired
////    CrHiringPositionService crHiringPositionService;
//
//    @Override
//    public PortalEnterpriseDTO addEntity(PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException {
//        logger.info("===addEntity:{}", JSON.toJSONString(portalEnterpriseDTO));
//        PortalEnterpriseDO portalEnterpriseDO = new PortalEnterpriseDO();
//        BeanUtils.copyProperties(portalEnterpriseDTO, portalEnterpriseDO);
//        if (null != portalEnterpriseDTO.getOperateTenantId()) {
//            portalEnterpriseDO.setTenantId(portalEnterpriseDTO.getOperateTenantId());
//        }
//        Integer record = portalEnterpriseMapper.checkRepeat(portalEnterpriseDO);
//        if (record > 0) {
//            throw new BaseException("repeat.check.fail");
//        }
//        Long enterpriseId = sequenceService.getSequenceId("PORTAL_TENANT_ENTERPRISE.ENTERPRISE_ID_SEQ");
//        portalEnterpriseDO.setEnterpriseId(enterpriseId);
//        portalEnterpriseDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
//        portalEnterpriseDO.setVersion(0L);
//        portalEnterpriseDO.setEnterpriseState("0AA");
//        record = portalEnterpriseMapper.add(portalEnterpriseDO);
//        if (null == record || record <= 0) {
//            return null;
//        }
//        BeanUtils.copyProperties(portalEnterpriseDO, portalEnterpriseDTO);
//        return portalEnterpriseDTO;
//    }
//
//    @Override
//    public int batchAdd(List<PortalEnterpriseDTO> portalEnterpriseDTOList) throws BaseException {
//        if (logger.isInfoEnabled()) {
//            logger.info("=======portalEnterpriseDTOList:{}", JSON.toJSONString(portalEnterpriseDTOList));
//        }
//        if (CollectionUtils.isEmpty(portalEnterpriseDTOList)) {
//            return 0;
//        }
//
//        // 批量检验
//        batchAddCheck(portalEnterpriseDTOList);
//
//        List<PortalEnterpriseDO> portalEnterpriseDOList = new ArrayList<>();
//        PortalEnterpriseDO portalEnterpriseDO;
//        int portalEnterpriseRecord;
//        for (PortalEnterpriseDTO portalEnterpriseDTO : portalEnterpriseDTOList) {
//            portalEnterpriseDO = ObjectConversion.copy(portalEnterpriseDTO, PortalEnterpriseDO.class);
//            Long enterpriseId = sequenceService.getSequenceId("PORTAL_TENANT_ENTERPRISE.ENTERPRISE_ID_SEQ");
//            portalEnterpriseDO.setEnterpriseId(enterpriseId);
//            portalEnterpriseDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
//            portalEnterpriseDO.setVersion(0L);
//            portalEnterpriseDO.setEnterpriseState("0AA");
//            portalEnterpriseDOList.add(portalEnterpriseDO);
//
//        }
//        portalEnterpriseRecord = portalEnterpriseMapper.batchAdd(portalEnterpriseDOList);
//        return portalEnterpriseRecord;
//    }
//
//    /**
//     * 批量新增检验
//     * @param portalEnterpriseDTOList
//     * @return
//     * @throws BaseException
//     */
//    private boolean batchAddCheck(List<PortalEnterpriseDTO> portalEnterpriseDTOList) throws BaseException {
//        Long tenantId = null;
//        for (PortalEnterpriseDTO portalEnterpriseDTO : portalEnterpriseDTOList) {
//            if (org.apache.commons.lang3.StringUtils.isBlank(portalEnterpriseDTO.getEnterpriseName())) {
//                String[] args = {portalEnterpriseDTO.getExcelRowIndex(), "企业名称"};
//                throw new BaseException("excel.data.check.cannot.empty", args);
//            }
//            if (null == tenantId && null != portalEnterpriseDTO.getTenantId()) {
//                tenantId = portalEnterpriseDTO.getTenantId();
//            }
//        }
//        if (null == tenantId) {
//            throw new BaseException("non-empty.validate.fail", "租户标识");
//        }
//
//        List<String> enterpriseNameList = portalEnterpriseDTOList.stream().map(PortalEnterpriseDTO::getEnterpriseName).collect(Collectors.toList());
//        Map qryEnterpriseMap = new HashMap();
//        qryEnterpriseMap.put("tenantId", tenantId);
//        qryEnterpriseMap.put("enterpriseNameList", enterpriseNameList);
//        List<PortalEnterpriseDTO> portalEnterpriseList = getEntityList(qryEnterpriseMap);
//        if (CollectionUtils.isNotEmpty(portalEnterpriseList)) {
//            enterpriseNameList = portalEnterpriseList.stream().map(PortalEnterpriseDTO::getEnterpriseName).collect(Collectors.toList());
//            throw new BaseException("excel.data.check.enterprise.name.repeat", String.join(",", enterpriseNameList));
//        }
//
//        return true;
//    }
//
//    @Override
//    public boolean deleteEntity(Long enterpriseId) throws BaseException {
//        logger.info("deleteEntity:{}", JSON.toJSONString(enterpriseId));
//        PortalEnterpriseDO portalEnterpriseDO = new PortalEnterpriseDO();
//        portalEnterpriseDO.setEnterpriseId(enterpriseId);
//        portalEnterpriseDO = portalEnterpriseMapper.findEntity(portalEnterpriseDO);
//        if (null == portalEnterpriseDO) {
//            throw new BaseException("not.found");
//        }
//        return portalEnterpriseMapper.delEntity(enterpriseId) == 1 ? true : false;
//    }
//
//    @Override
//    public Integer updateEntity(PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException {
//        logger.info("updateEntity:{}", JSON.toJSONString(portalEnterpriseDTO));
//        PortalEnterpriseDO portalEnterpriseDO = new PortalEnterpriseDO();
//        if (null == findEntity(portalEnterpriseDTO.getEnterpriseId())) {
//            throw new BaseException("not.found");
//        }
//        if (null != portalEnterpriseDTO.getOperateTenantId()) {
//            portalEnterpriseDTO.setTenantId(portalEnterpriseDTO.getOperateTenantId());
//        }
//        BeanUtils.copyProperties(portalEnterpriseDTO, portalEnterpriseDO);
//        if (StringUtils.isNotEmpty(portalEnterpriseDO.getEnterpriseName())) {
//            Map map = new HashMap();
//            map.put("tenantId", portalEnterpriseDO.getTenantId());
//            map.put("enterpriseName", portalEnterpriseDO.getEnterpriseName());
//            List<PortalEnterpriseDO> doList = portalEnterpriseMapper.findPortalEnterpriseList(map);
//            if (CollectionUtils.isNotEmpty(doList)) {
//                List filterList = doList.stream().filter(obj -> obj.getEnterpriseId().longValue() != portalEnterpriseDO.getEnterpriseId().longValue()).collect(Collectors.toList());
//                if (CollectionUtils.isNotEmpty(filterList)) {
//                    throw new BaseException("same.name.validate.fail", portalEnterpriseDO.getEnterpriseName());
//                }
//            }
//        }
//        return portalEnterpriseMapper.update(portalEnterpriseDO);
//    }
//
//    @Override
//    public PortalEnterpriseDTO findEntity(Long enterpriseId) throws BaseException {
//        logger.info("findEntity");
//        PortalEnterpriseDO portalEnterpriseDO = new PortalEnterpriseDO();
//        portalEnterpriseDO.setEnterpriseId(enterpriseId);
//        portalEnterpriseDO = portalEnterpriseMapper.findEntity(portalEnterpriseDO);
////        Map map = new HashMap();
////        map.put("enterpriseId", enterpriseId);
////        map.put("tenantId",portalEnterpriseDO.getTenantId());
////        List<CrHiringPositionDTO> crHiringPositionDTOList = crHiringPositionService.getEntityList(map);
////        if (null == portalEnterpriseDO) {
////            return null;
////        }
//        PortalEnterpriseDTO portalEnterpriseDTO = new PortalEnterpriseDTO();
//        BeanUtils.copyProperties(portalEnterpriseDO, portalEnterpriseDTO);
//        portalEnterpriseDTO.setPositionNumber(0);
////        if (CollectionUtils.isNotEmpty(crHiringPositionDTOList)){
////            portalEnterpriseDTO.setCrHiringPositionDTOList(crHiringPositionDTOList);
////            portalEnterpriseDTO.setPositionNumber(crHiringPositionDTOList.size());
////        }
//        return portalEnterpriseDTO;
//    }
//
//    @Override
//    public List<PortalEnterpriseDTO> getEntityList(Map map) throws BaseException {
//        if (null != map.get("operateTenantId")) {
//            map.put("tenantId", map.get("operateTenantId"));
//        }
//        List<PortalEnterpriseDTO> dtoList = new ArrayList<>();
//        List<PortalEnterpriseDO> doList = portalEnterpriseMapper.findPortalEnterpriseList(map);
//        if (CollectionUtils.isNotEmpty(doList)) {
//            PortalEnterpriseDTO portalEnterpriseDTO;
//            for (PortalEnterpriseDO portalEnterpriseDO : doList) {
//                portalEnterpriseDTO = new PortalEnterpriseDTO();
//                BeanUtils.copyProperties(portalEnterpriseDO, portalEnterpriseDTO);
//                dtoList.add(portalEnterpriseDTO);
//            }
//        }
//        return dtoList;
//    }
//
//    @Override
//    public PortalEnterpriseDTO findEntityByName(Map map) throws BaseException {
//        List<PortalEnterpriseDO> list = portalEnterpriseMapper.findPortalEnterpriseList(map);
//        if (CollectionUtils.isEmpty(list)) {
//            throw new BaseException("select.enterprise.not_exist", MapUtils.getString(map, "enterpriseName"));
//        }
//        if (list.size() > 1) {
//            ThreadI18NMessage threadI18NMessage;
//            String i18nMessage;
//            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
//            i18nMessage = threadI18NMessage.getMessage("select.enterprise.no_the_only");
//            logger.error("=======ERROR=={}, {}", i18nMessage, map);
//            throw new BaseException("select.enterprise.no_the_only", MapUtils.getString(map, "enterpriseName"));
//        }
//        PortalEnterpriseDTO portalEnterpriseDTO = new PortalEnterpriseDTO();
//        BeanUtils.copyProperties(list.get(0), portalEnterpriseDTO);
//        return portalEnterpriseDTO;
//    }
//
//    @Override
//    public PageInfo<PortalEnterpriseDTO> findEntityList(Map map) throws BaseException {
//        if (null != map.get("operateTenantId")) {
//            map.put("tenantId", map.get("operateTenantId"));
//        }
//        logger.info("findEntityList");
//        List<PortalEnterpriseDTO> dtoList = getEntityList(map);
//        Integer totalRecord = portalEnterpriseMapper.findCount(map);
//        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
//        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
//        PageInfo<PortalEnterpriseDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
//        pageInfo.setDataList(dtoList);
//        return pageInfo;
//    }
//
//    @Override
//    public List<PortalEnterpriseDTO> excelTransformList(String excelFilePath, Long roleId, Long tenantId) throws BaseException {
//        Sheet sheet = excelService.getExcelSheet(excelFilePath, 0);
//        List<PortalEnterpriseDTO> portalEnterpriseDTOList = new ArrayList<>();
//        DataFormatter formatter = new DataFormatter();
//
//        // 查询企业对应的角色
//        int rowIndex = 0;
//        for (Row row : sheet) {
//            rowIndex++;
//            if (rowIndex < 5) {
//                continue;
//            }
//            PortalEnterpriseDTO portalEnterpriseDTO = new PortalEnterpriseDTO();
//            portalEnterpriseDTO.setTenantId(tenantId);
//            portalEnterpriseDTO.setRoleId(roleId);
//            portalEnterpriseDTO.setEnterpriseSort(0F);
//            for (Cell cell : row) {
//                //通过获取单元格值并应用任何数据格式（Date，0.00，1.23e9，$ 1.23等），获取单元格中显示的文本
//                String text = formatter.formatCellValue(cell);
//
//                CellReference cellRef = new CellReference(row.getRowNum(), cell.getColumnIndex());
//
//                if (cellRef.getCol() == 0) {
//                    portalEnterpriseDTO.setExcelRowIndex(String.valueOf(row.getRowNum() + 1));
//                }
//                if (cellRef.getCol() == 1) {
//                    portalEnterpriseDTO.setEnterpriseName(text);
//                }
//                else if (cellRef.getCol() == 2) {
//                    portalEnterpriseDTO.setEnterpriseIntroduction(text);
//                }
//            }
//            portalEnterpriseDTOList.add(portalEnterpriseDTO);
//        }
//        return portalEnterpriseDTOList;
//    }
//}
