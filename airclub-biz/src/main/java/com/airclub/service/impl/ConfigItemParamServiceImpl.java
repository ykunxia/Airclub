package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.ConfigItemParamDTO;
import com.airclub.domain.ConfigItemParamDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.ConfigItemParamMapper;
import com.airclub.service.ConfigItemParamService;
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

@Service("configItemParamService")
public class ConfigItemParamServiceImpl implements ConfigItemParamService {

    private Logger logger = LoggerFactory.getLogger(ConfigItemParamServiceImpl.class);

	@Autowired
	private ConfigItemParamMapper configItemParamMapper;

	@Autowired
	SequenceService sequenceService;
	@Override
	public ConfigItemParamDTO addEntity(ConfigItemParamDTO configItemParamDto) throws BaseException {
		logger.info("===addEntity:{}", JSON.toJSONString(configItemParamDto));
		ConfigItemParamDO configItemParamDo = new ConfigItemParamDO();
		BeanUtils.copyProperties(configItemParamDto, configItemParamDo);
		Integer record = configItemParamMapper.checkRepeat(configItemParamDo);
		configItemParamDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		configItemParamDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		configItemParamDo.setVersion(0);
		record = configItemParamMapper.add(configItemParamDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(configItemParamDo, configItemParamDto);
		return configItemParamDto;
	}

	@Override
	public boolean deleteEntity(String paramCode) throws BaseException {
		logger.info("deleteEntity");
		ConfigItemParamDO configItemParamDo = new ConfigItemParamDO();
		configItemParamDo.setParamCode(paramCode);
		configItemParamDo = configItemParamMapper.findEntity(configItemParamDo);
		if (null == configItemParamDo) {
			throw new BaseException("not.found");
		}
		return configItemParamMapper.delEntity(paramCode) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(ConfigItemParamDTO configItemParamDto) throws BaseException {
		logger.info("updateEntity");
		ConfigItemParamDO configItemParamDo = new ConfigItemParamDO();
		BeanUtils.copyProperties(configItemParamDto, configItemParamDo);
		return configItemParamMapper.update(configItemParamDo);
	}

	@Override
	public ConfigItemParamDTO findEntity(String paramCode) throws BaseException {
		logger.info("findEntity");
		ConfigItemParamDO configItemParamDo = new ConfigItemParamDO();
		configItemParamDo.setParamCode(paramCode);
		configItemParamDo = configItemParamMapper.findEntity(configItemParamDo);
		if (null == configItemParamDo) {
			return null;
		}
		ConfigItemParamDTO configItemParamDto = new ConfigItemParamDTO();
		BeanUtils.copyProperties(configItemParamDo, configItemParamDto);
		return configItemParamDto;
	}

	@Override
	public PageInfo<ConfigItemParamDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<ConfigItemParamDTO> dtoList = new ArrayList<>();
		List<ConfigItemParamDO> doList = configItemParamMapper.findConfigItemParamList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, ConfigItemParamDTO.class);
		}
		Integer totalRecord = configItemParamMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<ConfigItemParamDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
