package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalJobDTO;
import com.airclub.domain.PortalJobDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalJobMapper;
import com.airclub.service.PortalJobService;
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

@Service("portalJobService")
public class PortalJobServiceImpl implements PortalJobService {

	private Logger logger = LoggerFactory.getLogger(PortalJobServiceImpl.class);

	@Autowired
	private PortalJobMapper portalJobMapper;

	@Autowired
	SequenceService sequenceService;
	@Override
	public PortalJobDTO addEntity(PortalJobDTO portalJobDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalJobDto));
		PortalJobDO portalJobDo = new PortalJobDO();
		BeanUtils.copyProperties(portalJobDto, portalJobDo);
		portalJobDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalJobMapper.checkRepeat(portalJobDo);
		portalJobDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		if (null == portalJobDo.getJobAmount()) {
			portalJobDo.setJobAmount(0);
		}
		Long jobId = sequenceService.getSequenceId("PORTAL_JOB.JOB_ID_SEQ");
		portalJobDo.setJobId(jobId);
		portalJobDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalJobDo.setJobState("0AA");
		portalJobDo.setVersion(0L);
		record = portalJobMapper.add(portalJobDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalJobDo, portalJobDto);
		return portalJobDto;
	}

	@Override
	public boolean deleteEntity(Long jobId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(jobId));
		PortalJobDO portalJobDo = new PortalJobDO();
		portalJobDo.setJobId(jobId);
		portalJobDo = portalJobMapper.findEntity(portalJobDo);
		if (null == portalJobDo) {
			throw new BaseException("not.found");
		}
		return portalJobMapper.delEntity(jobId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalJobDTO portalJobDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalJobDto));
		PortalJobDO portalJobDo = new PortalJobDO();
		BeanUtils.copyProperties(portalJobDto, portalJobDo);
		return portalJobMapper.update(portalJobDo);
	}

	@Override
	public PortalJobDTO findEntity(Long jobId) throws BaseException {
		logger.info("findEntity");
		PortalJobDO portalJobDo = new PortalJobDO();
		portalJobDo.setJobId(jobId);
		portalJobDo = portalJobMapper.findEntity(portalJobDo);
		if (null == portalJobDo) {
			return null;
		}
		PortalJobDTO portalJobDto = new PortalJobDTO();
		BeanUtils.copyProperties(portalJobDo, portalJobDto);
		return portalJobDto;
	}

	@Override
	public List<PortalJobDTO> findList(Map map) throws BaseException {
		List<PortalJobDTO> dtoList = new ArrayList<>();
		List<PortalJobDO> doList = portalJobMapper.findPortalJobList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalJobDTO.class);
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalJobDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalJobDTO> dtoList = findList(map);
		Integer totalRecord = portalJobMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalJobDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
