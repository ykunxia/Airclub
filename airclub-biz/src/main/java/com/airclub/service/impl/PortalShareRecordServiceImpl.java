package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalShareRecordDO;
import com.airclub.mapper.PortalShareRecordMapper;
import com.airclub.model.PortalShareRecordDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalShareRecordService;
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
 * @author dingxu
 * @description
 * @date 2021/12/31 19:22
 */
@Service("PortalShareRecordService")
public class PortalShareRecordServiceImpl implements PortalShareRecordService {
    private Logger logger = LoggerFactory.getLogger(PortalShareRecordServiceImpl.class);

    @Autowired
    private PortalShareRecordMapper portalShareRecordMapper;


    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalShareRecordDTO addEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalShareRecordDTO));
        PortalShareRecordDO portalShareRecordDO = new PortalShareRecordDO();
        BeanUtils.copyProperties(portalShareRecordDTO, portalShareRecordDO);
        Integer checkRecord = portalShareRecordMapper.checkRepeat(portalShareRecordDO);
        if (checkRecord > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long record = sequenceService.getSequenceId("PORTAL_SHARE_RECORD.RECORD_SEQ");
        portalShareRecordDO.setRecord(record);
        portalShareRecordDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalShareRecordDO.setVersion(0L);
        portalShareRecordDO.setShareState("0AA");
        Integer addRecord = portalShareRecordMapper.add(portalShareRecordDO);
        if (null == addRecord || addRecord <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalShareRecordDO, portalShareRecordDTO);
        return portalShareRecordDTO;
    }

    @Override
    public boolean deleteEntity(Long record) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(record));
        PortalShareRecordDO portalShareRecordDO = new PortalShareRecordDO();
        portalShareRecordDO.setRecord(record);
        portalShareRecordDO = portalShareRecordMapper.findEntity(portalShareRecordDO);
        if (null == portalShareRecordDO) {
            throw new BaseException("not.found");
        }
        return portalShareRecordMapper.delEntity(record) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalShareRecordDTO));
        PortalShareRecordDO portalShareRecordDO = new PortalShareRecordDO();
        BeanUtils.copyProperties(portalShareRecordDTO, portalShareRecordDO);
        return portalShareRecordMapper.update(portalShareRecordDO);
    }

    @Override
    public PortalShareRecordDTO findEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException {
        logger.info("findEntity");
        PortalShareRecordDO portalShareRecordDO = new PortalShareRecordDO();
        BeanUtils.copyProperties(portalShareRecordDTO, portalShareRecordDO);
        portalShareRecordDO = portalShareRecordMapper.findEntity(portalShareRecordDO);
        if (null == portalShareRecordDO) {
            return null;
        }
        BeanUtils.copyProperties(portalShareRecordDO, portalShareRecordDTO);
        return portalShareRecordDTO;
    }

    @Override
    public PortalShareRecordDTO findEntity(Long record) throws BaseException {
        PortalShareRecordDTO portalShareRecordDTO = new PortalShareRecordDTO();
        portalShareRecordDTO.setRecord(record);
        return findEntity(portalShareRecordDTO);
    }

    @Override
    public List<PortalShareRecordDTO> getEntityList(Map map) throws BaseException {
        List<PortalShareRecordDTO> dtoList = new ArrayList<>();
        List<PortalShareRecordDO> doList = portalShareRecordMapper.getPortalShareRecordList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalShareRecordDTO.class);
        }
        return dtoList;
    }

    @Override
    public PageInfo<PortalShareRecordDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalShareRecordDTO> dtoList = getEntityList(map);
        Integer totalRecord = portalShareRecordMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalShareRecordDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}
