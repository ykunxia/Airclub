package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalTenantConfigDO;
import com.airclub.mapper.PortalTenantConfigMapper;
import com.airclub.model.ParamCodeDTO;
import com.airclub.model.PortalTenantConfigDTO;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.PortalTenantConfigService;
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

@Service("PortalTenantConfigService")
public class PortalTenantConfigServiceImpl implements PortalTenantConfigService {

    private Logger logger = LoggerFactory.getLogger(PortalTenantConfigServiceImpl.class);

    @Autowired
    private PortalTenantConfigMapper portalTenantConfigMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalTenantConfigDTO addEntity(PortalTenantConfigDTO portalTenantConfigDto) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalTenantConfigDto));
        PortalTenantConfigDO portalTenantConfigDo = new PortalTenantConfigDO();
        BeanUtils.copyProperties(portalTenantConfigDto, portalTenantConfigDo);
        portalTenantConfigDo.setGmtModified(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
        Integer record = portalTenantConfigMapper.checkRepeat(portalTenantConfigDo);
        portalTenantConfigDo.setGmtModified(null);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        portalTenantConfigDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalTenantConfigDo.setVersion(0L);
        portalTenantConfigDo.setParamState("0AA");
        record = portalTenantConfigMapper.add(portalTenantConfigDo);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalTenantConfigDo, portalTenantConfigDto);
        return portalTenantConfigDto;
    }

    @Override
    public boolean deleteEntity(PortalTenantConfigDTO portalTenantConfigDTO) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(portalTenantConfigDTO));
        PortalTenantConfigDO portalTenantConfigDo = new PortalTenantConfigDO();
        BeanUtils.copyProperties(portalTenantConfigDTO, portalTenantConfigDo);
        portalTenantConfigDo = portalTenantConfigMapper.findEntity(portalTenantConfigDo);
        if (null == portalTenantConfigDo) {
            throw new BaseException("not.found");
        }
        return portalTenantConfigMapper.delEntity(portalTenantConfigDo) == 1 ? true : false;
    }


    @Override
    public Integer updateEntity(PortalTenantConfigDTO portalTenantConfigDto) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalTenantConfigDto));
        PortalTenantConfigDO portalTenantConfigDo = new PortalTenantConfigDO();
        BeanUtils.copyProperties(portalTenantConfigDto, portalTenantConfigDo);
        if (StringUtils.isNotEmpty(portalTenantConfigDo.getParamValue())) {
            Map map = new HashMap();
            map.put("tenantId", portalTenantConfigDto.getTenantId());
            map.put("paramCode", portalTenantConfigDto.getParamCode());
            List<PortalTenantConfigDO> doList = portalTenantConfigMapper.findPortalTenantConfigList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> !obj.getParamCode().equals(portalTenantConfigDo.getParamCode())).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", portalTenantConfigDo.getParamValue());
                }
            }
        }
        return portalTenantConfigMapper.update(portalTenantConfigDo);
    }

    @Override
    public PortalTenantConfigDTO findEntity(PortalTenantConfigDTO portalTenantConfigDto) throws BaseException {
        logger.info("findEntity");
        PortalTenantConfigDO portalTenantConfigDo = new PortalTenantConfigDO();
        BeanUtils.copyProperties(portalTenantConfigDto, portalTenantConfigDo);
        portalTenantConfigDo = portalTenantConfigMapper.findEntity(portalTenantConfigDo);
        if (null == portalTenantConfigDo) {
            return null;
        }
        BeanUtils.copyProperties(portalTenantConfigDo, portalTenantConfigDto);
        portalTenantConfigDto.setParamCodeName(ParamCodeEnum.getParamCodeEnum(portalTenantConfigDto.getParamCode()).getDescribe());
        return portalTenantConfigDto;
    }

//    @Override
//    public PortalTenantConfigDTO findEntity(Long tenantId) throws BaseException {
//        logger.info("findEntity");
//        PortalTenantConfigDO portalTenantConfigDO = new PortalTenantConfigDO();
//        portalTenantConfigDO.setTenantId(tenantId);
//
//        portalTenantConfigDO = portalTenantConfigMapper.findEntity(portalTenantConfigDO);
//        if (null == portalTenantConfigDO) {
//            return null;
//        }
//        PortalTenantConfigDTO portalTenantConfigDTO = new PortalTenantConfigDTO();
//        BeanUtils.copyProperties(portalTenantConfigDO, portalTenantConfigDTO);
//        portalTenantConfigDTO.setParamCodeName(ParamCodeEnum.getParamCodeEnum(portalTenantConfigDTO.getParamCode()).getDescribe());
//        return portalTenantConfigDTO;
//    }

    @Override
    public PageInfo<PortalTenantConfigDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalTenantConfigDTO> dtoList = getEntityList(map);
        Integer totalRecord = portalTenantConfigMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalTenantConfigDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<PortalTenantConfigDTO> getEntityList(Map map) throws BaseException {
        List<PortalTenantConfigDTO> dtoList = new ArrayList<>();
        List<PortalTenantConfigDO> doList = portalTenantConfigMapper.findPortalTenantConfigList(map);
        for (PortalTenantConfigDO portalTenantConfigDO : doList) {
            PortalTenantConfigDTO portalTenantConfigDTO = new PortalTenantConfigDTO();
            BeanUtils.copyProperties(portalTenantConfigDO, portalTenantConfigDTO);
            portalTenantConfigDTO.setParamCodeName(ParamCodeEnum.getParamCodeEnum(portalTenantConfigDTO.getParamCode()).getDescribe());
            dtoList.add(portalTenantConfigDTO);
        }
        return dtoList;
    }


    @Override
    public List<ParamCodeDTO> findParamCodeList(Map map) throws BaseException {
        List<ParamCodeDTO> paramCodeDTOList = new ArrayList<>();
        ParamCodeDTO a = new ParamCodeDTO();
        a.setCodeId(0L);
        a.setParamCode("PAY_QR_CODE");
        paramCodeDTOList.add(a);

        ParamCodeDTO b = new ParamCodeDTO();
        b.setCodeId(1L);
        b.setParamCode("ALI_PAY_QR_CODE");
        paramCodeDTOList.add(b);

        ParamCodeDTO c = new ParamCodeDTO();
        c.setCodeId(2L);
        c.setParamCode("WECHAT_PAY_QR_CODE");
        paramCodeDTOList.add(c);

        ParamCodeDTO d = new ParamCodeDTO();
        d.setCodeId(3L);
        d.setParamCode("ADMISSION_TICKET_NOTICE");
        paramCodeDTOList.add(d);

        ParamCodeDTO e = new ParamCodeDTO();
        e.setCodeId(4L);
        e.setParamCode("CHARGE_DESCRIPTION");
        paramCodeDTOList.add(e);

        ParamCodeDTO f = new ParamCodeDTO();
        f.setCodeId(5L);
        f.setParamCode("APPLY_CHARGE_PERSON_WECHAT_QR_CODE");
        paramCodeDTOList.add(f);

        ParamCodeDTO g = new ParamCodeDTO();
        g.setCodeId(6L);
        g.setParamCode("CONTACT_WEB_URL");
        paramCodeDTOList.add(g);

        for (ParamCodeDTO paramCodeDTO : paramCodeDTOList) {
            paramCodeDTO.setParamCodeName(ParamCodeEnum.getParamCodeEnum(paramCodeDTO.getParamCode()).getDescribe());
        }

        return paramCodeDTOList;
    }

    @Override
    public ParamCodeDTO findParamCodeByName(Map map) throws BaseException {
        List<ParamCodeDTO> paramCodeDTOList = findParamCodeList(map);
        ParamCodeDTO paramCodeDTO = new ParamCodeDTO();
        for (ParamCodeDTO paramCodeDTO1 : paramCodeDTOList) {
            if (paramCodeDTO1.getParamCodeName().equals(MapUtils.getString(map, "paramCodeName"))) {
                paramCodeDTO = paramCodeDTO1;
            }
        }

        return paramCodeDTO;
    }
}

