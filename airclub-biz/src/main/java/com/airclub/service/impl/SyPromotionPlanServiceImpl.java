package com.airclub.service.impl;

import com.airclub.constant.PromotionPlanBelongClassEnum;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.core.ret.BaseException;
import com.airclub.model.*;
import com.airclub.domain.SyPromotionPlanDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyPromotionPlanMapper;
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
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("syPromotionPlanService")
public class SyPromotionPlanServiceImpl implements SyPromotionPlanService {

	private Logger logger = LoggerFactory.getLogger(SyPromotionPlanServiceImpl.class);

	@Autowired
	private SyPromotionPlanMapper syPromotionPlanMapper;
	
	@Autowired
	PortalUserService portalUserService;

	@Autowired
	private PortalTrackDetailServiceImpl portalTrackDetailService;

	@Autowired
	SequenceService sequenceService;
	
	@Override
	public SyPromotionPlanDTO addEntity(SyPromotionPlanDTO syPromotionPlanDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syPromotionPlanDto));
		SyPromotionPlanDO syPromotionPlanDo = new SyPromotionPlanDO();
		BeanUtils.copyProperties(syPromotionPlanDto, syPromotionPlanDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syPromotionPlanDo.setUserId(loginUserDTO.getUserId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		syPromotionPlanDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syPromotionPlanMapper.checkRepeat(syPromotionPlanDo);
		syPromotionPlanDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long planId = sequenceService.getSequenceId("SY_PROMOTION_PLAN.PLAN_ID_SEQ");
		syPromotionPlanDo.setPlanId(planId);
		syPromotionPlanDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syPromotionPlanDo.setPlanState("0AA");
		syPromotionPlanDo.setVersion(0L);
		if (StringUtils.isBlank(syPromotionPlanDo.getCompletionState())) {
			syPromotionPlanDo.setCompletionState("I");
		}
		if (null != syPromotionPlanDto.getPlannedCompletionTime()) {
			syPromotionPlanDo.setPlannedCompletionTime(ACDateUtils.getInstance().string2Date(syPromotionPlanDto.getPlannedCompletionTime(), ACDateUtils.PATTERN_DATE));
		}
		else {
			syPromotionPlanDo.setPlannedCompletionTime(ACDateUtils.getInstance().getCurrentDate());
		}
		record = syPromotionPlanMapper.add(syPromotionPlanDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syPromotionPlanDo, syPromotionPlanDto);
		return syPromotionPlanDto;
	}


	@Override
	public boolean deleteEntity(Long planId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(planId));
		SyPromotionPlanDO syPromotionPlanDo = new SyPromotionPlanDO();
		syPromotionPlanDo.setPlanId(planId);
		syPromotionPlanDo = syPromotionPlanMapper.findEntity(syPromotionPlanDo);
		if (null == syPromotionPlanDo) {
			throw new BaseException("not.found");
		}
		Map detailMap = new HashMap();
		detailMap.put("tenantId", syPromotionPlanDo.getTenantId());
		detailMap.put("trackFkId", syPromotionPlanDo.getPlanId());
		detailMap.put("trackType", "PP");
		List<PortalTrackDetailDTO> portalTrackDetailDTOList = portalTrackDetailService.findList(detailMap);
		if (CollectionUtils.isNotEmpty(portalTrackDetailDTOList)) {
			for (PortalTrackDetailDTO portalTrackDetailDTO : portalTrackDetailDTOList) {
				Boolean del = portalTrackDetailService.deleteEntity(portalTrackDetailDTO.getTrackId());
				if (!del) {
					throw new BaseException("delete.promotion.detail.fail");
				}
			}
		}
		return syPromotionPlanMapper.delEntity(planId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyPromotionPlanDTO syPromotionPlanDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syPromotionPlanDto));
		SyPromotionPlanDO syPromotionPlanDo = new SyPromotionPlanDO();
		BeanUtils.copyProperties(syPromotionPlanDto, syPromotionPlanDo);
		if (null != syPromotionPlanDto.getPlannedCompletionTime()) {
			syPromotionPlanDo.setPlannedCompletionTime(ACDateUtils.getInstance().string2Date(syPromotionPlanDto.getPlannedCompletionTime(), ACDateUtils.PATTERN_DATE));
		}
		// 实际完成时间，根据传入的判断来判断
		if (StringUtils.isNotBlank(syPromotionPlanDo.getCompletionState()) && "C".equalsIgnoreCase(syPromotionPlanDo.getCompletionState())) {
			syPromotionPlanDo.setActualCompletionTime(ACDateUtils.getInstance().getCurrentDate());
		}
		return syPromotionPlanMapper.update(syPromotionPlanDo);
	}

	@Override
	public SyPromotionPlanDTO findEntity(Long planId) throws BaseException {
		logger.info("findEntity");
		SyPromotionPlanDO syPromotionPlanDo = new SyPromotionPlanDO();
		syPromotionPlanDo.setPlanId(planId);
		syPromotionPlanDo = syPromotionPlanMapper.findEntity(syPromotionPlanDo);
		if (null == syPromotionPlanDo) {
			return null;
		}
		SyPromotionPlanDTO syPromotionPlanDto = new SyPromotionPlanDTO();
		BeanUtils.copyProperties(syPromotionPlanDo, syPromotionPlanDto);
		setCompletionTimeDO2DTO(syPromotionPlanDo, syPromotionPlanDto);
		return syPromotionPlanDto;
	}

	public void setCompletionTimeDO2DTO(SyPromotionPlanDO syPromotionPlanDo, SyPromotionPlanDTO syPromotionPlanDto) {
		if (null != syPromotionPlanDto.getBelongClass()) {
			syPromotionPlanDto.setBelongClassName(PromotionPlanBelongClassEnum.getName(String.valueOf(syPromotionPlanDto.getBelongClass())));
		}
		if (null != syPromotionPlanDo.getPlannedCompletionTime()) {
			syPromotionPlanDto.setPlannedCompletionTime(ACDateUtils.getInstance().date2String(syPromotionPlanDo.getPlannedCompletionTime(), ACDateUtils.PATTERN_DATE));
		}
		if (null != syPromotionPlanDo.getActualCompletionTime() && StringUtils.isNotBlank(syPromotionPlanDto.getCompletionState()) && "C".equalsIgnoreCase(syPromotionPlanDto.getCompletionState())) {
			syPromotionPlanDto.setActualCompletionTime(ACDateUtils.getInstance().date2String(syPromotionPlanDo.getActualCompletionTime(), ACDateUtils.PATTERN_DATE));
		}
	}

	public void setTrackDetail(SyPromotionPlanDTO syPromotionPlanDTO) throws BaseException {
		Map map = new HashMap();
		map.put("tenantId", syPromotionPlanDTO.getTenantId());
		map.put("trackFkId", syPromotionPlanDTO.getPlanId());
		map.put("trackType", "PP");
		List<PortalTrackDetailDTO> portalTrackDetailDTOList = portalTrackDetailService.findList(map);
		syPromotionPlanDTO.setPortalTrackDetailDTOList(portalTrackDetailDTOList);
	}

	@Override
	public PageInfo<SyPromotionPlanDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyPromotionPlanDTO> dtoList = new ArrayList<>();
		List<SyPromotionPlanDO> doList = syPromotionPlanMapper.findSyPromotionPlanList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			SyPromotionPlanDTO syPromotionPlanDTO;
			for (SyPromotionPlanDO syPromotionPlanDO : doList) {
				syPromotionPlanDTO = new SyPromotionPlanDTO();
				BeanUtils.copyProperties(syPromotionPlanDO, syPromotionPlanDTO);
				setCompletionTimeDO2DTO(syPromotionPlanDO, syPromotionPlanDTO);
				setTrackDetail(syPromotionPlanDTO);
				dtoList.add(syPromotionPlanDTO);
			}
		}

		Integer totalRecord = syPromotionPlanMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyPromotionPlanDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
