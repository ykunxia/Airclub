package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalMessageRemindDO;
import com.airclub.mapper.PortalMessageRemindMapper;
import com.airclub.model.PortalMessageRemindDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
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

/**
 * @Author LiuXinrong
 * @Date 2022/3/19 18:31
 * @Version 1.0
 */
@Service("portalMessageRemindService")

public class PortalMessageRemindServiceImpl implements PortalMessageRemindService {
    private Logger logger = LoggerFactory.getLogger(PortalMessageRemindServiceImpl.class);

    @Autowired
    public PortalMessageRemindMapper portalMessageRemindMapper;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    SyDailyAuditTaskService syDailyAuditTaskService;

    @Autowired
    SyDailyService syDailyService;

    @Autowired
    SyHarvestDiscussService syHarvestDiscussService;

    @Autowired
    SyHarvestService syHarvestService;

    @Autowired
    PortalMessageBoardService portalMessageBoardService;


    @Override
    public PortalMessageRemindDTO addEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalMessageRemindDTO));
        PortalMessageRemindDO portalMessageRemindDO = new PortalMessageRemindDO();
        BeanUtils.copyProperties(portalMessageRemindDTO, portalMessageRemindDO);
        Integer record = portalMessageRemindMapper.checkRepeat(portalMessageRemindDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long messageId = sequenceService.getSequenceId("PORTAL_MESSAGE_REMIND.MESSAGE_ID_SEQ");
        portalMessageRemindDO.setMessageId(messageId);
        portalMessageRemindDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalMessageRemindDO.setVersion(0L);
        portalMessageRemindDO.setMessageState("0AA");
        record = portalMessageRemindMapper.add(portalMessageRemindDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalMessageRemindDO, portalMessageRemindDTO);
        return portalMessageRemindDTO;
    }

    @Override
    public boolean deleteEntity(Long messageId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(messageId));
        PortalMessageRemindDO portalMessageRemindDO = new PortalMessageRemindDO();
        portalMessageRemindDO.setMessageId(messageId);
        portalMessageRemindDO = portalMessageRemindMapper.findEntity(portalMessageRemindDO);
        if (null == portalMessageRemindDO) {
            throw new BaseException("not.found");
        }
        return portalMessageRemindMapper.delEntity(messageId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalMessageRemindDTO));
        PortalMessageRemindDO portalMessageRemindDO = new PortalMessageRemindDO();
        if (null == findEntity(portalMessageRemindDTO.getMessageId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(portalMessageRemindDTO, portalMessageRemindDO);
        if (StringUtils.isNotBlank(portalMessageRemindDO.getMessageFkType())) {
            Map map = new HashMap();
            map.put("tenantId", portalMessageRemindDO.getTenantId());
            map.put("messageToUserId", portalMessageRemindDO.getMessageToUserId());
            map.put("messageFkId", portalMessageRemindDO.getMessageFkId());
            map.put("messageFkType", portalMessageRemindDO.getMessageFkType());
            List<PortalMessageRemindDO> doList = portalMessageRemindMapper.findMessageRemindList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getMessageId().longValue() != portalMessageRemindDO.getMessageId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", portalMessageRemindDO.getMessageFkType());
                }
            }
        }
        return portalMessageRemindMapper.update(portalMessageRemindDO);
    }

    @Override
    public PortalMessageRemindDTO findEntity(Long messageId) throws BaseException {
        logger.info("findEntity");
        PortalMessageRemindDO portalMessageRemindDO = new PortalMessageRemindDO();
        portalMessageRemindDO.setMessageId(messageId);
        portalMessageRemindDO = portalMessageRemindMapper.findEntity(portalMessageRemindDO);
        if (null == portalMessageRemindDO) {
            return null;
        }
        PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
        BeanUtils.copyProperties(portalMessageRemindDO, portalMessageRemindDTO);
        return portalMessageRemindDTO;
    }

    @Override
    public PortalMessageRemindDTO findEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException {
        logger.info("findEntity");
        PortalMessageRemindDO portalMessageRemindDO = new PortalMessageRemindDO();
        BeanUtils.copyProperties(portalMessageRemindDTO, portalMessageRemindDO);
        portalMessageRemindDO = portalMessageRemindMapper.findEntity(portalMessageRemindDO);
        if (null == portalMessageRemindDO) {
            return null;
        }
        BeanUtils.copyProperties(portalMessageRemindDO, portalMessageRemindDTO);
        return portalMessageRemindDTO;
    }

    @Override
    public PageInfo<PortalMessageRemindDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalMessageRemindDTO> dtoList = getEntityList(map);
        for (PortalMessageRemindDTO portalMessageRemindDTO : dtoList) {
            if (("A").equals(portalMessageRemindDTO.getMessageFkType())) {
                portalMessageRemindDTO.setSyDailyAuditTaskDTO(syDailyAuditTaskService.findEntity(portalMessageRemindDTO.getMessageFkId()));
            }
            else if (("B").equals(portalMessageRemindDTO.getMessageFkType())) {
                portalMessageRemindDTO.setSyDailyDTO(syDailyService.findEntity(portalMessageRemindDTO.getMessageFkId()));
            }
            else if (("C").equals(portalMessageRemindDTO.getMessageFkType())) {
                portalMessageRemindDTO.setSyHarvestDiscussDTO(syHarvestDiscussService.findEntity(portalMessageRemindDTO.getMessageFkId()));
            }
            else if (("D").equals(portalMessageRemindDTO.getMessageFkType())) {
                portalMessageRemindDTO.setPortalMessageBoardDTO(portalMessageBoardService.findEntity(portalMessageRemindDTO.getMessageFkId()));
            }
            else if (("E").equals(portalMessageRemindDTO.getMessageFkType())) {
                portalMessageRemindDTO.setSyHarvestDTO(syHarvestService.findEntity(portalMessageRemindDTO.getMessageFkId()));
            }
        }
        Integer totalRecord = portalMessageRemindMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalMessageRemindDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<PortalMessageRemindDTO> getEntityList(Map map) throws BaseException {
        List<PortalMessageRemindDTO> dtoList = new ArrayList<>();
        List<PortalMessageRemindDO> doList = portalMessageRemindMapper.findMessageRemindList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            PortalMessageRemindDTO portalMessageRemindDTO;
            for (PortalMessageRemindDO portalMessageRemindDO : doList) {
                portalMessageRemindDTO = new PortalMessageRemindDTO();
                BeanUtils.copyProperties(portalMessageRemindDO, portalMessageRemindDTO);
                dtoList.add(portalMessageRemindDTO);
            }
        }
        return dtoList;
    }
}
