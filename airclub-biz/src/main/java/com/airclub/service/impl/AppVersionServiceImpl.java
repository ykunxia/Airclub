package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.AppVersionDTO;
import com.airclub.domain.AppVersionDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.AppVersionMapper;
import com.airclub.service.AppVersionService;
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

@Service("appVersionService")
public class AppVersionServiceImpl implements AppVersionService {

	private Logger logger = LoggerFactory.getLogger(AppVersionServiceImpl.class);

	@Autowired
	private AppVersionMapper appVersionMapper;

	@Autowired
	SequenceService sequenceService;
	@Override
	public AppVersionDTO addEntity(AppVersionDTO appVersionDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(appVersionDto));
		AppVersionDO appVersionDo = new AppVersionDO();
		BeanUtils.copyProperties(appVersionDto, appVersionDo);
		appVersionDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = appVersionMapper.checkRepeat(appVersionDo);
		appVersionDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long appId = sequenceService.getSequenceId("APP_VERSION.APP_ID_SEQ");
		appVersionDo.setAppId(appId);
		appVersionDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		appVersionDo.setVersion(0L);
		appVersionDo.setAppState("0AA");
		appVersionDo.setDownTimes(0L);
		record = appVersionMapper.add(appVersionDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(appVersionDo, appVersionDto);
		return appVersionDto;
	}

	@Override
	public boolean deleteEntity(Long appId) throws BaseException {
		logger.info("deleteEntity");
		AppVersionDO appVersionDo = new AppVersionDO();
		appVersionDo.setAppId(appId);
		appVersionDo = appVersionMapper.findEntity(appVersionDo);
		if (null == appVersionDo) {
			throw new BaseException("not.found");
		}
		return appVersionMapper.delEntity(appId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(AppVersionDTO appVersionDto) throws BaseException {
		logger.info("updateEntity");
		AppVersionDO appVersionDo = new AppVersionDO();
		BeanUtils.copyProperties(appVersionDto, appVersionDo);
		return appVersionMapper.update(appVersionDo);
	}

	@Override
	public AppVersionDTO findEntity(Long appId) throws BaseException {
		logger.info("findEntity");
		AppVersionDO appVersionDo = new AppVersionDO();
		appVersionDo.setAppId(appId);
		appVersionDo = appVersionMapper.findEntity(appVersionDo);
		if (null == appVersionDo) {
			return null;
		}
		AppVersionDTO appVersionDto = new AppVersionDTO();
		BeanUtils.copyProperties(appVersionDo, appVersionDto);
		return appVersionDto;
	}

	@Override
	public AppVersionDTO getLatestVersion() throws BaseException {
		AppVersionDO appVersionDo = appVersionMapper.getLatestVersion();
		if (null == appVersionDo) {
			return null;
		}
		AppVersionDTO appVersionDto = new AppVersionDTO();
		BeanUtils.copyProperties(appVersionDo, appVersionDto);
		return appVersionDto;
	}

	@Override
	public PageInfo<AppVersionDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<AppVersionDTO> dtoList = new ArrayList<>();
		List<AppVersionDO> doList = appVersionMapper.findAppVersionList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, AppVersionDTO.class);
		}
		Integer totalRecord = appVersionMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<AppVersionDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
