package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyPointRecordDO;
import com.airclub.mapper.SyPointRecordMapper;
import com.airclub.model.SyPointRecordDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.SyPointRecordService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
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

@Service("SyPointRecordService")
public class SyPointRecordServiceImpl implements SyPointRecordService{
    private Logger logger = LoggerFactory.getLogger(SyPointRecordServiceImpl.class);

    @Autowired
    public SyPointRecordMapper syPointRecordMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public SyPointRecordDTO addEntity(SyPointRecordDTO syPointRecordDto) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(syPointRecordDto));
        SyPointRecordDO syPointRecordDO = new SyPointRecordDO();
        BeanUtils.copyProperties(syPointRecordDto, syPointRecordDO);
        syPointRecordDO.setGmtModified(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
//        Integer record = syPointRecordMapper.checkRepeat(syPointRecordDO);
        syPointRecordDO.setGmtModified(null);
//        if (record > 0) {
//            throw new BaseException("repeat.check.fail");
//        }
        Long recordId = sequenceService.getSequenceId("SP_POINT_RECORD.RECORD_ID_SEQ");
        syPointRecordDO.setRecordId(recordId);
        syPointRecordDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syPointRecordDO.setVersion(0L);
        syPointRecordDO.setRecordState("0AA");
        Integer record = syPointRecordMapper.add(syPointRecordDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(syPointRecordDO, syPointRecordDto);
        return syPointRecordDto;
    }

    @Override
    public boolean deleteEntity(Long recordId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(recordId));
        SyPointRecordDO syPointRecordDO = new SyPointRecordDO();
        syPointRecordDO.setRecordId(recordId);
        syPointRecordDO = syPointRecordMapper.findEntity(syPointRecordDO);
        if (null == syPointRecordDO) {
            throw new BaseException("not.found");
        }
        return syPointRecordMapper.delEntity(recordId) == 1 ? true : false;
    }

	@Override
	public Integer updateEntity(SyPointRecordDTO syPointRecordDto) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syPointRecordDto));
		SyPointRecordDO syPointRecordDO = new SyPointRecordDO();
        BeanUtils.copyProperties(syPointRecordDto, syPointRecordDO);
		return syPointRecordMapper.update(syPointRecordDO);
	}

    @Override
    public SyPointRecordDTO findEntity(Long recordId) throws BaseException {
        logger.info("findEntity");
        SyPointRecordDO syPointRecordDO = new SyPointRecordDO();
        syPointRecordDO.setRecordId(recordId);
        syPointRecordDO = syPointRecordMapper.findEntity(syPointRecordDO);
        if (null == syPointRecordDO) {
            return null;
        }
        SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
        BeanUtils.copyProperties(syPointRecordDO, syPointRecordDTO);
        return syPointRecordDTO;
    }

    @Override
    public SyPointRecordDTO findEntity(SyPointRecordDTO syPointRecordDto) throws BaseException {
        logger.info("findEntity");
        SyPointRecordDO syPointRecordDO = new SyPointRecordDO();
        BeanUtils.copyProperties(syPointRecordDto, syPointRecordDO);
        syPointRecordDO = syPointRecordMapper.findEntity(syPointRecordDO);
        if (null == syPointRecordDO) {
            return null;
        }
        BeanUtils.copyProperties(syPointRecordDO, syPointRecordDto);
        return syPointRecordDto;
    }

    @Override
    public PageInfo<SyPointRecordDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyPointRecordDTO> dtoList = getEntityList(map);
        setPointsBalance(map,dtoList);
        Integer totalRecord = syPointRecordMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyPointRecordDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<SyPointRecordDTO> getEntityList(Map map) throws BaseException {
        List<SyPointRecordDTO> dtoList = new ArrayList<>();
        List<SyPointRecordDO> doList = syPointRecordMapper.findSyPointRecordList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, SyPointRecordDTO.class);
        }
        return dtoList;
    }

    public void setPointsBalance(Map map,List<SyPointRecordDTO> syPointRecordDTOList) throws BaseException {
        map.remove("pageSize");
        map.remove("currentPage");
        List<SyPointRecordDTO> dtoList = getEntityList(map);
        for (SyPointRecordDTO syPointRecordDTO : syPointRecordDTOList) {
            List<SyPointRecordDTO> pointRecordDTOList = dtoList.stream().filter(item -> !item.getGmtCreated().after(syPointRecordDTO.getGmtCreated())).collect(Collectors.toList());
            Long pointBalance = pointRecordDTOList.stream().mapToLong(item -> item.getPointValue()).sum();
            syPointRecordDTO.setPointBalance(pointBalance);
        }
    }



}
