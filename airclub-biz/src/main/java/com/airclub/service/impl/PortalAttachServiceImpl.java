package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalAttachDO;
import com.airclub.mapper.PortalAttachMapper;
import com.airclub.model.PortalAttachDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalAttachService;
import com.airclub.service.SequenceService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/30 19:04
 * @Description
 */

@Service("portalAttachServiceImpl")
public class PortalAttachServiceImpl implements PortalAttachService {

    private Logger logger = LoggerFactory.getLogger(PortalAttachServiceImpl.class);

    @Autowired
    private PortalAttachMapper portalAttachMapper;

    @Autowired
    SequenceService sequenceService;
    @Override
    public PortalAttachDTO addEntity(PortalAttachDTO portalAttachDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalAttachDTO));
        PortalAttachDO portalAttachDO = new PortalAttachDO();
        BeanUtils.copyProperties(portalAttachDTO, portalAttachDO);
        Integer record = portalAttachMapper.checkRepeat(portalAttachDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long attachId = sequenceService.getSequenceId("PORTAL_ATTACH.ATTACH_ID_SEQ");
        portalAttachDO.setAttachId(attachId);
        portalAttachDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        record = portalAttachMapper.add(portalAttachDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalAttachDO, portalAttachDTO);
        return portalAttachDTO;
    }

    @Override
    public boolean deleteEntity(Long attachId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(attachId));
        PortalAttachDO portalAttachDO= new PortalAttachDO();
        portalAttachDO = portalAttachMapper.findEntity(portalAttachDO);
        if (null == portalAttachDO) {
            throw new BaseException("not.found");
        }
        return portalAttachMapper.delEntity(attachId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalAttachDTO portalAttachDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalAttachDTO));
        PortalAttachDO portalAttachDO = new PortalAttachDO();
        BeanUtils.copyProperties(portalAttachDTO, portalAttachDO);
        return portalAttachMapper.update(portalAttachDO);
    }

    @Override
    public PortalAttachDTO findEntity(Long attachId) throws BaseException {
        logger.info("findEntity");
        PortalAttachDO portalAttachDO = new PortalAttachDO();
        portalAttachDO.setAttachId(attachId);
        portalAttachDO = portalAttachMapper.findEntity(portalAttachDO);
        if (null == portalAttachDO) {
            return null;
        }
        PortalAttachDTO portalAttachDTO = new PortalAttachDTO();
        BeanUtils.copyProperties(portalAttachDO, portalAttachDTO);
        return portalAttachDTO;
    }

    @Override
    public List<PortalAttachDTO> getEntityList(Map map) throws BaseException {
        List<PortalAttachDTO> dtoList = new ArrayList<>();
        List<PortalAttachDO> doList = portalAttachMapper.findPortalAttachList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalAttachDTO.class);
        }
        return dtoList;
    }

    @Override
    public PageInfo<PortalAttachDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalAttachDTO> dtoList = getEntityList(map);
        Integer totalRecord = portalAttachMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalAttachDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}
