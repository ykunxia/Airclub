package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalWelcomePageDO;
import com.airclub.mapper.PortalWelcomePageMapper;
import com.airclub.model.PortalWelcomePageDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalWelcomePageService;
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
import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/3 22:08
 * @Description
 */

@Service("portalWelcomePageService")
public class PortalWelcomePageServiceImpl implements PortalWelcomePageService {

    private Logger logger = LoggerFactory.getLogger(PortalWelcomePageServiceImpl.class);

    @Autowired
    private PortalWelcomePageMapper portalWelcomePageMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalWelcomePageDTO addEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalWelcomePageDTO));
        PortalWelcomePageDO portalWelcomePageDO = new PortalWelcomePageDO();
        BeanUtils.copyProperties(portalWelcomePageDTO, portalWelcomePageDO);
        Integer record = portalWelcomePageMapper.checkRepeat(portalWelcomePageDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long pageId = sequenceService.getSequenceId("PORTAL_WELCOME_PAGE.WELCOME_PAGE_SEQ");
        portalWelcomePageDO.setPageId(pageId);

        record = portalWelcomePageMapper.add(portalWelcomePageDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalWelcomePageDO, portalWelcomePageDTO);
        return portalWelcomePageDTO;
    }

    @Override
    public boolean deleteEntity(Long pageId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(pageId));
        PortalWelcomePageDO portalWelcomePageDO = new PortalWelcomePageDO();
        portalWelcomePageDO.setPageId(pageId);
        portalWelcomePageDO = portalWelcomePageMapper.findEntity(portalWelcomePageDO);
        if (null == portalWelcomePageDO) {
            throw new BaseException("not.found");
        }
        return portalWelcomePageMapper.delEntity(pageId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalWelcomePageDTO));
        PortalWelcomePageDO portalWelcomePageDO = new PortalWelcomePageDO();
        BeanUtils.copyProperties(portalWelcomePageDTO, portalWelcomePageDO);
        return portalWelcomePageMapper.update(portalWelcomePageDO);
    }

    @Override
    public PortalWelcomePageDTO findEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException {
        logger.info("findEntity");
        PortalWelcomePageDO portalWelcomePageDO = new PortalWelcomePageDO();
        BeanUtils.copyProperties(portalWelcomePageDTO, portalWelcomePageDO);
        portalWelcomePageDO = portalWelcomePageMapper.findEntity(portalWelcomePageDO);
        if (null == portalWelcomePageDO) {
            return null;
        }
        BeanUtils.copyProperties(portalWelcomePageDO, portalWelcomePageDTO);
        return portalWelcomePageDTO;
    }

    @Override
    public PageInfo<PortalWelcomePageDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalWelcomePageDTO> dtoList = findList(map);
        Integer totalRecord = portalWelcomePageMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalWelcomePageDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public List<PortalWelcomePageDTO> findList(Map map) throws BaseException {
        List<PortalWelcomePageDTO> dtoList = new ArrayList<>();
        List<PortalWelcomePageDO> doList = portalWelcomePageMapper.findPortalWelcomePageList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalWelcomePageDTO.class);
        }
        return dtoList;
    }
}
