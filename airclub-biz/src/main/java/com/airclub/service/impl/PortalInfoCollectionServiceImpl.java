package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.domain.PortalInfoCollectionDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.mapper.PortalInfoCollectionMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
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

@Service("PortalInfoCollectionService")

public class PortalInfoCollectionServiceImpl implements PortalInfoCollectionService {
    private Logger logger = LoggerFactory.getLogger(PortalInfoCollectionServiceImpl.class);

    @Autowired
    private PortalInfoCollectionMapper portalInfoCollectionMapper;

    @Autowired
    SequenceService sequenceService;
    @Autowired
    PortalUserService portalUserService;

    @Autowired
    private CrStaffService crStaffService;

    @Autowired
    private SyPointConfigService syPointConfigService;

    @Autowired
    private SyPointRecordService syPointRecordService;

    @Autowired
    private CrStaffMapper crStaffMapper;

    @Override
    public PortalInfoCollectionDTO addEntity(PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalInfoCollectionDTO));
        if (null == portalInfoCollectionDTO.getTenantId() && null != portalInfoCollectionDTO.getOperateTenantId()) {
            portalInfoCollectionDTO.setTenantId(portalInfoCollectionDTO.getOperateTenantId());
        }
        PortalInfoCollectionDO portalInfoCollectionDO = new PortalInfoCollectionDO();
        BeanUtils.copyProperties(portalInfoCollectionDTO, portalInfoCollectionDO);
        Integer record = portalInfoCollectionMapper.checkRepeat(portalInfoCollectionDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long infoId = sequenceService.getSequenceId("PORTAL_INFO_COLLECTION.INFO_ID_SEQ");
        portalInfoCollectionDO.setInfoId(infoId);
        portalInfoCollectionDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalInfoCollectionDO.setVersion(0L);
        portalInfoCollectionDO.setInfoState("0AA");
        record = portalInfoCollectionMapper.add(portalInfoCollectionDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalInfoCollectionDO, portalInfoCollectionDTO);
        addPoint(portalInfoCollectionDTO);
        return portalInfoCollectionDTO;
    }

    public void addPoint(PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException {
        if (null != portalInfoCollectionDTO.getUserId()) {
            // 添加积分
            PortalUserDTO userDTO = portalUserService.findPortalUserById(portalInfoCollectionDTO.getUserId());
            // 判断是否有员工信息
            if (null == userDTO.getStaffId()) {
                CrStaffDTO crStaffDTO = new CrStaffDTO();
                crStaffDTO.setStaffName(userDTO.getUserName());
                crStaffDTO.setStaffSort(0f);
                crStaffDTO.setStaffTel(userDTO.getUserNbr());
                crStaffDTO.setTenantId(userDTO.getTenantId());
                // 根据提交日报对应的积分进行计算
                Map map = new HashMap();
                map.put("tenantId",portalInfoCollectionDTO.getTenantId());
                map.put("pointClassId", 9L);
                List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
                if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
                    SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);
                    // 添加员工
                    crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
                    crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
                    if (null == crStaffDTO) {
                        throw new BaseException("add.staff.fail");
                    }

                    SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
                    syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
                    syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
                    syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
                    syPointRecordDTO.setTenantId(portalInfoCollectionDTO.getTenantId());
                    syPointRecordDTO.setRecordFkId(portalInfoCollectionDTO.getInfoId());
                    syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
                    if (null == syPointRecordDTO) {
                        throw new BaseException("add.pointRecord.fail");
                    }
                    // user表添加staffId
                    userDTO.setStaffId(crStaffDTO.getStaffId());
                    portalUserService.updatePortalUser(userDTO);
                }
            }
            else {
                CrStaffDO crStaffDO = new CrStaffDO();
                crStaffDO.setStaffId(userDTO.getStaffId());
                crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
                CrStaffDTO crStaffDTO = new CrStaffDTO();
                BeanUtils.copyProperties(crStaffDO, crStaffDTO);

                // 根据提交日报对应的积分进行计算
                Map map = new HashMap();
                map.put("tenantId",portalInfoCollectionDTO.getTenantId());
                map.put("pointClassId", 9L);
                List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
                if(CollectionUtils.isNotEmpty(syPointConfigDTOList)){
                    SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

                    SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
                    syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
                    syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
                    syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
                    syPointRecordDTO.setTenantId(portalInfoCollectionDTO.getTenantId());
                    syPointRecordDTO.setRecordFkId(portalInfoCollectionDTO.getInfoId());
                    syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
                    if (null == syPointRecordDTO) {
                        throw new BaseException("add.pointRecord.fail");
                    }

                    // 修改积分总数
                    crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
                    Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
                    if (updateRecord != 1) {
                        throw new BaseException("modify.fail");
                    }
                }

            }
        }
    }

    @Override
    public boolean deleteEntity(Long infoId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(infoId));
        PortalInfoCollectionDO portalInfoCollectionDO = new PortalInfoCollectionDO();
        portalInfoCollectionDO.setInfoId(infoId);
        portalInfoCollectionDO = portalInfoCollectionMapper.findEntity(portalInfoCollectionDO);
        if (null == portalInfoCollectionDO) {
            throw new BaseException("not.found");
        }
        return portalInfoCollectionMapper.delEntity(infoId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(portalInfoCollectionDTO));
        PortalInfoCollectionDO portalInfoCollectionDO = new PortalInfoCollectionDO();
        if (null == findEntity(portalInfoCollectionDTO.getInfoId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(portalInfoCollectionDTO, portalInfoCollectionDO);
        if (StringUtils.isNotEmpty(portalInfoCollectionDO.getTel())) {
            Map map = new HashMap();
            map.put("tenantId", portalInfoCollectionDO.getTenantId());
            map.put("tel", portalInfoCollectionDO.getTel());
            List<PortalInfoCollectionDO> doList = portalInfoCollectionMapper.findPortalInfoList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getInfoId().longValue() != portalInfoCollectionDO.getInfoId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", portalInfoCollectionDO.getUserName());
                }
            }
        }
        return portalInfoCollectionMapper.update(portalInfoCollectionDO);
    }

    @Override
    public PortalInfoCollectionDTO findEntity(Long infoId) throws BaseException {
        logger.info("findEntity");
        PortalInfoCollectionDO portalInfoCollectionDO = new PortalInfoCollectionDO();
        portalInfoCollectionDO.setInfoId(infoId);
        portalInfoCollectionDO = portalInfoCollectionMapper.findEntity(portalInfoCollectionDO);
        if (null == portalInfoCollectionDO) {
            return null;
        }
        PortalInfoCollectionDTO portalInfoCollectionDTO = new PortalInfoCollectionDTO();
        BeanUtils.copyProperties(portalInfoCollectionDO, portalInfoCollectionDTO);
        return portalInfoCollectionDTO;
    }

    @Override
    public PageInfo<PortalInfoCollectionDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalInfoCollectionDTO> dtoList = getEntityList(map);
        Integer totalRecord = portalInfoCollectionMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalInfoCollectionDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<PortalInfoCollectionDTO> getEntityList(Map map) throws BaseException {
        List<PortalInfoCollectionDTO> dtoList = new ArrayList<>();
        List<PortalInfoCollectionDO> doList = portalInfoCollectionMapper.findPortalInfoList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalInfoCollectionDTO.class);
        }
        return dtoList;
    }
}
