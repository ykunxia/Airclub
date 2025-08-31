package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyPointClassDO;
import com.airclub.model.SyPointClassDTO;
import com.airclub.mapper.SyPointClassMapper;
import com.airclub.service.SyPointClassService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import com.airclub.util.ObjectConversion;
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

@Service("SyPointClassService")
public class SyPointClassServiceImpl implements SyPointClassService {
    private Logger logger = LoggerFactory.getLogger(SyPointClassServiceImpl.class);

    @Autowired
    private SyPointClassMapper syPointClassMapper;

    @Override
    public List<SyPointClassDTO> findEntityList(Map map) throws BaseException {
        List<SyPointClassDTO> syPointClassDTOList = new ArrayList<>();
        List<SyPointClassDO> syPointClassDOList = syPointClassMapper.findSyPointClassList(map);
        syPointClassDTOList = ObjectConversion.copy(syPointClassDOList, SyPointClassDTO.class);
        return syPointClassDTOList;
    }

    @Override
    public SyPointClassDTO findEntityByName(Map map) throws BaseException {
        List<SyPointClassDO> list = syPointClassMapper.findSyPointClassList(map);
        if (CollectionUtils.isEmpty(list)) {
            throw new BaseException("select.pointClass.not_exist", MapUtils.getString(map, "pointClassName"));
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.pointClass.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, map);
            throw new BaseException("select.pointClass.no_the_only", MapUtils.getString(map, "pointClassName"));
        }
        SyPointClassDTO syPointClassDTO = new SyPointClassDTO();
        BeanUtils.copyProperties(list.get(0), syPointClassDTO);
        return syPointClassDTO;
    }
}
