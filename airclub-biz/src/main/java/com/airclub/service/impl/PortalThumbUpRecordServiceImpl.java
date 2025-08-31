package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.domain.PortalThumbUpRecordDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.mapper.PortalThumbUpRecordMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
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

/**
 * @author dingxu
 * @description
 * @date 2022/1/20 18:01
 */
@Service("PortalThumbUpRecordService")
public class PortalThumbUpRecordServiceImpl implements PortalThumbUpRecordService {
    private Logger logger = LoggerFactory.getLogger(PortalThumbUpRecordServiceImpl.class);

    @Autowired
    SequenceService sequenceService;

    @Autowired
    private PortalThumbUpRecordMapper portalThumbUpRecordMapper;

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    private CrStaffService crStaffService;

    @Autowired
    private SyPointConfigService syPointConfigService;

    @Autowired
    private SyPointRecordService syPointRecordService;

    @Autowired
    private CrStaffMapper crStaffMapper;

    @Override
    public PortalThumbUpRecordDTO addEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        logger.info("addEntity");
        PortalThumbUpRecordDO portalThumbUpRecordDO = new PortalThumbUpRecordDO();
        BeanUtils.copyProperties(portalThumbUpRecordDTO, portalThumbUpRecordDO);
        Integer record;
        if (StringUtils.isNotEmpty(portalThumbUpRecordDO.getVisitorsId())){
            record = portalThumbUpRecordMapper.checkRepeat(portalThumbUpRecordDO);
            if (record > 0) {
                throw new BaseException("repeat.check.fail");
            }
        }

        Long recordId = sequenceService.getSequenceId("PORTAL_THUMB_UP_RECORD.RECORD_ID_SEQ");
        portalThumbUpRecordDO.setRecordId(recordId);
        portalThumbUpRecordDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalThumbUpRecordDO.setVersion(0L);
        portalThumbUpRecordDO.setRecordState("0AA");
        record = portalThumbUpRecordMapper.add(portalThumbUpRecordDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalThumbUpRecordDO, portalThumbUpRecordDTO);
        //添加积分记录
        addPoint(portalThumbUpRecordDTO);
        return portalThumbUpRecordDTO;
    }

    private void addPoint(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        // 添加积分
        PortalUserDTO userDTO = portalUserService.findPortalUserById(portalThumbUpRecordDTO.getUserId());
        // 判断是否有员工信息
        if (null == userDTO.getStaffId()) {
            CrStaffDTO crStaffDTO = new CrStaffDTO();
            crStaffDTO.setStaffName(userDTO.getUserName());
            crStaffDTO.setStaffSort(0f);
            crStaffDTO.setStaffTel(userDTO.getUserNbr());
            crStaffDTO.setTenantId(userDTO.getTenantId());
            // 根据提交日报对应的积分进行计算
            Map map = new HashMap();
            map.put("tenantId",portalThumbUpRecordDTO.getTenantId());
            if (StringUtils.isNotEmpty(portalThumbUpRecordDTO.getVisitorsId())){
                map.put("pointClassId", 11L);
            }
            else{
                map.put("pointClassId", 8L);
            }
            List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
            if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
                SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);
                // 添加员工
                crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
                crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
                if (null == crStaffDTO) {
                    throw new BaseException("add.staff.fail");
                }

                SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
                syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
                syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
                syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
                syPointRecordDTO.setTenantId(portalThumbUpRecordDTO.getTenantId());
                syPointRecordDTO.setRecordFkId(portalThumbUpRecordDTO.getRecordId());
                syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
                if (null == syPointRecordDTO) {
                    throw new BaseException("add.pointRecord.fail");
                }
                // user表添加staffId
                userDTO.setStaffId(crStaffDTO.getStaffId());
                portalUserService.updatePortalUser(userDTO);
            }
            else{
                if (StringUtils.isNotEmpty(portalThumbUpRecordDTO.getVisitorsId())){
                    throw new BaseException("no.point.config","实名点赞");
                }
                else{
                    throw new BaseException("no.point.config","匿名点赞");
                }
            }
        }
        else {
            CrStaffDO crStaffDO = new CrStaffDO();
            crStaffDO.setStaffId(userDTO.getStaffId());
            crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
            CrStaffDTO crStaffDTO = new CrStaffDTO();
            BeanUtils.copyProperties(crStaffDO, crStaffDTO);

            // 根据提交日报对应的积分进行计算
            Map map = new HashMap();
            map.put("tenantId",portalThumbUpRecordDTO.getTenantId());
            if (StringUtils.isNotEmpty(portalThumbUpRecordDTO.getVisitorsId())){
                map.put("pointClassId", 11L);
            }
            else{
                map.put("pointClassId", 8L);
            }
            List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
            if(CollectionUtils.isNotEmpty(syPointConfigDTOList)){
                SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

                SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
                syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
                syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
                syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
                syPointRecordDTO.setTenantId(portalThumbUpRecordDTO.getTenantId());
                syPointRecordDTO.setRecordFkId(portalThumbUpRecordDTO.getRecordId());
                syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
                if (null == syPointRecordDTO) {
                    throw new BaseException("add.pointRecord.fail");
                }

                // 修改积分总数
                crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
                Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
                if (updateRecord != 1) {
                    throw new BaseException("modify.fail");
                }
            }
            else{
                if (StringUtils.isNotEmpty(portalThumbUpRecordDTO.getVisitorsId())){
                    throw new BaseException("no.point.config","实名点赞");
                }
                else{
                    throw new BaseException("no.point.config","匿名点赞");
                }
            }
        }
    }

    @Override
    public boolean deleteEntity(Long recordId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(recordId));
        PortalThumbUpRecordDO portalThumbUpRecordDO = new PortalThumbUpRecordDO();
        portalThumbUpRecordDO.setRecordId(recordId);
        portalThumbUpRecordDO = portalThumbUpRecordMapper.findEntity(portalThumbUpRecordDO);
        if (null == portalThumbUpRecordDO) {
            throw new BaseException("not.found");
        }
        return portalThumbUpRecordMapper.delEntity(recordId) == 1 ? true : false;
    }

    @Override
    public boolean deleteEntityByVisitor(Map map) throws BaseException {
        List<PortalThumbUpRecordDTO> dtoList = getEntityList(map);
        if (StringUtils.isNotEmpty(MapUtils.getString(map,"visitorsId"))){

        }
        else{
            dtoList = dtoList.stream().filter(item -> null == item.getVisitorsId()).collect(Collectors.toList());

        }
        if (CollectionUtils.isNotEmpty(dtoList)){
            PortalThumbUpRecordDTO portalThumbUpRecordDTO = dtoList.get(0);
            Boolean del = deleteEntity(portalThumbUpRecordDTO.getRecordId());
            deletePoint(portalThumbUpRecordDTO);
            if (!del){
                throw new BaseException("delete.fail");
            }
        }
        return true;
    }

    public void deletePoint(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(portalThumbUpRecordDTO));
        // 添加积分
        PortalUserDTO userDTO = portalUserService.findPortalUserById(portalThumbUpRecordDTO.getUserId());
        // 判断是否有员工信息
        CrStaffDO crStaffDO = new CrStaffDO();
        crStaffDO.setStaffId(userDTO.getStaffId());
        crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
        CrStaffDTO crStaffDTO = new CrStaffDTO();
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);

        // 查询对应日报的积分记录
        Map map = new HashMap();
        map.put("tenantId",portalThumbUpRecordDTO.getTenantId());
        map.put("staffId", crStaffDTO.getStaffId());
        if (StringUtils.isNotEmpty(portalThumbUpRecordDTO.getVisitorsId())){
            map.put("pointClassId", 11L);
        }
        else{
            map.put("pointClassId", 8L);
        }
        map.put("recordFkId", portalThumbUpRecordDTO.getRecordId());
        List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
        if(CollectionUtils.isNotEmpty(syPointRecordDTOList)){
            SyPointRecordDTO syPointRecordDTO = syPointRecordDTOList.get(0);

            Boolean del = syPointRecordService.deleteEntity(syPointRecordDTO.getRecordId());
            if (!del) {
                throw new BaseException("delete.point.record.fail");
            }

            // 修改积分总数
            crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() - syPointRecordDTO.getPointValue());
            Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
            if (updateRecord != 1) {
                throw new BaseException("modify.fail");
            }
        }
        else{
            throw new BaseException("no.point.record");
        }
    }

    @Override
    public Integer updateEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalThumbUpRecordDTO));
        PortalThumbUpRecordDO portalThumbUpRecordDO = new PortalThumbUpRecordDO();
        if (null == findEntity(portalThumbUpRecordDTO.getRecordId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(portalThumbUpRecordDTO, portalThumbUpRecordDO);

        return portalThumbUpRecordMapper.update(portalThumbUpRecordDO);
    }

    @Override
    public PortalThumbUpRecordDTO findEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException {
        logger.info("findEntity");
        PortalThumbUpRecordDO portalThumbUpRecordDO = new PortalThumbUpRecordDO();
        BeanUtils.copyProperties(portalThumbUpRecordDTO, portalThumbUpRecordDO);
        portalThumbUpRecordDO = portalThumbUpRecordMapper.findEntity(portalThumbUpRecordDO);
        if (null == portalThumbUpRecordDO) {
            return null;
        }
        BeanUtils.copyProperties(portalThumbUpRecordDO, portalThumbUpRecordDTO);
        return portalThumbUpRecordDTO;
    }

    @Override
    public PortalThumbUpRecordDTO findEntity(Long recordId) throws BaseException {
        logger.info("findEntity");
        PortalThumbUpRecordDTO portalThumbUpRecordDTO = new PortalThumbUpRecordDTO();
        portalThumbUpRecordDTO.setRecordId(recordId);
        portalThumbUpRecordDTO = findEntity(portalThumbUpRecordDTO);
        return portalThumbUpRecordDTO;
    }

    @Override
    public List<PortalThumbUpRecordDTO> getEntityList(Map map) throws BaseException {
        List<PortalThumbUpRecordDTO> dtoList = new ArrayList<>();
        List<PortalThumbUpRecordDO> doList = portalThumbUpRecordMapper.findPortalThumbUpRecordList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            PortalThumbUpRecordDTO portalThumbUpRecordDTO;
            for (PortalThumbUpRecordDO portalThumbUpRecordDO : doList) {
                portalThumbUpRecordDTO = new PortalThumbUpRecordDTO();
                BeanUtils.copyProperties(portalThumbUpRecordDO, portalThumbUpRecordDTO);
                dtoList.add(portalThumbUpRecordDTO);
            }
        }
        return dtoList;
    }

    @Override
    public PageInfo<PortalThumbUpRecordDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalThumbUpRecordDTO> dtoList = getEntityList(map);
        Integer totalRecord = portalThumbUpRecordMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalThumbUpRecordDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}
