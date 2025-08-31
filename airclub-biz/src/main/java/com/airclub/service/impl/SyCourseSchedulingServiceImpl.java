package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyCourseSchedulingDO;
import com.airclub.mapper.SyCourseSchedulingMapper;
import com.airclub.model.SyCourseSchedulingDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.SyCourseSchedulingService;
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

@Service("syCourseSchedulingService")
public class SyCourseSchedulingServiceImpl implements SyCourseSchedulingService {
    private Logger logger = LoggerFactory.getLogger(SyCourseSchedulingServiceImpl.class);

    @Autowired
    private SyCourseSchedulingMapper syCourseSchedulingMapper;

    @Autowired
    SequenceService sequenceService;
    @Override
    public SyCourseSchedulingDTO addEntity(SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException {

        logger.info("===addEntity:{}", JSON.toJSONString(syCourseSchedulingDto));
        SyCourseSchedulingDO syCourseSchedulingDo = new SyCourseSchedulingDO();
        BeanUtils.copyProperties(syCourseSchedulingDto, syCourseSchedulingDo);
        Integer record = syCourseSchedulingMapper.checkRepeat(syCourseSchedulingDo);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long schedulingId = sequenceService.getSequenceId("SY_COURSE_SCHEDULING.SCHEDULING_ID_SEQ");
        if (StringUtils.isNotBlank(syCourseSchedulingDto.getTeachingDate())) {
            syCourseSchedulingDo.setTeachingDate(ACDateUtils.getInstance().string2Date(syCourseSchedulingDto.getTeachingDate(), ACDateUtils.PATTERN_DATE));
        }
        syCourseSchedulingDo.setSchedulingId(schedulingId);
        syCourseSchedulingDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syCourseSchedulingDo.setSchedulingState("0AA");
        syCourseSchedulingDo.setVersion(0L);
        record = syCourseSchedulingMapper.add(syCourseSchedulingDo);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(syCourseSchedulingDo, syCourseSchedulingDto);
        return syCourseSchedulingDto;
    }

    @Override
    public boolean deleteEntity(Long schedulingId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(schedulingId));
        SyCourseSchedulingDO syCourseSchedulingDo = new SyCourseSchedulingDO();
        syCourseSchedulingDo.setSchedulingId(schedulingId);
        syCourseSchedulingDo = syCourseSchedulingMapper.findEntity(syCourseSchedulingDo);
        if (null == syCourseSchedulingDo) {
            throw new BaseException("not.found");
        }
        return syCourseSchedulingMapper.delEntity(schedulingId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syCourseSchedulingDto));
        SyCourseSchedulingDO syCourseSchedulingDo = new SyCourseSchedulingDO();
        BeanUtils.copyProperties(syCourseSchedulingDto, syCourseSchedulingDo);
        if (StringUtils.isNotBlank(syCourseSchedulingDto.getTeachingDate())) {
            syCourseSchedulingDo.setTeachingDate(ACDateUtils.getInstance().string2Date(syCourseSchedulingDto.getTeachingDate(), ACDateUtils.PATTERN_DATE));
        }
        if (StringUtils.isNotEmpty(syCourseSchedulingDo.getCourseName())) {
            Map map = new HashMap();
            map.put("tenantId", syCourseSchedulingDo.getTenantId());
            map.put("courseName", syCourseSchedulingDo.getCourseName());
            map.put("teachingTeacher", syCourseSchedulingDo.getTeachingTeacher());
            map.put("teachingClassroom", syCourseSchedulingDo.getTeachingClassroom());
            map.put("teachingDate", syCourseSchedulingDo.getTeachingDate());
            map.put("teachingTime", syCourseSchedulingDo.getTeachingTime());
            List<SyCourseSchedulingDO> doList = syCourseSchedulingMapper.findSyCourseSchedulingList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj-> obj.getSchedulingId().longValue() != syCourseSchedulingDo.getSchedulingId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("repeat.check.fail");
                }
            }
        }
        return syCourseSchedulingMapper.update(syCourseSchedulingDo);
    }

    @Override
    public SyCourseSchedulingDTO findEntity(Long schedulingId) throws BaseException {
        logger.info("findEntity");
        SyCourseSchedulingDO syCourseSchedulingDo = new SyCourseSchedulingDO();
        syCourseSchedulingDo.setSchedulingId(schedulingId);
        syCourseSchedulingDo = syCourseSchedulingMapper.findEntity(syCourseSchedulingDo);
        if (null == syCourseSchedulingDo) {
            throw new BaseException("not.found");
        }
        SyCourseSchedulingDTO syCourseSchedulingDto = new SyCourseSchedulingDTO();
        BeanUtils.copyProperties(syCourseSchedulingDo, syCourseSchedulingDto);
        syCourseSchedulingDto.setTeachingDate(ACDateUtils.getInstance().date2String(syCourseSchedulingDo.getTeachingDate(), ACDateUtils.PATTERN_DATE));
        return syCourseSchedulingDto;
    }

    @Override
    public List<SyCourseSchedulingDTO> findList(Map map) throws BaseException {
        List<SyCourseSchedulingDTO> dtoList = new ArrayList<>();
        List<SyCourseSchedulingDO> doList = syCourseSchedulingMapper.findSyCourseSchedulingList(map);
        for (SyCourseSchedulingDO syCourseSchedulingDO : doList) {
            SyCourseSchedulingDTO syCourseSchedulingDto = new SyCourseSchedulingDTO();
            BeanUtils.copyProperties(syCourseSchedulingDO, syCourseSchedulingDto);
            if (null != syCourseSchedulingDO.getTeachingDate()) {
                syCourseSchedulingDto.setTeachingDate(ACDateUtils.getInstance().date2String(syCourseSchedulingDO.getTeachingDate(), ACDateUtils.PATTERN_DATE));
            }
            dtoList.add(syCourseSchedulingDto);
        }
        if(map.containsKey("teachingDate")) {
            Collections.sort(dtoList, new Comparator<SyCourseSchedulingDTO>() {
                @Override
                public int compare(SyCourseSchedulingDTO o1, SyCourseSchedulingDTO o2) {
                    String[] timeList1 = o1.getTeachingTime().split("-");
                    String[] teachingTimeList1 = timeList1[0].split(":");

                    String[] timeList2 = o2.getTeachingTime().split("-");
                    String[] teachingTimeList2 = timeList2[0].split(":");
                    long i = 0;
                    if (null != teachingTimeList1[0] || null != teachingTimeList2[0]) {
                        if (Integer.parseInt(teachingTimeList1[0]) == Integer.parseInt(teachingTimeList2[0])) {
                                i = Integer.parseInt(teachingTimeList1[1]) - Integer.parseInt(teachingTimeList2[1]);
                        }
                        else {
                            i = Integer.parseInt(teachingTimeList1[0]) - Integer.parseInt(teachingTimeList2[0]);
                        }
                    }
                    // 倒序
                    return (int) i;
                }
            });
        }
        return dtoList;
    }

    @Override
    public PageInfo<SyCourseSchedulingDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyCourseSchedulingDTO> dtoList = findList(map);
        Integer totalRecord = syCourseSchedulingMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyCourseSchedulingDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<String> findDateList(Map map) throws BaseException {
        map.remove("pageSize");
        List<SyCourseSchedulingDTO> dtoList = new ArrayList<>();
        List<SyCourseSchedulingDO> doList = syCourseSchedulingMapper.findSyCourseSchedulingList(map);
        for (SyCourseSchedulingDO syCourseSchedulingDO : doList) {
            SyCourseSchedulingDTO syCourseSchedulingDto = new SyCourseSchedulingDTO();
            BeanUtils.copyProperties(syCourseSchedulingDO, syCourseSchedulingDto);
            if (null != syCourseSchedulingDO.getTeachingDate()) {
                syCourseSchedulingDto.setTeachingDate(ACDateUtils.getInstance().date2String(syCourseSchedulingDO.getTeachingDate(), ACDateUtils.PATTERN_DATE));
            }
            dtoList.add(syCourseSchedulingDto);
        }
        List<String> dateList = dtoList.stream().map(item -> item.getTeachingDate()).distinct().collect(Collectors.toList());
        return dateList;
    }
}
