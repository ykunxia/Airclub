package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyPointExchangeConfigDO;
import com.airclub.mapper.SyPointExchangeConfigMapper;
import com.airclub.model.SyPointExchangeConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.SyPointExchangeConfigService;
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

@Service("SyPointExchangeConfigService")
public class SyPointExchangeConfigServiceImpl implements SyPointExchangeConfigService {

    private Logger logger = LoggerFactory.getLogger(SyPointExchangeConfigServiceImpl.class);

    @Autowired
    private SyPointExchangeConfigMapper syPointExchangeConfigMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public SyPointExchangeConfigDTO addEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(syPointExchangeConfigDto));
        SyPointExchangeConfigDO syPointExchangeConfigDo = new SyPointExchangeConfigDO();
        BeanUtils.copyProperties(syPointExchangeConfigDto, syPointExchangeConfigDo);
        syPointExchangeConfigDo.setGmtModified(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
        Integer record = syPointExchangeConfigMapper.checkRepeat(syPointExchangeConfigDo);
        syPointExchangeConfigDo.setGmtModified(null);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long exchangeConfigId = sequenceService.getSequenceId("SY_POINT_EXCHANGE_CONFIG.EXCHANGE_GOODS_ID_SEQ");
        syPointExchangeConfigDo.setExchangeConfigId(exchangeConfigId);
        syPointExchangeConfigDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syPointExchangeConfigDo.setVersion(0L);
        syPointExchangeConfigDo.setExchangeConfigState("0AA");
        record = syPointExchangeConfigMapper.add(syPointExchangeConfigDo);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(syPointExchangeConfigDo, syPointExchangeConfigDto);
        return syPointExchangeConfigDto;
    }

    @Override
    public boolean deleteEntity(Long exchangeConfigId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(exchangeConfigId));
        SyPointExchangeConfigDO syPointExchangeConfigDo = new SyPointExchangeConfigDO();
        syPointExchangeConfigDo.setExchangeConfigId(exchangeConfigId);
        syPointExchangeConfigDo = syPointExchangeConfigMapper.findEntity(syPointExchangeConfigDo);
        if (null == syPointExchangeConfigDo) {
            throw new BaseException("not.found");
        }
        return syPointExchangeConfigMapper.delEntity(exchangeConfigId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syPointExchangeConfigDto));
        SyPointExchangeConfigDO syPointExchangeConfigDo = new SyPointExchangeConfigDO();
        BeanUtils.copyProperties(syPointExchangeConfigDto, syPointExchangeConfigDo);
        if (StringUtils.isNotEmpty(syPointExchangeConfigDo.getExchangeGoodsName())) {
            Map map = new HashMap();
            map.put("tenantId", syPointExchangeConfigDo.getTenantId());
            map.put("exchangeGoodsName", syPointExchangeConfigDo.getExchangeGoodsName());
            List<SyPointExchangeConfigDO> doList = syPointExchangeConfigMapper.findSyPointExchangeConfigList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getExchangeConfigId().longValue() != syPointExchangeConfigDo.getExchangeConfigId().longValue()).collect(Collectors.toList());                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", syPointExchangeConfigDo.getExchangeGoodsName());
                }
            }
        }
        return syPointExchangeConfigMapper.update(syPointExchangeConfigDo);
    }

    @Override
    public SyPointExchangeConfigDTO findEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException {
        logger.info("findEntity");
        SyPointExchangeConfigDO syPointExchangeConfigDo = new SyPointExchangeConfigDO();
        BeanUtils.copyProperties(syPointExchangeConfigDto, syPointExchangeConfigDo);
        syPointExchangeConfigDo = syPointExchangeConfigMapper.findEntity(syPointExchangeConfigDo);
        if (null == syPointExchangeConfigDo) {
            return null;
        }
        BeanUtils.copyProperties(syPointExchangeConfigDo, syPointExchangeConfigDto);
        return syPointExchangeConfigDto;
    }

    @Override
    public SyPointExchangeConfigDTO findEntity(Long exchangeConfigId) throws BaseException {
        SyPointExchangeConfigDTO spPaymentClassDTO = new SyPointExchangeConfigDTO();
        spPaymentClassDTO.setExchangeConfigId(exchangeConfigId);
        return findEntity(spPaymentClassDTO);
    }

    @Override
    public PageInfo<SyPointExchangeConfigDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyPointExchangeConfigDTO> dtoList = new ArrayList<>();
        List<SyPointExchangeConfigDO> doList = syPointExchangeConfigMapper.findSyPointExchangeConfigList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, SyPointExchangeConfigDTO.class);
        }
        Integer totalRecord = syPointExchangeConfigMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyPointExchangeConfigDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}

