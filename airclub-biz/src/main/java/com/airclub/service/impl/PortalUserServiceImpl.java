package com.airclub.service.impl;

import com.airclub.config.ConfigProperties;
import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.domain.PortalUserDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.mapper.PortalUserMapper;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.airclub.util.AesUtil;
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
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


@Service
public class PortalUserServiceImpl implements PortalUserService {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    PortalUserMapper portalUserMapper;

    @Autowired
    SequenceService sequenceService;

    java.util.Date utilDate = new java.util.Date();

    @Autowired
    ConfigProperties configProperties;

    @Autowired
    PortalJobUserService portalJobUserService;


    @Autowired
    CrStaffMapper crStaffMapper;

    @Autowired
    CrStaffService crStaffService;

//	@Value("${aes.encrypt.keyword:abcdefgabcdefg12}")
//	String aesKeyWorld;
//
//	@Value("${default.password:1234567}")
//	String defaultPassWord;

    @Override
    public Long addPortalUser(PortalUserDTO portalUserDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalUserDTO));
        PortalUserDO portalUserDO = new PortalUserDO();
        BeanUtils.copyProperties(portalUserDTO, portalUserDO);

        Map qryMap = new HashMap();
		qryMap.put("userCode", portalUserDTO.getUserCode());
		Integer count = portalUserMapper.existUserCode(qryMap);
		if (count > 0) {
			throw new BaseException("account.exist.validate.fail", portalUserDTO.getUserCode());
		}

		// 注册账号时如果没有指定密码，赋值默认密码
		String userPwd = portalUserDO.getUserPwd();
		if (StringUtils.isEmpty(userPwd)) {
			userPwd = configProperties.getDefaultPassWord();
		}
		try {
			// 密文的密码
			String encryptUserPwd = AesUtil.aesEncrypt(userPwd, configProperties.getAesKeyWorld());
			portalUserDO.setUserPwd(encryptUserPwd);
		}
		catch (Exception ex) {
			portalUserDO.setUserPwd("t6PYKcXlHe1DKTlRE5Ap5g==");
		}
        Long userId = sequenceService.getSequenceId("PORTAL_USER.USER_ID_SEQ");
        portalUserDO.setUserId(userId);
        portalUserDO.setUserState("0AA");
        portalUserDO.setGmtCreated(new Date(utilDate.getTime()));
        portalUserDO.setVersion(0L);
        portalUserDO.setTodayLoginTimes(0);
        portalUserDO.setLoginTimes(0);
        if (portalUserMapper.insert(portalUserDO) == 1) {
            return userId;
        }
        return null;
    }

    @Override
    public int batchAdd(List<PortalUserDTO> portalUserDTOList) throws BaseException {
        if (logger.isInfoEnabled()) {
            logger.info("=======portalUserDTOList:{}", JSON.toJSONString(portalUserDTOList));
        }
        if (CollectionUtils.isEmpty(portalUserDTOList)) {
            return 0;
        }

        // 批量检验
        batchAddCheck(portalUserDTOList);
        List<PortalUserDO> portalUserDOList = new ArrayList<>();
        int userRecord;
        for (PortalUserDTO portalUserDTO : portalUserDTOList) {
            PortalUserDO portalUserDO = new PortalUserDO();
            BeanUtils.copyProperties(portalUserDTO, portalUserDO);
            // 注册账号时如果没有指定密码，赋值默认密码
            String userPwd = portalUserDO.getUserPwd();
            if (StringUtils.isEmpty(userPwd)) {
                userPwd = configProperties.getDefaultPassWord();
            }
            try {
                // 密文的密码
                String encryptUserPwd = AesUtil.aesEncrypt(userPwd, configProperties.getAesKeyWorld());
                portalUserDO.setUserPwd(encryptUserPwd);
            }
            catch (Exception ex) {
                portalUserDO.setUserPwd("t6PYKcXlHe1DKTlRE5Ap5g==");
            }
            Long userId = sequenceService.getSequenceId("PORTAL_USER.USER_ID_SEQ");
            portalUserDO.setUserId(userId);
            portalUserDO.setUserState("0AA");
            portalUserDO.setGmtCreated(new Date(utilDate.getTime()));
            portalUserDO.setVersion(0L);
            portalUserDO.setTodayLoginTimes(0);
            portalUserDO.setLoginTimes(0);
            portalUserDOList.add(portalUserDO);
        }
        userRecord = portalUserMapper.batchAdd(portalUserDOList);
        return userRecord;
    }

    /**
     * 批量新增检验
     * @param portalUserDTOList
     * @return
     * @throws BaseException
     */
    private boolean batchAddCheck(List<PortalUserDTO> portalUserDTOList) throws BaseException {
        Long tenantId = null;
        for (PortalUserDTO portalUserDTO : portalUserDTOList) {
            if (org.apache.commons.lang3.StringUtils.isBlank(portalUserDTO.getUserName())) {
                String[] args = {portalUserDTO.getExcelRowIndex(), "学生姓名"};
                throw new BaseException("excel.data.check.cannot.empty", args);
            }
            if (org.apache.commons.lang3.StringUtils.isBlank(portalUserDTO.getUserCode())) {
                String[] args = {portalUserDTO.getExcelRowIndex(), "学生电话"};
                throw new BaseException("excel.data.check.cannot.empty", args);
            }
            if (null == tenantId && null != portalUserDTO.getTenantId()) {
                tenantId = portalUserDTO.getTenantId();
            }
        }
        if (null == tenantId) {
            throw new BaseException("non-empty.validate.fail", "租户标识");
        }

        List<String> userCodeList = portalUserDTOList.stream().map(PortalUserDTO::getUserCode).collect(Collectors.toList());
        Map qryStaffMap = new HashMap();
        qryStaffMap.put("tenantId", tenantId);
        qryStaffMap.put("userCodeList", userCodeList);
        List<PortalUserDO> portalUserDOList = portalUserMapper.findPortalUserListByTelList(qryStaffMap);
        if (CollectionUtils.isNotEmpty(portalUserDOList)) {
            userCodeList = portalUserDOList.stream().map(PortalUserDO::getUserCode).collect(Collectors.toList());
            throw new BaseException("excel.data.check.student.tel.repeat", String.join(",", userCodeList));
        }
        return true;
    }

    @Override
    public PortalUserDTO findPortalUserById(Long userId) {
        PortalUserDTO portalUserDTO = new PortalUserDTO();
        PortalUserDO portalUserDO = portalUserMapper.selectByPrimaryKey(userId);
        if (null == portalUserDO) {
            return null;
        }
        BeanUtils.copyProperties(portalUserDO, portalUserDTO);
        return portalUserDTO;
    }

    @Override
    public PortalUserDTO findPortalUser(PortalUserDTO portalUserDTO) {
        PortalUserDO portalUserDO = new PortalUserDO();
        BeanUtils.copyProperties(portalUserDTO, portalUserDO);
        PortalUserDO loginPortalUser = portalUserMapper.userLogin(portalUserDO);
        if (null == loginPortalUser) {
            logger.error("dont found.[{}]", JSON.toJSONString(portalUserDO));
        }
        else {
            BeanUtils.copyProperties(loginPortalUser, portalUserDTO);
            return portalUserDTO;
        }
        return null;
    }

    @Override
    public Integer disablePortalUser(Long userId) {
        PortalUserDO portalUserDO;
        portalUserDO = portalUserMapper.selectByPrimaryKey(userId);
        if (portalUserDO != null) {
            portalUserDO.setVersion(portalUserDO.getVersion() + 1);
            portalUserDO.setGmtModified(new Date(utilDate.getTime()));
            portalUserDO.setUserState("0BA");
            return portalUserMapper.updateByPrimaryKey(portalUserDO);
        }
        return 0;
    }

    @Override
    public Integer enablePortalUser(Long userId) {
        PortalUserDO portalUserDO;
        portalUserDO = portalUserMapper.selectByPrimaryKey(userId);
        if (portalUserDO != null) {
            portalUserDO.setVersion(portalUserDO.getVersion() + 1);
            portalUserDO.setGmtModified(new Date(utilDate.getTime()));
            portalUserDO.setUserState("0AA");
            return portalUserMapper.updateByPrimaryKey(portalUserDO);
        }
        return 0;
    }

    @Override
    public Integer deletePortalUser(Long userId) {
        logger.info("deleteEntity:{}", JSON.toJSONString(userId));
		PortalUserDO portalUserDO;
		portalUserDO = portalUserMapper.selectByPrimaryKey(userId);
		if (portalUserDO != null) {
			portalUserDO.setVersion(portalUserDO.getVersion() + 1);
			portalUserDO.setGmtModified(new Date(utilDate.getTime()));
			portalUserDO.setUserState("0XX");
			return portalUserMapper.updateByPrimaryKey(portalUserDO);
		}
		return 0;
    }

    @Override
    public Integer updatePortalUser(PortalUserDTO portalUserDTO) throws BaseException {
        logger.info("updateEntity:{}", JSON.toJSONString(portalUserDTO));
        if (null == portalUserDTO || null == portalUserDTO.getUserId()) {
            throw new BaseException("non-empty.validate.fail", "userId");
        }
        PortalUserDO portalUserDO;
        portalUserDO = portalUserMapper.selectByPrimaryKey(portalUserDTO.getUserId());
        if (null == portalUserDO) {
            throw new BaseException("not.found");
        }
        if (StringUtils.isNotEmpty(portalUserDTO.getUserCode())) {
            Map qryMap = new HashMap();
            qryMap.put("userCode", portalUserDTO.getUserCode());
            List<PortalUserDO> list = portalUserMapper.findPortalUserList(qryMap);
            List<PortalUserDO> _list = list.stream().filter(obj -> !obj.getUserId().equals(portalUserDO.getUserId())).collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(_list)) {
                throw new BaseException("account.exist.validate.fail", portalUserDTO.getUserCode());
            }
        }
        BeanUtils.copyProperties(portalUserDTO, portalUserDO);
        portalUserDO.setGmtModified(ACDateUtils.getInstance().getCurrentDate());
        Map map = new HashMap();
        map.put("userId", portalUserDO.getUserId());
        Map userDTOMap = portalUserMapper.getObj(map);
        Integer updateRecord = portalUserMapper.update(portalUserDO);
        if (null != MapUtils.getLong(userDTOMap, "staffId")) {
            CrStaffDO crStaffDO = new CrStaffDO();
            crStaffDO.setStaffId(MapUtils.getLong(userDTOMap, "staffId"));
            crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
            crStaffDO.setStaffName(portalUserDO.getUserName());
            crStaffDO.setStaffTel(portalUserDO.getUserNbr());
            Integer updateStaffRecord = crStaffMapper.update(crStaffDO);
            if (updateStaffRecord != 1) {
                throw new BaseException("modify.fail");
            }
        }
        return updateRecord;
    }

    @Override
    public Integer updateLoginInfo(PortalUserDTO portalUserDTO) {
        logger.info("updateEntity:{}", JSON.toJSONString(portalUserDTO));
        PortalUserDO portalUserDO;
        portalUserDO = portalUserMapper.selectByPrimaryKey(portalUserDTO.getUserId());
        if (portalUserDO != null) {
            BeanUtils.copyProperties(portalUserDTO, portalUserDO);
            portalUserDO.setGmtModified(ACDateUtils.getInstance().getDayBegin());
            return portalUserMapper.loginInfoUpdate(portalUserDO);
        }
        return null;
    }

    @Override
    public List<PortalUserDTO> qryEntityList(Map map) throws BaseException {
        List<PortalUserDTO> dtoList = new ArrayList<>();
        List<PortalUserDO> doList = portalUserMapper.findPortalUserList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalUserDTO.class);
        }
        return dtoList;
    }


    @Override
	public PageInfo<PortalUserDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalUserDTO> dtoList = new ArrayList<>();
		List<PortalUserDO> doList = portalUserMapper.findPortalUserList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalUserDTO.class);
		}
		// 判断有哪些人在该岗位上任职
		if (null != MapUtils.getLong(map, "jobId")) {
            Map qryJobUser = new HashMap();
            qryJobUser.put("jobId", MapUtils.getLong(map, "jobId"));
            List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findList(qryJobUser);
            // List -> Map
            Map<Long, PortalJobUserDTO> mapPortalJobUserDTO = portalJobUserDTOList.stream().collect(Collectors.toMap(PortalJobUserDTO::getUserId, Function.identity(), (key1, key2) -> key2));
            for (PortalUserDTO portalUserDTO : dtoList) {
                if (null != mapPortalJobUserDTO.get(portalUserDTO.getUserId())) {
                    portalUserDTO.setJobSelectedStaff("Y");
                }
            }
        }
        Integer totalRecord = portalUserMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalUserDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
	}
}
