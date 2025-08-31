package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyPointConfigDO;
import com.airclub.mapper.SyPointConfigMapper;
import com.airclub.model.SyPointConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.SyPointConfigService;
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

@Service("SyPointConfigService")
public class SyPointConfigServiceImpl implements SyPointConfigService {
    private Logger logger = LoggerFactory.getLogger(SyPointConfigServiceImpl.class);

    @Autowired
    private SyPointConfigMapper syPointConfigMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public SyPointConfigDTO addEntity(SyPointConfigDTO syPointConfigDto) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(syPointConfigDto));
        SyPointConfigDO syPointConfigDo = new SyPointConfigDO();
        BeanUtils.copyProperties(syPointConfigDto, syPointConfigDo);
        syPointConfigDo.setGmtModified(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
        Integer record = syPointConfigMapper.checkRepeat(syPointConfigDo);
        syPointConfigDo.setGmtModified(null);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long pointConfigId = sequenceService.getSequenceId("SY_POINT_CONFIG.POINT_CONFIG_ID_SEQ");
        syPointConfigDo.setPointConfigId(pointConfigId);
        syPointConfigDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syPointConfigDo.setVersion(0L);
        syPointConfigDo.setPointConfigState("0AA");
        record = syPointConfigMapper.add(syPointConfigDo);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(syPointConfigDo, syPointConfigDto);
        return syPointConfigDto;
    }

    @Override
    public boolean deleteEntity(Long pointConfigId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(pointConfigId));
        SyPointConfigDO syPointConfigDo = new SyPointConfigDO();
        syPointConfigDo.setPointConfigId(pointConfigId);
        syPointConfigDo = syPointConfigMapper.findEntity(syPointConfigDo);
        if (null == syPointConfigDo) {
            throw new BaseException("not.found");
        }
        return syPointConfigMapper.delEntity(pointConfigId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyPointConfigDTO syPointConfigDto) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syPointConfigDto));
        SyPointConfigDO syPointConfigDo = new SyPointConfigDO();
        BeanUtils.copyProperties(syPointConfigDto, syPointConfigDo);
        if (StringUtils.isNotEmpty(syPointConfigDo.getPointConfigAlias())) {
            Map map = new HashMap();
            map.put("tenantId", syPointConfigDo.getTenantId());
            map.put("pointConfigAlias", syPointConfigDo.getPointConfigAlias());
            List<SyPointConfigDO> doList = syPointConfigMapper.findSyPointConfigList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getPointConfigId().longValue() != syPointConfigDo.getPointConfigId().longValue()).collect(Collectors.toList());                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", syPointConfigDo.getPointConfigAlias());
                }
            }
        }
        return syPointConfigMapper.update(syPointConfigDo);
    }

    @Override
    public SyPointConfigDTO findEntity(SyPointConfigDTO syPointConfigDto) throws BaseException {
        logger.info("findEntity");
        SyPointConfigDO syPointConfigDo = new SyPointConfigDO();
        BeanUtils.copyProperties(syPointConfigDto, syPointConfigDo);
        syPointConfigDo = syPointConfigMapper.findEntity(syPointConfigDo);
        if (null == syPointConfigDo) {
            return null;
        }
        BeanUtils.copyProperties(syPointConfigDo, syPointConfigDto);
        return syPointConfigDto;
    }

    @Override
    public SyPointConfigDTO findEntity(Long pointConfigId) throws BaseException {
        SyPointConfigDTO spPaymentClassDTO = new SyPointConfigDTO();
        spPaymentClassDTO.setPointConfigId(pointConfigId);
        return findEntity(spPaymentClassDTO);
    }

    @Override
    public PageInfo<SyPointConfigDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyPointConfigDTO> dtoList = getEntityList(map);
        Integer totalRecord = syPointConfigMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyPointConfigDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<SyPointConfigDTO> getEntityList(Map map) throws BaseException {
        List<SyPointConfigDTO> dtoList = new ArrayList<>();
        List<SyPointConfigDO> doList = syPointConfigMapper.findSyPointConfigList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, SyPointConfigDTO.class);
        }
        return dtoList;
    }

}
