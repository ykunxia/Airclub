package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalSuggestFeedbackDTO;
import com.airclub.domain.PortalSuggestFeedbackDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalSuggestFeedbackMapper;
import com.airclub.service.CommonService;
import com.airclub.service.PortalSuggestFeedbackService;
import com.airclub.service.SequenceService;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service("portalSuggestFeedbackService")
public class PortalSuggestFeedbackServiceImpl implements PortalSuggestFeedbackService {

	private Logger logger = LoggerFactory.getLogger(PortalSuggestFeedbackServiceImpl.class);

	@Autowired
	private PortalSuggestFeedbackMapper portalSuggestFeedbackMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	CommonService commonService;

	@Override
	public PortalSuggestFeedbackDTO addEntity(PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalSuggestFeedbackDto));
		PortalSuggestFeedbackDO portalSuggestFeedbackDo = new PortalSuggestFeedbackDO();
		BeanUtils.copyProperties(portalSuggestFeedbackDto, portalSuggestFeedbackDo);
		portalSuggestFeedbackDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalSuggestFeedbackMapper.checkRepeat(portalSuggestFeedbackDo);
		portalSuggestFeedbackDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long feedbackId = sequenceService.getSequenceId("PORTAL_SUGGEST_FEEDBACK.FEEDBACK_ID_SEQ");
		portalSuggestFeedbackDo.setFeedbackId(feedbackId);
		portalSuggestFeedbackDo.setUserId(commonService.getAuthUserId());
		portalSuggestFeedbackDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalSuggestFeedbackDo.setFeedbackState("0AA");
		portalSuggestFeedbackDo.setVersion(0);
		record = portalSuggestFeedbackMapper.add(portalSuggestFeedbackDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalSuggestFeedbackDo, portalSuggestFeedbackDto);
		return portalSuggestFeedbackDto;
	}

	@Override
	public boolean deleteEntity(Long feedbackId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(feedbackId));
		PortalSuggestFeedbackDO portalSuggestFeedbackDo = new PortalSuggestFeedbackDO();
		portalSuggestFeedbackDo.setFeedbackId(feedbackId);
		portalSuggestFeedbackDo = portalSuggestFeedbackMapper.findEntity(portalSuggestFeedbackDo);
		if (null == portalSuggestFeedbackDo) {
			throw new BaseException("not.found");
		}
		return portalSuggestFeedbackMapper.delEntity(feedbackId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalSuggestFeedbackDto));
		PortalSuggestFeedbackDO portalSuggestFeedbackDo = new PortalSuggestFeedbackDO();
		BeanUtils.copyProperties(portalSuggestFeedbackDto, portalSuggestFeedbackDo);
		return portalSuggestFeedbackMapper.update(portalSuggestFeedbackDo);
	}

	@Override
	public PortalSuggestFeedbackDTO findEntity(Long feedbackId) throws BaseException {
		logger.info("findEntity");
		PortalSuggestFeedbackDO portalSuggestFeedbackDo = new PortalSuggestFeedbackDO();
		portalSuggestFeedbackDo.setFeedbackId(feedbackId);
		portalSuggestFeedbackDo = portalSuggestFeedbackMapper.findEntity(portalSuggestFeedbackDo);
		if (null == portalSuggestFeedbackDo) {
			return null;
		}
		PortalSuggestFeedbackDTO portalSuggestFeedbackDto = new PortalSuggestFeedbackDTO();
		BeanUtils.copyProperties(portalSuggestFeedbackDo, portalSuggestFeedbackDto);
		return portalSuggestFeedbackDto;
	}

	@Override
	public PageInfo<PortalSuggestFeedbackDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalSuggestFeedbackDTO> dtoList = new ArrayList<>();
		List<PortalSuggestFeedbackDO> doList = portalSuggestFeedbackMapper.findPortalSuggestFeedbackList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalSuggestFeedbackDTO.class);
		}
		Integer totalRecord = portalSuggestFeedbackMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalSuggestFeedbackDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
