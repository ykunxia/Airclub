package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrCollegeClassGradesDO;
import com.airclub.domain.OrgMgrDO;
import com.airclub.mapper.OrgMgrMapper;
import com.airclub.model.CrCollegeClassGradesDTO;
import com.airclub.model.OrgMgrDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.SequenceService;
import com.airclub.service.OrgMgrService;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("orgMgrServiceImpl")
public class OrgMgrServiceImpl implements OrgMgrService {
    private Logger logger = LoggerFactory.getLogger(OrgMgrServiceImpl.class);

    @Autowired
    public OrgMgrMapper orgMgrMapper;

    @Autowired
    SequenceService sequenceService;

    @Override
    public OrgMgrDTO addEntity(OrgMgrDTO orgMgrDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(orgMgrDTO));
        OrgMgrDO orgMgrDO = new OrgMgrDO();
        BeanUtils.copyProperties(orgMgrDTO, orgMgrDO);
        Integer record = orgMgrMapper.checkRepeat(orgMgrDO);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long orgId = sequenceService.getSequenceId("portal_organization.ORG_ID_SEQ");
        orgMgrDO.setOrgId(orgId);
        orgMgrDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        orgMgrDO.setVersion(0L);
        orgMgrDO.setOrgState("0AA");
        record = orgMgrMapper.add(orgMgrDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(orgMgrDO, orgMgrDTO);
        return orgMgrDTO;
    }

    @Override
    public boolean deleteEntity(Long orgId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(orgId));
        OrgMgrDO orgMgrDO = new OrgMgrDO();
        orgMgrDO.setOrgId(orgId);
        orgMgrDO = orgMgrMapper.findEntity(orgMgrDO);
        if (null == orgMgrDO) {
            throw new BaseException("not.found");
        }
        return orgMgrMapper.delEntity(orgId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(OrgMgrDTO orgMgrDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(orgMgrDTO));
        OrgMgrDO orgMgrDO = new OrgMgrDO();
        if (null == findEntity(orgMgrDTO.getOrgId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(orgMgrDTO, orgMgrDO);
        if (StringUtils.isNotEmpty(orgMgrDO.getOrgName())) {
            Map map = new HashMap();
            map.put("orgName", orgMgrDO.getOrgName());
            List<OrgMgrDO> doList = orgMgrMapper.findOrgMgrList(map);
            if (CollectionUtils.isNotEmpty(doList)) {
                List filterList = doList.stream().filter(obj -> obj.getOrgId().longValue() != orgMgrDO.getOrgId().longValue()).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(filterList)) {
                    throw new BaseException("same.name.validate.fail", orgMgrDO.getOrgName());
                }
            }
        }
        return orgMgrMapper.update(orgMgrDO);
    }

    @Override
    public OrgMgrDTO findEntity(Long orgId) throws BaseException {
        logger.info("findEntity");
        OrgMgrDO orgMgrDO = new OrgMgrDO();
        orgMgrDO.setOrgId(orgId);
        orgMgrDO = orgMgrMapper.findEntity(orgMgrDO);
        if (null == orgMgrDO) {
            return null;
        }
        OrgMgrDTO orgMgrDTO = new OrgMgrDTO();
        BeanUtils.copyProperties(orgMgrDO, orgMgrDTO);
        return orgMgrDTO;
    }

    @Override
    public PageInfo<OrgMgrDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<OrgMgrDTO> dtoList = new ArrayList<>();
        List<OrgMgrDO> doList = orgMgrMapper.findOrgMgrList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            OrgMgrDTO orgMgrDTO;
            for (OrgMgrDO orgMgrDO : doList) {
                orgMgrDTO = new OrgMgrDTO();
                BeanUtils.copyProperties(orgMgrDO, orgMgrDTO);
                dtoList.add(orgMgrDTO);
            }
        }
        Integer totalRecord = orgMgrMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<OrgMgrDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }

    @Override
    public OrgMgrDTO findEntityByName(Map paramMap) throws BaseException {
        List<OrgMgrDO> list = orgMgrMapper.findOrgMgrList(paramMap);
        if (CollectionUtils.isEmpty(list)) {
            throw new BaseException("select.orgName.not_exist", MapUtils.getString(paramMap, "orgName"));
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.org.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
            throw new BaseException("select.org.no_the_only", MapUtils.getString(paramMap, "orgName"));
        }
        OrgMgrDTO orgMgrDTO = new OrgMgrDTO();
        BeanUtils.copyProperties(list.get(0), orgMgrDTO);
        return orgMgrDTO;
    }
}
