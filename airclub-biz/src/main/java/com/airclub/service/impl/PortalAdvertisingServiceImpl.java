package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalAdvertisingDO;
import com.airclub.mapper.PortalAdvertisingMapper;
import com.airclub.model.PortalAdvertisingDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalAdvertisingService;
import com.airclub.service.SequenceService;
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

@Service("portalAdvertisingServiceImpl")
public class PortalAdvertisingServiceImpl implements PortalAdvertisingService {
    private Logger logger = LoggerFactory.getLogger(PortalAdvertisingServiceImpl.class);

    @Autowired
    public PortalAdvertisingMapper portalAdvertisingMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalAdvertisingDTO addEntity(PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalAdvertisingDTO));
        PortalAdvertisingDO portalAdvertisingDO = new PortalAdvertisingDO();
        BeanUtils.copyProperties(portalAdvertisingDTO, portalAdvertisingDO);
        Integer record = portalAdvertisingMapper.checkRepeat(portalAdvertisingDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long advertisingId = sequenceService.getSequenceId("PORTAL_ADVERTISING.ADVERTISING_ID_SEQ");
        portalAdvertisingDO.setAdvertisingId(advertisingId);
        portalAdvertisingDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        if (StringUtils.isBlank(portalAdvertisingDO.getAdvertisingType())) {
            portalAdvertisingDO.setAdvertisingType("S");
        }
        portalAdvertisingDO.setVersion(0L);
        portalAdvertisingDO.setAdvertisingState("0AA");
        record = portalAdvertisingMapper.add(portalAdvertisingDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalAdvertisingDO, portalAdvertisingDTO);
        return portalAdvertisingDTO;
    }

    @Override
    public boolean deleteEntity(Long advertisingId) throws BaseException {
        logger.info("==========deleteEntity:{}", JSON.toJSONString(advertisingId));
        PortalAdvertisingDO portalAdvertisingDO = new PortalAdvertisingDO();
        portalAdvertisingDO.setAdvertisingId(advertisingId);
        portalAdvertisingDO = portalAdvertisingMapper.findEntity(portalAdvertisingDO);
        if (null == portalAdvertisingDO) {
            throw new BaseException("not.found");
        }
        return portalAdvertisingMapper.delEntity(advertisingId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException {
        logger.info("==========updateEntity:{}", JSON.toJSONString(portalAdvertisingDTO));
        PortalAdvertisingDO portalAdvertisingDO = new PortalAdvertisingDO();
        if (null == findEntity(portalAdvertisingDTO.getAdvertisingId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(portalAdvertisingDTO, portalAdvertisingDO);
        if (StringUtils.isNotEmpty(portalAdvertisingDO.getAdvertisingTitle())) {
            Map map = new HashMap();
            map.put("tenantId", portalAdvertisingDO.getTenantId());
            map.put("advertisingTitle", portalAdvertisingDO.getAdvertisingTitle());
            List<PortalAdvertisingDO> doList = portalAdvertisingMapper.findPortalAdvertisingList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getAdvertisingId().longValue() != portalAdvertisingDO.getAdvertisingId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", portalAdvertisingDO.getAdvertisingTitle());
                }
            }
        }
        return portalAdvertisingMapper.update(portalAdvertisingDO);
    }

    @Override
    public PortalAdvertisingDTO findEntity(Long advertisingId) throws BaseException {
        logger.info("==========findEntity:{}", advertisingId);
        PortalAdvertisingDO portalAdvertisingDO = new PortalAdvertisingDO();
        portalAdvertisingDO.setAdvertisingId(advertisingId);
        portalAdvertisingDO = portalAdvertisingMapper.findEntity(portalAdvertisingDO);
        if (null == portalAdvertisingDO) {
            return null;
        }
        PortalAdvertisingDTO portalAdvertisingDTO = new PortalAdvertisingDTO();
        BeanUtils.copyProperties(portalAdvertisingDO, portalAdvertisingDTO);
        return portalAdvertisingDTO;
    }

    @Override
    public PageInfo<PortalAdvertisingDTO> findEntityList(Map map) throws BaseException {
        logger.info("==========findEntityList:{}", JSON.toJSONString(map));
        if ("Y".equalsIgnoreCase(MapUtils.getString(map, "isManagerQry"))) {
            // 是管理员查询
        }
        else if (!map.containsKey("advertisingType")) {
            // 默认查轮播图
            map.put("advertisingType", "S");
        }
        List<PortalAdvertisingDTO> dtoList = new ArrayList<>();
        List<PortalAdvertisingDO> doList = portalAdvertisingMapper.findPortalAdvertisingList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            PortalAdvertisingDTO portalAdvertisingDTO;
            for (PortalAdvertisingDO portalAdvertisingDO : doList) {
                portalAdvertisingDTO = new PortalAdvertisingDTO();
                BeanUtils.copyProperties(portalAdvertisingDO, portalAdvertisingDTO);
                dtoList.add(portalAdvertisingDTO);
            }
        }
        Integer totalRecord = portalAdvertisingMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalAdvertisingDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

}
