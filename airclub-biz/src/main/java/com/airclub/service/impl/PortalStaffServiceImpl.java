package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalStaffDO;
import com.airclub.mapper.PortalStaffMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalStaffService;
import com.airclub.service.SequenceService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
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

@Service("portalStaffService")
public class PortalStaffServiceImpl implements PortalStaffService {
    private Logger logger = LoggerFactory.getLogger(PortalStaffServiceImpl.class);

    @Autowired
    public PortalStaffMapper portalStaffMapper;


    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalStaffDTO addEntity(PortalStaffDTO portalStaffDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalStaffDTO));
        PortalStaffDO portalStaffDO = new PortalStaffDO();
        BeanUtils.copyProperties(portalStaffDTO, portalStaffDO);
        Integer record = portalStaffMapper.checkRepeat(portalStaffDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long staffId = sequenceService.getSequenceId("PORTAL_STAFF.STAFF_ID_SEQ");
        portalStaffDO.setStaffId(staffId);
        portalStaffDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalStaffDO.setVersion(0L);
        portalStaffDO.setStaffState("0AA");
        record = portalStaffMapper.add(portalStaffDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalStaffDO, portalStaffDTO);
        return portalStaffDTO;
    }

    @Override
    public boolean deleteEntity(Long staffId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(staffId));
        PortalStaffDO portalStaffDO = new PortalStaffDO();
        portalStaffDO.setStaffId(staffId);
        portalStaffDO = portalStaffMapper.findEntity(portalStaffDO);
        if (null == portalStaffDO) {
            throw new BaseException("not.found");
        }
        return portalStaffMapper.delEntity(staffId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalStaffDTO portalStaffDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalStaffDTO));
        PortalStaffDO portalStaffDO = new PortalStaffDO();
        if (null == findEntity(portalStaffDTO.getStaffId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(portalStaffDTO, portalStaffDO);
        if (StringUtils.isNotEmpty(portalStaffDO.getStaffName())) {
            Map map = new HashMap();
            map.put("tenantId", portalStaffDO.getTenantId());
            map.put("staffName", portalStaffDO.getStaffName());
            List<PortalStaffDO> doList = portalStaffMapper.findPortalStaffList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getStaffId().longValue() != portalStaffDO.getStaffId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", portalStaffDO.getStaffName());
                }
            }
        }
        return portalStaffMapper.update(portalStaffDO);
    }

    @Override
    public PortalStaffDTO findEntity(Long staffId) throws BaseException {
        logger.info("findEntity");
        PortalStaffDO portalStaffDO = new PortalStaffDO();
        portalStaffDO.setStaffId(staffId);
        portalStaffDO = portalStaffMapper.findEntity(portalStaffDO);
        if (null == portalStaffDO) {
            return null;
        }
        PortalStaffDTO portalStaffDTO = new PortalStaffDTO();
        BeanUtils.copyProperties(portalStaffDO, portalStaffDTO);
        return portalStaffDTO;
    }

    @Override
    public PageInfo<PortalStaffDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalStaffDTO> dtoList = getEntityList(map);
        //对比班次排班设置selected
//        if (null != MapUtils.getLong(map, "shiftId")) {
//            Map staffDOQuery = new HashMap();
//            staffDOQuery.put("shiftId", map.get("shiftId"));
//            List<SpWorkingShiftStaffRelDO> spWorkingShiftStaffRelDOList = spWorkingShiftStaffRelMapper.findSpWorkingShiftStaffRelList(staffDOQuery);
//            if (CollectionUtils.isNotEmpty(spWorkingShiftStaffRelDOList)) {
//                List<Long> staffIdList = spWorkingShiftStaffRelDOList.stream().map(SpWorkingShiftStaffRelDO::getStaffId).collect(Collectors.toList());
//                dtoList.stream().map(staffObj -> {
//                    if (staffIdList.contains(staffObj.getStaffId())) {
//                        staffObj.setSelected("Y");
//                    } else {
//                        staffObj.setSelected("N");
//                    }
//                    return staffObj;
//                }).collect(Collectors.toList());
//            }
//        }
        Integer totalRecord = portalStaffMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalStaffDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }


    @Override
    public List<PortalStaffDTO> getEntityList(Map map) throws BaseException {
        logger.info("getEntityList");
        List<PortalStaffDTO> dtoList = new ArrayList<>();
        List<PortalStaffDO> doList = portalStaffMapper.findPortalStaffList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            PortalStaffDTO portalStaffDTO;
            for (PortalStaffDO portalStaffDO : doList) {
                portalStaffDTO = new PortalStaffDTO();
                BeanUtils.copyProperties(portalStaffDO, portalStaffDTO);
                dtoList.add(portalStaffDTO);
            }
        }
        return dtoList;
    }

    @Override
    public PortalStaffDTO findEntityByName(Map paramMap) throws BaseException {
        List<PortalStaffDO> list = portalStaffMapper.findPortalStaffList(paramMap);
        if (CollectionUtils.isEmpty(list)) {
            throw new BaseException("select.order.not_exist", MapUtils.getString(paramMap, "staffName"));
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.order.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
            throw new BaseException("select.order.no_the_only", MapUtils.getString(paramMap, "staffName"));
        }
        PortalStaffDTO portalStaffDTO = new PortalStaffDTO();
        BeanUtils.copyProperties(list.get(0), portalStaffDTO);

        return portalStaffDTO;
    }

}

