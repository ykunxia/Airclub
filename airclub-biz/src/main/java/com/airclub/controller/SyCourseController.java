package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyCourseDTO;
import com.airclub.service.SyCourseService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/course")
@Transactional
@RestController
@RequestMapping("/course")
public class SyCourseController {

	private Logger logger = LoggerFactory.getLogger(SyCourseController.class);

	@Autowired
	private SyCourseService syCourseService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyCourseDTO syCourseDto) throws BaseException {
		syCourseDto = syCourseService.addEntity(syCourseDto);
		if (null == syCourseDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syCourseDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyCourseDTO syCourseDto) throws BaseException  {
		boolean delReturnBl = syCourseService.deleteEntity(syCourseDto.getCourseId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syCourseDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyCourseById(@RequestBody SyCourseDTO syCourseDto) throws BaseException {
		syCourseDto = syCourseService.findEntity(syCourseDto.getCourseId());
		if (null != syCourseDto) {
			return RetResponse.makeOKRsp(syCourseDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyCourseDTO syCourseDto)  throws BaseException {
		int record = syCourseService.updateEntity(syCourseDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syCourseService.findEntity(syCourseDto.getCourseId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyCourseList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyCourseDTO> syCourseDtoList = syCourseService.findEntityList(paramsMap);
		if (null != syCourseDtoList) {
			return RetResponse.makeOKRsp(syCourseDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("课程级别")
	@RequestMapping(value = "course_level", method = RequestMethod.POST)
	public RetResult getCourseLevel(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<Map<String, String>> courseLevelList = syCourseService.courseLevelList(paramsMap);
		return RetResponse.makeOKRsp(courseLevelList);
	}

	@ApiOperation("课程级别-课程结构")
	@RequestMapping(value = "course_level_course_tree", method = RequestMethod.POST)
	public RetResult getCourseLevelCourseTree(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<Map<String, List<String>>> courseLevelCourseListTree = syCourseService.getEffCourseTreeCatalog(paramsMap);
		return RetResponse.makeOKRsp(courseLevelCourseListTree);
	}

	@ApiOperation("课程级别-课程结构")
	@RequestMapping(value = "course_level_course_tree_full", method = RequestMethod.POST)
	public RetResult getCourseLevelCourseTreeFull(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<Map<String, Object>> courseLevelCourseListTree = syCourseService.getEffCourseTreeCatalogFull(paramsMap);
		return RetResponse.makeOKRsp(courseLevelCourseListTree);
	}

	@ApiOperation("根据级别名+课程名查确认唯一课程")
	@RequestMapping(value = "get_course_by_level_course_name", method = RequestMethod.POST)
	public RetResult getCourseByLevelNameAndCourseName(@RequestBody SyCourseDTO syCourseDto) throws BaseException {
		SyCourseDTO returnSyCourseDto = null;
		if (StringUtils.isBlank(syCourseDto.getCourseLevelName())) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
		Map paramsMap = new HashMap();
		Map<String, String> courseLevelMap = syCourseService.courseLevelMap(paramsMap);
		List<String> courseLevel = new ArrayList<>();
		for (Map.Entry<String, String> entry : courseLevelMap.entrySet()) {
			if (syCourseDto.getCourseLevelName().equalsIgnoreCase(entry.getValue())) {
				courseLevel.add(entry.getKey());
			}
		}
		if (courseLevel.size() != 1 || !StringUtils.isNumeric(courseLevel.get(0))) {
			logger.error("==========查到的课程层级数据不唯一或不合法:{}", JSON.toJSONString(courseLevel));
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}

		paramsMap.put("tenantId", syCourseDto.getTenantId());
		paramsMap.put("courseLevel", Integer.valueOf(courseLevel.get(0)));
		paramsMap.put("courseName", syCourseDto.getCourseName());
		List<SyCourseDTO> courseDTOList = syCourseService.findList(paramsMap);
		if (CollectionUtils.isEmpty(courseDTOList) || courseDTOList.size() > 1) {
			logger.error("==========查到的课程不唯一或不合法:{}", JSON.toJSONString(courseDTOList));
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
		returnSyCourseDto = courseDTOList.get(0);
		if (null != returnSyCourseDto) {
			return RetResponse.makeOKRsp(returnSyCourseDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("根据名称查单条数据")
	@RequestMapping(value = "getCourseByName", method = RequestMethod.POST)
	public RetResult<SyCourseDTO> getCourseByName(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		SyCourseDTO syCourseDTO = syCourseService.getEntityByName(paramsMap);
		if (null != syCourseDTO) {
			return RetResponse.makeOKRsp(syCourseDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

}
