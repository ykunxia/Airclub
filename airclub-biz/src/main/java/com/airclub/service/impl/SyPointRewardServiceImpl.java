package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrCollectionStaffDO;
import com.airclub.domain.CrStaffDO;
import com.airclub.domain.SyPointRewardDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.mapper.SyPointRewardMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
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

@Service("SyPointRewardService")
public class SyPointRewardServiceImpl implements SyPointRewardService {

    private Logger logger = LoggerFactory.getLogger(SyPointRewardServiceImpl.class);

    @Autowired
    private SyPointRewardMapper syPointRewardMapper;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    private SyPointConfigService syPointConfigService;

    @Autowired
    private SyPointRecordService syPointRecordService;

    @Autowired
    private CrStaffService crStaffService;

    @Autowired
    private CrStaffMapper crStaffMapper;

    @Override
    public SyPointRewardDTO addEntity(SyPointRewardDTO syPointRewardDto) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(syPointRewardDto));
        SyPointRewardDO syPointRewardDo = new SyPointRewardDO();
        BeanUtils.copyProperties(syPointRewardDto, syPointRewardDo);
        syPointRewardDo.setGmtModified(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
//        Integer record = syPointRewardMapper.checkRepeat(syPointRewardDo);
        syPointRewardDo.setGmtModified(null);
//        if (record > 0) {
//            throw new BaseException("repeat.check.fail");
//        }
        Long rewardId = sequenceService.getSequenceId("SY_POINT_REWARD.REWARD_ID_SEQ");
        syPointRewardDo.setRewardId(rewardId);
        syPointRewardDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syPointRewardDo.setVersion(0L);
        syPointRewardDo.setRewardState("0AA");
        if (null == syPointRewardDo.getStaffId()) {
            PortalUserDTO userDTO = portalUserService.findPortalUserById(syPointRewardDo.getUserId());
            CrStaffDTO crStaffDTO = new CrStaffDTO();
            crStaffDTO.setStaffName(userDTO.getUserName());
            crStaffDTO.setStaffSort(0f);
            crStaffDTO.setStaffTel(userDTO.getUserNbr());
            crStaffDTO.setTenantId(userDTO.getTenantId());
            // 添加员工
            crStaffDTO.setPointTotalValue(syPointRewardDo.getRewardPointValue());
            crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
            if (null == crStaffDTO) {
                throw new BaseException("add.staff.fail");
            }
            userDTO.setStaffId(crStaffDTO.getStaffId());
            portalUserService.updatePortalUser(userDTO);
            syPointRewardDo.setStaffId(crStaffDTO.getStaffId());
        }
        if (null == syPointRewardDo.getRwardPointDesc()) {
            syPointRewardDo.setRwardPointDesc("积分奖励");
        }
        Integer record = syPointRewardMapper.add(syPointRewardDo);
        if (null == record || record <= 0) {
            return null;
        }
        addPoint(syPointRewardDo);
        BeanUtils.copyProperties(syPointRewardDo, syPointRewardDto);

        return syPointRewardDto;
    }

    public void addPoint(SyPointRewardDO syPointRewardDo) throws BaseException {
        // 添加积分
        PortalUserDTO userDTO = portalUserService.findPortalUserById(syPointRewardDo.getUserId());
        // 判断是否有员工信息
        // if (null == userDTO.getStaffId()) {
        //     CrStaffDTO crStaffDTO = new CrStaffDTO();
        //     crStaffDTO.setStaffName(userDTO.getUserName());
        //     crStaffDTO.setStaffSort(0f);
        //     crStaffDTO.setStaffTel(userDTO.getUserNbr());
        //     crStaffDTO.setTenantId(userDTO.getTenantId());
        //     // 添加员工
        //     crStaffDTO.setPointTotalValue(syPointRewardDo.getRewardPointValue());
        //     crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
        //     if (null == crStaffDTO) {
        //         throw new BaseException("add.staff.fail");
        //     }
        //     syPointRewardDo.setStaffId(crStaffDTO.getStaffId());
        //
        //     SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
        //     syPointRecordDTO.setRewardId(syPointRewardDo.getRewardId());
        //     syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
        //     syPointRecordDTO.setPointValue(syPointRewardDo.getRewardPointValue());
        //     syPointRecordDTO.setTenantId(syPointRewardDo.getTenantId());
        //     syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
        //     if (null == syPointRecordDTO) {
        //         throw new BaseException("add.pointRecord.fail");
        //     }
        //     // user表添加staffId
        //     userDTO.setStaffId(crStaffDTO.getStaffId());
        //     portalUserService.updatePortalUser(userDTO);
        // }
        // else {
            CrStaffDO crStaffDO = new CrStaffDO();
            crStaffDO.setStaffId(userDTO.getStaffId());
            crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
            CrStaffDTO crStaffDTO = new CrStaffDTO();
            BeanUtils.copyProperties(crStaffDO, crStaffDTO);
            SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
            syPointRecordDTO.setRewardId(syPointRewardDo.getRewardId());
            syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
            syPointRecordDTO.setPointValue(syPointRewardDo.getRewardPointValue());
            syPointRecordDTO.setTenantId(syPointRewardDo.getTenantId());
            syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
            if (null == syPointRecordDTO) {
                throw new BaseException("add.pointRecord.fail");
            }

            // 修改积分总数
            crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointRewardDo.getRewardPointValue());
            Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
            if (updateRecord != 1) {
                throw new BaseException("modify.fail");
            }
        // }
    }


    @Override
    public boolean deleteEntity(Long rewardId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(rewardId));
        SyPointRewardDO syPointRewardDo = new SyPointRewardDO();
        syPointRewardDo.setRewardId(rewardId);
        syPointRewardDo = syPointRewardMapper.findEntity(syPointRewardDo);
        // 删除积分记录
        Map map = new HashMap();
        map.put("staffId", syPointRewardDo.getStaffId());
        map.put("rewardId", syPointRewardDo.getRewardId());
        List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
        if (CollectionUtils.isNotEmpty(syPointRecordDTOList)) {
            SyPointRecordDTO syPointRecordDTO = syPointRecordDTOList.get(0);
            Boolean delRecord = syPointRecordService.deleteEntity(syPointRecordDTO.getRecordId());
            if (!delRecord) {
                throw new BaseException("delete.point.record.fail");
            }
        }
        else {
            throw new BaseException("not.found");
        }

        // 积分总数调整
        CrStaffDO crStaffDO = new CrStaffDO();
        crStaffDO.setStaffId(syPointRewardDo.getStaffId());
        crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
        CrStaffDTO crStaffDTO = new CrStaffDTO();
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);
        crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() - syPointRewardDo.getRewardPointValue());
        Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
        if (updateRecord != 1) {
            throw new BaseException("modify.fail");
        }

        if (null == syPointRewardDo) {
            throw new BaseException("not.found");
        }
        return syPointRewardMapper.delEntity(rewardId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyPointRewardDTO syPointRewardDto) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(syPointRewardDto));
        SyPointRewardDO syPointRewardDo = new SyPointRewardDO();
        if (null == findEntity(syPointRewardDto.getRewardId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(syPointRewardDto, syPointRewardDo);
        // 修改积分记录
        Map map = new HashMap();
        map.put("staffId", syPointRewardDo.getStaffId());
        map.put("rewardId", syPointRewardDo.getRewardId());
        Long updatePointValue = 0l;
        List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
        if (CollectionUtils.isNotEmpty(syPointRecordDTOList)) {
            SyPointRecordDTO syPointRecordDTO = syPointRecordDTOList.get(0);
            updatePointValue = syPointRewardDo.getRewardPointValue() - syPointRecordDTO.getPointValue();
            syPointRecordDTO.setPointValue(syPointRewardDo.getRewardPointValue());
            Integer updateRecord = syPointRecordService.updateEntity(syPointRecordDTO);
            if (updateRecord != 1) {
                throw new BaseException("update.point.record.fail");
            }
        }
        else {
            throw new BaseException("not.found");
        }

        // 积分总数调整
        CrStaffDO crStaffDO = new CrStaffDO();
        crStaffDO.setStaffId(syPointRewardDo.getStaffId());
        crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
        CrStaffDTO crStaffDTO = new CrStaffDTO();
        BeanUtils.copyProperties(crStaffDO, crStaffDTO);
        crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + updatePointValue);
        Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
        if (updateRecord != 1) {
            throw new BaseException("modify.fail");
        }
        return syPointRewardMapper.update(syPointRewardDo);
    }


    @Override
    public SyPointRewardDTO findEntity(SyPointRewardDTO syPointRewardDto) throws BaseException {
        logger.info("findEntity");
        SyPointRewardDO syPointRewardDo = new SyPointRewardDO();
        BeanUtils.copyProperties(syPointRewardDto, syPointRewardDo);
        syPointRewardDo = syPointRewardMapper.findEntity(syPointRewardDo);
        if (null == syPointRewardDo) {
            return null;
        }
        BeanUtils.copyProperties(syPointRewardDo, syPointRewardDto);
        return syPointRewardDto;
    }

    @Override
    public SyPointRewardDTO findEntity(Long rewardId) throws BaseException {
        SyPointRewardDTO spPaymentClassDTO = new SyPointRewardDTO();
        spPaymentClassDTO.setRewardId(rewardId);
        return findEntity(spPaymentClassDTO);
    }

    @Override
    public PageInfo<SyPointRewardDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyPointRewardDTO> dtoList = new ArrayList<>();
        List<SyPointRewardDO> doList = syPointRewardMapper.findSyPointRewardList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, SyPointRewardDTO.class);
        }
        Integer totalRecord = syPointRewardMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyPointRewardDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}

