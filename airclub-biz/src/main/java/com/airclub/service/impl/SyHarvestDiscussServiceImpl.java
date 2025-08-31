package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.*;
import com.airclub.domain.SyHarvestDiscussDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyHarvestDiscussMapper;
import com.airclub.service.PortalMessageRemindService;
import com.airclub.service.SyHarvestDiscussService;
import com.airclub.service.SequenceService;
import com.airclub.service.SyHarvestService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("syHarvestDiscussService")
public class SyHarvestDiscussServiceImpl implements SyHarvestDiscussService {

	private Logger logger = LoggerFactory.getLogger(SyHarvestDiscussServiceImpl.class);

	@Autowired
	private SyHarvestDiscussMapper syHarvestDiscussMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	private PortalMessageRemindService portalMessageRemindService;

	@Autowired
	private SyHarvestService syHarvestService;

	@Override
	public SyHarvestDiscussDTO addEntity(SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syHarvestDiscussDto));
		SyHarvestDiscussDO syHarvestDiscussDo = new SyHarvestDiscussDO();
		BeanUtils.copyProperties(syHarvestDiscussDto, syHarvestDiscussDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syHarvestDiscussDo.setUserId(loginUserDTO.getUserId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		if (null != syHarvestDiscussDo.getParentDiscussId()) {
			SyHarvestDiscussDTO parentObj = findEntity(syHarvestDiscussDo.getParentDiscussId());
			if (null != parentObj) {
				syHarvestDiscussDo.setHarvestId(parentObj.getHarvestId());
			}
		}
		syHarvestDiscussDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syHarvestDiscussMapper.checkRepeat(syHarvestDiscussDo);
		syHarvestDiscussDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long discussId = sequenceService.getSequenceId("SY_HARVEST_DISCUSS.DISCUSS_ID_SEQ");
		syHarvestDiscussDo.setDiscussId(discussId);
		syHarvestDiscussDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syHarvestDiscussDo.setDiscussState("0AA");
		syHarvestDiscussDo.setVersion(0L);
		record = syHarvestDiscussMapper.add(syHarvestDiscussDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syHarvestDiscussDo, syHarvestDiscussDto);
		PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
		portalMessageRemindDTO.setMessageFkType("C");
		portalMessageRemindDTO.setMessageFkId(syHarvestDiscussDto.getDiscussId());
		portalMessageRemindDTO.setMessageFlag("0");
		SyHarvestDTO syHarvestDTO = syHarvestService.findEntity(syHarvestDiscussDto.getHarvestId());
		portalMessageRemindDTO.setMessageToUserId(syHarvestDTO.getUserId());
		portalMessageRemindDTO.setTenantId(syHarvestDTO.getTenantId());
		portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
		if (null == portalMessageRemindDTO) {
			throw new BaseException("add.message.remind.fail");
		}
		return syHarvestDiscussDto;
	}

	@Override
	public boolean deleteEntity(Long discussId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(discussId));
		// 有子评论的不让删除
//		Map qryMap = new HashMap();
//		qryMap.put("parentDiscussId", discussId);
//		List<SyHarvestDiscussDTO> syHarvestDiscussDTOList = findList(qryMap);
//		if (CollectionUtils.isNotEmpty(syHarvestDiscussDTOList)) {
//			throw new BaseException("delete.fail.link.data");
//		}
		SyHarvestDiscussDO syHarvestDiscussDo = new SyHarvestDiscussDO();
		syHarvestDiscussDo.setDiscussId(discussId);
		syHarvestDiscussDo = syHarvestDiscussMapper.findEntity(syHarvestDiscussDo);
		if (null == syHarvestDiscussDo) {
			throw new BaseException("not.found");
		}
		return syHarvestDiscussMapper.delEntity(discussId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syHarvestDiscussDto));
		SyHarvestDiscussDO syHarvestDiscussDo = new SyHarvestDiscussDO();
		BeanUtils.copyProperties(syHarvestDiscussDto, syHarvestDiscussDo);
		return syHarvestDiscussMapper.update(syHarvestDiscussDo);
	}

	@Override
	public SyHarvestDiscussDTO findEntity(Long discussId) throws BaseException {
		logger.info("findEntity");
		SyHarvestDiscussDO syHarvestDiscussDo = new SyHarvestDiscussDO();
		syHarvestDiscussDo.setDiscussId(discussId);
		syHarvestDiscussDo = syHarvestDiscussMapper.findEntity(syHarvestDiscussDo);
		if (null == syHarvestDiscussDo) {
			return null;
		}
		SyHarvestDiscussDTO syHarvestDiscussDto = new SyHarvestDiscussDTO();
		BeanUtils.copyProperties(syHarvestDiscussDo, syHarvestDiscussDto);
		return syHarvestDiscussDto;
	}

	@Override
	public List<SyHarvestDiscussDTO> findList(Map map) throws BaseException {
		List<SyHarvestDiscussDTO> dtoList = new ArrayList<>();
		List<SyHarvestDiscussDO> doList = syHarvestDiscussMapper.findSyHarvestDiscussList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyHarvestDiscussDTO.class);
		}
		return dtoList;
	}

	@Override
	public PageInfo<SyHarvestDiscussDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyHarvestDiscussDTO> dtoList = findList(map);
		List<Long> parentDiscussIdList = dtoList.stream().map(item -> item.getDiscussId()).distinct().collect(Collectors.toList());
		Map parentDiscussIdMap = new HashMap();
		parentDiscussIdMap.put("parentDiscussIdList", parentDiscussIdList);
		List<SyHarvestDiscussDTO> discussSonList = findList(parentDiscussIdMap);
		if (CollectionUtils.isNotEmpty(dtoList)) {
			for (SyHarvestDiscussDTO dto : dtoList) {
				List<SyHarvestDiscussDTO> discussEntityDiscussList = new ArrayList<>();
				discussEntityDiscussList = discussSonList.stream().filter(obj -> obj.getParentDiscussId().equals(dto.getDiscussId())).collect(Collectors.toList());
				dto.setMessageNum(Long.valueOf(discussEntityDiscussList.size()));
			}
		}

		Integer totalRecord = syHarvestDiscussMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyHarvestDiscussDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
