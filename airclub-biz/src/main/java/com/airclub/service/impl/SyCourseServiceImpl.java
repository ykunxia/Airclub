package com.airclub.service.impl;

import com.airclub.constant.PositionLevelEnum;
import com.airclub.core.ret.BaseException;
import com.airclub.model.SyCourseDTO;
import com.airclub.domain.SyCourseDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyCourseMapper;
import com.airclub.service.SyCourseService;
import com.airclub.service.SequenceService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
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

@Service("syCourseService")
public class SyCourseServiceImpl implements SyCourseService {

	private Logger logger = LoggerFactory.getLogger(SyCourseServiceImpl.class);

	@Autowired
	private SyCourseMapper syCourseMapper;

	@Autowired
	SequenceService sequenceService;
	@Override
	public SyCourseDTO addEntity(SyCourseDTO syCourseDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syCourseDto));
		SyCourseDO syCourseDo = new SyCourseDO();
		BeanUtils.copyProperties(syCourseDto, syCourseDo);
		syCourseDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syCourseMapper.checkRepeat(syCourseDo);
		syCourseDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long courseId = sequenceService.getSequenceId("SY_COURSE.COURSE_ID_SEQ");
		syCourseDo.setCourseId(courseId);
		if (StringUtils.isBlank(syCourseDo.getScene())) {
			syCourseDo.setScene("D");
		}
		syCourseDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syCourseDo.setCourseState("0AA");
		syCourseDo.setVersion(0L);
		if (null == syCourseDo.getCourseSort()) {
			syCourseDo.setCourseSort(0f);
		}
		record = syCourseMapper.add(syCourseDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syCourseDo, syCourseDto);
		return syCourseDto;
	}

	@Override
	public boolean deleteEntity(Long courseId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(courseId));
		SyCourseDO syCourseDo = new SyCourseDO();
		syCourseDo.setCourseId(courseId);
		syCourseDo = syCourseMapper.findEntity(syCourseDo);
		if (null == syCourseDo) {
			throw new BaseException("not.found");
		}
		return syCourseMapper.delEntity(courseId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyCourseDTO syCourseDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syCourseDto));
		SyCourseDO syCourseDo = new SyCourseDO();
		BeanUtils.copyProperties(syCourseDto, syCourseDo);
		return syCourseMapper.update(syCourseDo);
	}

	@Override
	public SyCourseDTO findEntity(Long courseId) throws BaseException {
		logger.info("findEntity");
		SyCourseDO syCourseDo = new SyCourseDO();
		syCourseDo.setCourseId(courseId);
		syCourseDo = syCourseMapper.findEntity(syCourseDo);
		if (null == syCourseDo) {
			throw new BaseException("not.found");
		}
		SyCourseDTO syCourseDto = new SyCourseDTO();
		BeanUtils.copyProperties(syCourseDo, syCourseDto);
		if (null != syCourseDo.getCourseLevel()) {
			syCourseDto.setCourseLevelName(PositionLevelEnum.getName(String.valueOf(syCourseDo.getCourseLevel())));
		}
		return syCourseDto;
	}

	@Override
	public List<SyCourseDTO> findList(Map map) throws BaseException {
		List<SyCourseDTO> dtoList = new ArrayList<>();
		List<SyCourseDO> doList = syCourseMapper.findSyCourseList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyCourseDTO.class);
			dtoList.stream().forEach(obj -> {
				if (null != obj.getCourseLevel()) {
					obj.setCourseLevelName(PositionLevelEnum.getName(String.valueOf(obj.getCourseLevel())));
				}
			});
		}
		return dtoList;
	}

	@Override
	public PageInfo<SyCourseDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		// 默认查收入合同
		if (!map.containsKey("scene")) {
			map.put("scene", "D");
		}
		List<SyCourseDTO> dtoList = findList(map);
		Integer totalRecord = syCourseMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyCourseDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public List<Map<String, String>> courseLevelList(Map paramsMap) throws BaseException {
		List<Map<String, String>> courseLevelList = new ArrayList<>();
		Map<String, String> courseLevelMap;
		if (StringUtils.isNotBlank(MapUtils.getString(paramsMap, "qryAll"))) {
			courseLevelMap = new HashMap<>();
			courseLevelMap.put("courseLevelCode", "all");
			courseLevelMap.put("courseLevelName", "全部");
			courseLevelList.add(courseLevelMap);
		}
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "1");
		courseLevelMap.put("courseLevelName", "P1");
		courseLevelList.add(courseLevelMap);
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "2");
		courseLevelMap.put("courseLevelName", "P2");
		courseLevelList.add(courseLevelMap);
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "3");
		courseLevelMap.put("courseLevelName", "P3");
		courseLevelList.add(courseLevelMap);
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "4");
		courseLevelMap.put("courseLevelName", "P4");
		courseLevelList.add(courseLevelMap);
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "5");
		courseLevelMap.put("courseLevelName", "P5");
		courseLevelList.add(courseLevelMap);
		courseLevelMap = new HashMap<>();
		courseLevelMap.put("courseLevelCode", "6");
		courseLevelMap.put("courseLevelName", "P6");
		courseLevelList.add(courseLevelMap);
		return courseLevelList;
	}

	@Override
	public Map<String, String> courseLevelMap(Map paramsMap) throws BaseException {
		Map<String, String> levelMap = new HashMap<>();
		List<Map<String, String>> courseLevelList = courseLevelList(paramsMap);
		for (Map<String, String> sonMap : courseLevelList) {
			if (null != MapUtils.getString(sonMap, "courseLevelCode"))
			levelMap.put(MapUtils.getString(sonMap, "courseLevelCode"), MapUtils.getString(sonMap, "courseLevelName"));
		}
		return levelMap;
	}

	@Override
	public List<Map<String, List<String>>> getEffCourseTreeCatalog(Map map) throws BaseException {
		Map paramsMap = new HashMap<>();
		List<Map<String, List<String>>> mapList = new ArrayList<>();
		// 所有课程级别
		List<Map<String, String>> courseLevelList = courseLevelList(paramsMap);
		Map<String, List<String>> courseLevelCourseNameMap;
		Map qryCourseParamMap = new HashMap();
		qryCourseParamMap.put("tenantId", MapUtils.getLong(map, "tenantId"));
		List<SyCourseDTO> syCourseDTOList;
		// 课程层级下的课程名List
		List<String> courseNameList;
		for (Map<String, String> courseLevelMap : courseLevelList) {
			courseLevelCourseNameMap = new HashMap<>();
			qryCourseParamMap.put("courseLevel", MapUtils.getLong(courseLevelMap, "courseLevelCode"));
			syCourseDTOList = findList(qryCourseParamMap);
			if (CollectionUtils.isNotEmpty(syCourseDTOList)) {
				courseNameList = syCourseDTOList.stream().map(SyCourseDTO::getCourseName).collect(Collectors.toList());
				courseNameList = courseNameList.stream().filter(courseObj -> StringUtils.isNotBlank(courseObj)).collect(Collectors.toList());
				// 保证查出的数据都是完整的才显示
				if (CollectionUtils.isNotEmpty(courseNameList)) {
					courseLevelCourseNameMap.put(MapUtils.getString(courseLevelMap, "courseLevelName"), courseNameList);
				}
			}
			if (MapUtils.isNotEmpty(courseLevelCourseNameMap)) {
				mapList.add(courseLevelCourseNameMap);
			}
		}
		return mapList;
	}

	@Override
	public List<Map<String, Object>> getEffCourseTreeCatalogFull(Map map) throws BaseException {
		List<Map<String, Object>> resultList = new ArrayList<>();
		Map paramsMap = new HashMap<>();
		// 所有课程级别
		List<Map<String, String>> courseLevelList = courseLevelList(paramsMap);
		Map<String, Object> courseLevelObjMap;
		List<Map<String, Object>> resultSonList;

		Map qryCourseParamMap = new HashMap();
		qryCourseParamMap.put("tenantId", MapUtils.getLong(map, "tenantId"));
		List<SyCourseDTO> syCourseDTOList;
		for (Map<String, String> courseLevelMap : courseLevelList) {
			courseLevelObjMap = new HashMap<>();
			courseLevelObjMap.put("value", MapUtils.getString(courseLevelMap, "courseLevelCode"));
			courseLevelObjMap.put("label", MapUtils.getString(courseLevelMap, "courseLevelName"));
			// 查询指定课程级别下的课程
			qryCourseParamMap.put("courseLevel", MapUtils.getLong(courseLevelMap, "courseLevelCode"));
			syCourseDTOList = findList(qryCourseParamMap);
			if (CollectionUtils.isNotEmpty(syCourseDTOList)) {
				resultSonList = new ArrayList<>();
				for (SyCourseDTO syCourseDTO : syCourseDTOList) {
					Map<String, Object> courseLevelCourseMap = new HashMap<>();
					courseLevelCourseMap.put("value", syCourseDTO.getCourseId());
					courseLevelCourseMap.put("label", syCourseDTO.getCourseName());
					resultSonList.add(courseLevelCourseMap);
				}
				courseLevelObjMap.put("children", resultSonList);
			}

			resultList.add(courseLevelObjMap);
		}
		return resultList;
	}

	@Override
	public SyCourseDTO getEntityByName(Map paramMap) throws BaseException {
		List<SyCourseDO> list = syCourseMapper.findSyCourseList(paramMap);
		if (CollectionUtils.isEmpty(list)) {
			throw new BaseException("select.course.not_exist", MapUtils.getString(paramMap, "courseName"));
		}
		if (list.size() > 1) {
			ThreadI18NMessage threadI18NMessage;
			String i18nMessage;
			threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
			i18nMessage = threadI18NMessage.getMessage("select.course.no_the_only");
			logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
			throw new BaseException("select.course.no_the_only", MapUtils.getString(paramMap, "courseName"));
		}
		SyCourseDTO syCourseDTO = new SyCourseDTO();
		BeanUtils.copyProperties(list.get(0), syCourseDTO);
		return syCourseDTO;
	}
}
