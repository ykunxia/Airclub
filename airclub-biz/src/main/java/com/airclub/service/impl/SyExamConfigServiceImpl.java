package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalRoleDO;
import com.airclub.domain.SyExamApplyDO;
import com.airclub.domain.SyExamConfigDO;
import com.airclub.mapper.SyExamConfigMapper;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.SyExamConfigDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.SyExamConfigService;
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

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service("syExamConfigService")
public class SyExamConfigServiceImpl implements SyExamConfigService  {
    private Logger logger = LoggerFactory.getLogger(SyExamConfigServiceImpl.class);

    @Autowired
    public SyExamConfigMapper syExamConfigMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public SyExamConfigDTO addEntity(SyExamConfigDTO syExamConfigDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(syExamConfigDTO));
        SyExamConfigDO syExamConfigDO = new SyExamConfigDO();
        BeanUtils.copyProperties(syExamConfigDTO, syExamConfigDO);
        if (StringUtils.isNotEmpty(syExamConfigDTO.getExamDate())) {
            syExamConfigDO.setExamDate(ACDateUtils.getInstance().string2Date(syExamConfigDTO.getExamDate(), ACDateUtils.PATTERN_DATE));
        }
        Integer record = syExamConfigMapper.checkRepeat(syExamConfigDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long examId = sequenceService.getSequenceId("SY_EXAM_CONFIG.EXAM_ID_SEQ");
        syExamConfigDO.setExamId(examId);
        syExamConfigDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syExamConfigDO.setVersion(0L);
        syExamConfigDO.setExamState("0AA");
        record = syExamConfigMapper.add(syExamConfigDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(syExamConfigDO, syExamConfigDTO);
        return syExamConfigDTO;
    }

    @Override
    public boolean deleteEntity(Long examId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(examId));
        SyExamConfigDO syExamConfigDO = new SyExamConfigDO();
        syExamConfigDO.setExamId(examId);
        syExamConfigDO = syExamConfigMapper.findEntity(syExamConfigDO);
        if (null == syExamConfigDO) {
            throw new BaseException("not.found");
        }
        return syExamConfigMapper.delEntity(examId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyExamConfigDTO syExamConfigDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syExamConfigDTO));
        SyExamConfigDO syExamConfigDO = new SyExamConfigDO();
        BeanUtils.copyProperties(syExamConfigDTO, syExamConfigDO);
        if (null == findEntity(syExamConfigDO.getExamId())) {
            throw new BaseException("not.found");
        }
        if (StringUtils.isNotEmpty(syExamConfigDTO.getExamDate())) {
            syExamConfigDO.setExamDate(ACDateUtils.getInstance().string2Date(syExamConfigDTO.getExamDate(), ACDateUtils.PATTERN_DATE));
        }
        if (StringUtils.isNotEmpty(syExamConfigDO.getExamTime()) & null != syExamConfigDO.getExamDate()) {
            Map map = new HashMap();
            map.put("tenantId", syExamConfigDO.getTenantId());
            map.put("examTime", syExamConfigDO.getExamTime());
            map.put("examDate",syExamConfigDO.getExamDate());
            List<SyExamConfigDO> doList = syExamConfigMapper.findSyExamConfigList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getExamId().longValue() != syExamConfigDO.getExamId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", syExamConfigDO.getExamTime());
                }
            }
        }
        return syExamConfigMapper.update(syExamConfigDO);
    }

    @Override
    public SyExamConfigDTO findEntity(Long examId) throws BaseException {
        logger.info("findEntity");
        SyExamConfigDO syExamConfigDO = new SyExamConfigDO();
        syExamConfigDO.setExamId(examId);
        syExamConfigDO = syExamConfigMapper.findEntity(syExamConfigDO);
        if (null == syExamConfigDO) {
            return null;
        }
        SyExamConfigDTO syExamConfigDTO = new SyExamConfigDTO();
        BeanUtils.copyProperties(syExamConfigDO, syExamConfigDTO);
        syExamConfigDTO.setExamDate(ACDateUtils.getInstance().date2String(syExamConfigDO.getExamDate(), ACDateUtils.PATTERN_DATE));
        return syExamConfigDTO;
    }

    @Override
    public List<SyExamConfigDTO> getEntityList(Map map) throws BaseException {
        List<SyExamConfigDTO> dtoList = new ArrayList<>();
        List<SyExamConfigDO> doList = syExamConfigMapper.findSyExamConfigList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            SyExamConfigDTO syExamConfigDTO;
            for (SyExamConfigDO syExamConfigDO : doList) {
                syExamConfigDTO = new SyExamConfigDTO();
                BeanUtils.copyProperties(syExamConfigDO, syExamConfigDTO);
                syExamConfigDTO.setExamDate(ACDateUtils.getInstance().date2String(syExamConfigDO.getExamDate(), ACDateUtils.PATTERN_DATE));
                dtoList.add(syExamConfigDTO);
            }
        }
        return dtoList;
    }

    @Override
    public PageInfo<SyExamConfigDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyExamConfigDTO> dtoList = getEntityList(map);
        Integer totalRecord = syExamConfigMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyExamConfigDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public SyExamConfigDTO findEntityByName(Map paramMap) throws BaseException {
        List<SyExamConfigDO> list = syExamConfigMapper.findSyExamConfigList(paramMap);
        if (CollectionUtils.isEmpty(list)) {
            String[] args = {MapUtils.getString(paramMap, "examDate"), MapUtils.getString(paramMap, "examTime")};
            throw new BaseException("select.examConfig.not_exist", args);
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.examConfig.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
            String[] args = {MapUtils.getString(paramMap, "examDate"), MapUtils.getString(paramMap, "examTime")};
            throw new BaseException("select.examConfig.no_the_only", args);
        }
        SyExamConfigDTO syExamConfigDTO = new SyExamConfigDTO();
        BeanUtils.copyProperties(list.get(0), syExamConfigDTO);
        syExamConfigDTO.setExamDate(ACDateUtils.getInstance().date2String(list.get(0).getExamDate(), ACDateUtils.PATTERN_DATE));
        return syExamConfigDTO;
    }

    @Override
    public List<SyExamConfigDTO> getDateList(Map map) throws BaseException {
        List<SyExamConfigDTO> dtoList = getEntityList(map);
        List<String> examDateList = dtoList.stream().map(item -> item.getExamDate()).distinct().collect(toList());
        List<SyExamConfigDTO> syExamConfigDTOList = new ArrayList<>();
        for (String examDate : examDateList) {
            SyExamConfigDTO syExamConfigDTO =new SyExamConfigDTO();
            syExamConfigDTO.setExamDate(examDate);
            syExamConfigDTOList.add(syExamConfigDTO);
        }

        Collections.sort(syExamConfigDTOList, new Comparator<SyExamConfigDTO>() {
            @Override
            public int compare(SyExamConfigDTO o1, SyExamConfigDTO o2) {
                try {
                    // format.format(o1.getTime()) 表示 date转string类型 如果是string类型就不要转换了
                    Date dt1 = ACDateUtils.getInstance().string2Date(o1.getExamDate(), ACDateUtils.PATTERN_DATE);
                    Date dt2 = ACDateUtils.getInstance().string2Date(o2.getExamDate(), ACDateUtils.PATTERN_DATE);
                    // 这是由大向小排序   如果要由小向大转换比较符号就可以
                    if (dt1.getTime() > dt2.getTime()) {
                        return 1;
                    } else if (dt1.getTime() < dt2.getTime()) {
                        return -1;
                    } else {
                        return 0;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return 0;
            }
        });
        return syExamConfigDTOList;
    }
}
