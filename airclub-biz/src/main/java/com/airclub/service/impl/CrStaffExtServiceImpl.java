package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffExtDO;
import com.airclub.mapper.CrStaffExtMapper;
import com.airclub.model.CrStaffExtDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.CrStaffExtService;
import com.airclub.service.SequenceService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/25 15:32
 * @Description
 */

@Service("crStaffExtServiceImpl")
public class CrStaffExtServiceImpl implements CrStaffExtService {

    private Logger logger = LoggerFactory.getLogger(CrStaffExtServiceImpl.class);

    @Autowired
    private CrStaffExtMapper crStaffExtMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public CrStaffExtDTO addEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(crStaffExtDTO));

        CrStaffExtDO crStaffExtDO = new CrStaffExtDO();
        BeanUtils.copyProperties(crStaffExtDTO, crStaffExtDO);
        Integer record = crStaffExtMapper.checkRepeat(crStaffExtDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long extId = sequenceService.getSequenceId("PORTAL_STAFF_EXT.EXT_ID_SEQ");
        crStaffExtDO.setExtId(extId);
        crStaffExtDO.setExtState("0AA");
        crStaffExtDO.setExtType("P");
        record = crStaffExtMapper.add(crStaffExtDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(crStaffExtDO, crStaffExtDTO);
        return crStaffExtDTO;
    }

    @Override
    public boolean deleteEntity(Long extId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(extId));
        CrStaffExtDO crStaffExtDO = new CrStaffExtDO();
        crStaffExtDO.setExtId(extId);
        crStaffExtDO = crStaffExtMapper.findEntity(crStaffExtDO);
        if (null == crStaffExtDO) {
            throw new BaseException("not.found");
        }
        return crStaffExtMapper.delEntity(extId) == 1 ? true : false;
    }

    @Override
    public boolean deleteEntityByStaffId(Long staffId) throws BaseException {
        logger.info("===deleteEntityByStaffId:{}", JSON.toJSONString(staffId));
        Map qryMap = new HashMap();
        qryMap.put("staffId", staffId);
        List<CrStaffExtDO> extList = crStaffExtMapper.findCrStaffExtList(qryMap);
        // if (CollectionUtils.isEmpty(detailList)) {
        //     logger.error("======没有找到具体的检选详细，标识-checkId:{}", checkId);
        //     throw new BaseException("not.found");
        // }
        return crStaffExtMapper.delEntityByStaffId(staffId) >= 1 ? true : false;
    }

    @Override
    public Integer updateEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(crStaffExtDTO));
        CrStaffExtDO crStaffExtDO = new CrStaffExtDO();
        BeanUtils.copyProperties(crStaffExtDTO, crStaffExtDO);
        return crStaffExtMapper.update(crStaffExtDO);
    }

    @Override
    public CrStaffExtDTO findEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException {
        logger.info("findEntity");
        CrStaffExtDO crStaffExtDO = new CrStaffExtDO();
        BeanUtils.copyProperties(crStaffExtDTO, crStaffExtDO);
        crStaffExtDO = crStaffExtMapper.findEntity(crStaffExtDO);
        if (null == crStaffExtDO) {
            return null;
        }
        BeanUtils.copyProperties(crStaffExtDO, crStaffExtDTO);
        return crStaffExtDTO;
    }


    @Override
    public List<CrStaffExtDTO> findList(Map map) throws BaseException {
        List<CrStaffExtDTO> dtoList = new ArrayList<>();
        List<CrStaffExtDO> doList = crStaffExtMapper.findCrStaffExtList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, CrStaffExtDTO.class);
        }
        return dtoList;
    }


    @Override
    public PageInfo<CrStaffExtDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<CrStaffExtDTO> dtoList = findList(map);
        Integer totalRecord = crStaffExtMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<CrStaffExtDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;

    }


}
