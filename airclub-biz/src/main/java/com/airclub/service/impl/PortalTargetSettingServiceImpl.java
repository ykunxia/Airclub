package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalTargetSettingDTO;
import com.airclub.domain.PortalTargetSettingDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalTargetSettingMapper;
import com.airclub.service.PortalTargetSettingService;
import com.airclub.service.SequenceService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.CurrencyUtil;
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
import java.util.List;
import java.util.Map;

@Service("portalTargetSettingService")
public class PortalTargetSettingServiceImpl implements PortalTargetSettingService {

    private Logger logger = LoggerFactory.getLogger(PortalTargetSettingServiceImpl.class);

	@Autowired
	private PortalTargetSettingMapper portalTargetSettingMapper;

	@Autowired
	SequenceService sequenceService;

	private PortalTargetSettingDO setStartAndEndForTargetObject(PortalTargetSettingDO portalTargetSettingDO) {
		if (portalTargetSettingDO == null
				|| StringUtils.isBlank(portalTargetSettingDO.getTargetType())
				|| StringUtils.isBlank(portalTargetSettingDO.getTargetObject())) {
			return portalTargetSettingDO;
		}
		String[] yearMonthArray = portalTargetSettingDO.getTargetObjectFormat().split("-");
		if ("year".equalsIgnoreCase(portalTargetSettingDO.getTargetType()) && StringUtils.isNumeric(yearMonthArray[0])) {
			portalTargetSettingDO.setDateBegin(ACDateUtils.getInstance().getStartDayOfYear(Integer.parseInt(yearMonthArray[0])));
			portalTargetSettingDO.setDateEnd(ACDateUtils.getInstance().getLastDayOfYear(Integer.parseInt(yearMonthArray[0])));
		}
		else if ("quarter".equalsIgnoreCase(portalTargetSettingDO.getTargetType())) {
			if (yearMonthArray.length != 2) {
				return portalTargetSettingDO;
			}
			String quarter = yearMonthArray[1];
			quarter = quarter.substring(quarter.length() - 1);
			int quarterInt = Integer.parseInt(quarter);
			String year = yearMonthArray[0];
			int yearInt = Integer.parseInt(year);
			portalTargetSettingDO.setDateBegin(ACDateUtils.getInstance().getStartDayOfQuarter(yearInt, quarterInt));
			portalTargetSettingDO.setDateEnd(ACDateUtils.getInstance().getLastDayOfQuarter(yearInt, quarterInt));
		}
		else if ("month".equalsIgnoreCase(portalTargetSettingDO.getTargetType())) {
			if (yearMonthArray.length != 2) {
				return portalTargetSettingDO;
			}
			String month = yearMonthArray[1];
			if (month.startsWith("0")) {
				month = month.substring(month.length() - 1);
			}
			int monthInt = Integer.parseInt(month);
			String year = yearMonthArray[0];
			int yearInt = Integer.parseInt(year);
			portalTargetSettingDO.setDateBegin(ACDateUtils.getInstance().getStartDayOfMonth(yearInt, monthInt));
			portalTargetSettingDO.setDateEnd(ACDateUtils.getInstance().getLastDayOfMonth(yearInt, monthInt));
		}
		else if ("week".equalsIgnoreCase(portalTargetSettingDO.getTargetType())) {
			if (yearMonthArray.length != 2) {
				return portalTargetSettingDO;
			}
			String week = yearMonthArray[1];
			week = week.substring(0, week.length() - 1);
			int weekInt = Integer.parseInt(week);
			String year = yearMonthArray[0];
			int yearInt = Integer.parseInt(year);
			portalTargetSettingDO.setDateBegin(ACDateUtils.getInstance().getStartDayOfWeek(yearInt, weekInt));
			portalTargetSettingDO.setDateEnd(ACDateUtils.getInstance().getLastDayOfWeek(yearInt, weekInt));
		}

		return portalTargetSettingDO;
	}

	@Override
	public PortalTargetSettingDTO addEntity(PortalTargetSettingDTO portalTargetSettingDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalTargetSettingDto));
		PortalTargetSettingDO portalTargetSettingDo = new PortalTargetSettingDO();
		BeanUtils.copyProperties(portalTargetSettingDto, portalTargetSettingDo);
		portalTargetSettingDo.setTargetValue(CurrencyUtil.display2DbValue(portalTargetSettingDto.getTargetValue()));
		portalTargetSettingDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalTargetSettingMapper.checkRepeat(portalTargetSettingDo);
		portalTargetSettingDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long targetId = sequenceService.getSequenceId("PORTAL_TARGET_SETTING.TARGET_ID_SEQ");
		portalTargetSettingDo.setTargetId(targetId);
		portalTargetSettingDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalTargetSettingDo.setTargetState("0AA");
		portalTargetSettingDo.setVersion(0);
		portalTargetSettingDo = setStartAndEndForTargetObject(portalTargetSettingDo);
		record = portalTargetSettingMapper.add(portalTargetSettingDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalTargetSettingDo, portalTargetSettingDto);
		return portalTargetSettingDto;
	}

	@Override
	public boolean deleteEntity(Long targetId) throws BaseException {
		logger.info("deleteEntity");
		PortalTargetSettingDO portalTargetSettingDo = new PortalTargetSettingDO();
		portalTargetSettingDo.setTargetId(targetId);
		portalTargetSettingDo = portalTargetSettingMapper.findEntity(portalTargetSettingDo);
		if (null == portalTargetSettingDo) {
			throw new BaseException("not.found");
		}
		return portalTargetSettingMapper.delEntity(targetId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalTargetSettingDTO portalTargetSettingDto) throws BaseException {
		logger.info("updateEntity");
		PortalTargetSettingDO portalTargetSettingDo = new PortalTargetSettingDO();
		BeanUtils.copyProperties(portalTargetSettingDto, portalTargetSettingDo);
		portalTargetSettingDo.setTargetValue(CurrencyUtil.display2DbValue(portalTargetSettingDto.getTargetValue()));
		portalTargetSettingDo = setStartAndEndForTargetObject(portalTargetSettingDo);
		return portalTargetSettingMapper.update(portalTargetSettingDo);
	}

	@Override
	public PortalTargetSettingDTO findEntity(Long targetId) throws BaseException {
		logger.info("findEntity");
		PortalTargetSettingDO portalTargetSettingDo = new PortalTargetSettingDO();
		portalTargetSettingDo.setTargetId(targetId);
		portalTargetSettingDo = portalTargetSettingMapper.findEntity(portalTargetSettingDo);
		if (null == portalTargetSettingDo) {
			return null;
		}
		PortalTargetSettingDTO portalTargetSettingDto = new PortalTargetSettingDTO();
		BeanUtils.copyProperties(portalTargetSettingDo, portalTargetSettingDto);
		portalTargetSettingDto.setTargetValue(CurrencyUtil.dbValue2Display(portalTargetSettingDo.getTargetValue()));
		return portalTargetSettingDto;
	}

	@Override
	public List<PortalTargetSettingDTO> queryEntityList(Map map) throws BaseException {
		List<PortalTargetSettingDTO> dtoList = new ArrayList<>();
		List<PortalTargetSettingDO> doList = portalTargetSettingMapper.findPortalTargetSettingList(map);

		if (CollectionUtils.isNotEmpty(doList)) {
			PortalTargetSettingDTO portalTargetSettingDTO;
			for (PortalTargetSettingDO portalTargetSettingDO : doList) {
				portalTargetSettingDTO = new PortalTargetSettingDTO();
				BeanUtils.copyProperties(portalTargetSettingDO, portalTargetSettingDTO);
				portalTargetSettingDTO.setTargetValue(CurrencyUtil.dbValue2Display(portalTargetSettingDO.getTargetValue()));
				dtoList.add(portalTargetSettingDTO);
			}
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalTargetSettingDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalTargetSettingDTO> dtoList = queryEntityList(map);
		Integer totalRecord = portalTargetSettingMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalTargetSettingDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
