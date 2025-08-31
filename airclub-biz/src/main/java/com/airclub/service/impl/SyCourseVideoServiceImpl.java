package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyCourseVideoDTO;
import com.airclub.domain.SyCourseVideoDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyCourseVideoMapper;
import com.airclub.service.CommonService;
import com.airclub.service.SyCourseService;
import com.airclub.service.SyCourseVideoService;
import com.airclub.service.SequenceService;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("syCourseVideoService")
public class SyCourseVideoServiceImpl implements SyCourseVideoService {

	private Logger logger = LoggerFactory.getLogger(SyCourseVideoServiceImpl.class);

	@Autowired
	private SyCourseVideoMapper syCourseVideoMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	CommonService commonService;

	@Autowired
	SyCourseService syCourseService;

	@Value("${video.upload.save.path:}")
	private String videoUploadSavePath;

	@Value("${video.server.access.path}")
	private String videoAccessPath;

	@Override
	public SyCourseVideoDTO addEntity(SyCourseVideoDTO syCourseVideoDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syCourseVideoDto));
		SyCourseVideoDO syCourseVideoDo = new SyCourseVideoDO();
		BeanUtils.copyProperties(syCourseVideoDto, syCourseVideoDo);
		syCourseVideoDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syCourseVideoMapper.checkRepeat(syCourseVideoDo);
		syCourseVideoDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long videoId = sequenceService.getSequenceId("SY_COURSE_VIDEO.VIDEO_ID_SEQ");
		syCourseVideoDo.setVideoId(videoId);
		syCourseVideoDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syCourseVideoDo.setVersion(0);
		syCourseVideoDo.setVideoState("0AA");
		syCourseVideoDo.setUploadUserId(commonService.getAuthUserId());
		record = syCourseVideoMapper.add(syCourseVideoDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syCourseVideoDo, syCourseVideoDto);
		return syCourseVideoDto;
	}

	@Override
	public boolean deleteEntity(Long videoId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(videoId));
		SyCourseVideoDO syCourseVideoDo = new SyCourseVideoDO();
		syCourseVideoDo.setVideoId(videoId);
		syCourseVideoDo = syCourseVideoMapper.findEntity(syCourseVideoDo);
		if (null == syCourseVideoDo) {
			throw new BaseException("not.found");
		}
		return syCourseVideoMapper.delEntity(videoId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyCourseVideoDTO syCourseVideoDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syCourseVideoDto));
		SyCourseVideoDO syCourseVideoDo = new SyCourseVideoDO();
		BeanUtils.copyProperties(syCourseVideoDto, syCourseVideoDo);
		return syCourseVideoMapper.update(syCourseVideoDo);
	}

	@Override
	public SyCourseVideoDTO findEntity(Long videoId) throws BaseException {
		logger.info("findEntity");
		SyCourseVideoDO syCourseVideoDo = new SyCourseVideoDO();
		syCourseVideoDo.setVideoId(videoId);
		syCourseVideoDo = syCourseVideoMapper.findEntity(syCourseVideoDo);
		if (null == syCourseVideoDo) {
			return null;
		}
		SyCourseVideoDTO syCourseVideoDto = new SyCourseVideoDTO();
		BeanUtils.copyProperties(syCourseVideoDo, syCourseVideoDto);
		return syCourseVideoDto;
	}

	@Override
	public PageInfo<SyCourseVideoDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyCourseVideoDTO> dtoList = new ArrayList<>();
		List<SyCourseVideoDO> doList = syCourseVideoMapper.findSyCourseVideoList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyCourseVideoDTO.class);
		}
		if (videoAccessPath.endsWith("/")) {
			videoAccessPath = videoAccessPath.substring(0, videoAccessPath.length() - 1);
		}

		Map paramsMap = new HashMap();
		Map<String, String> levelMap = syCourseService.courseLevelMap(paramsMap);
		dtoList.stream().map(syCourseVideoDTO -> {
			if (null != syCourseVideoDTO && StringUtils.isNotBlank(syCourseVideoDTO.getVideoUrl()) && !syCourseVideoDTO.getVideoUrl().startsWith("http://")) {
				syCourseVideoDTO.setVideoUrl(videoAccessPath + syCourseVideoDTO.getVideoUrl());
			}
			if (null != syCourseVideoDTO && StringUtils.isNotBlank(syCourseVideoDTO.getVideoImage())) {
				syCourseVideoDTO.setVideoImage(videoAccessPath + syCourseVideoDTO.getVideoImage());
			}
			syCourseVideoDTO.setCourseLevelName(MapUtils.getString(levelMap, String.valueOf(syCourseVideoDTO.getCourseLevel())));
			return syCourseVideoDTO;
		}).collect(Collectors.toList());
		Integer totalRecord = syCourseVideoMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyCourseVideoDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
