package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyDailyDTO;
import com.airclub.service.SyDailyService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/daily")
@Transactional
@RestController
@RequestMapping("/daily")
public class SyDailyController {

	private Logger logger = LoggerFactory.getLogger(SyDailyController.class);

	@Autowired
	private SyDailyService syDailyService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyDailyDTO syDailyDto) throws BaseException {
		syDailyDto = syDailyService.addEntity(syDailyDto);
		if (null == syDailyDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syDailyDto);
		}
	}
	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyDailyDTO syDailyDto) throws BaseException  {
		boolean delReturnBl = syDailyService.deleteEntity(syDailyDto.getDailyId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syDailyDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get")
	public RetResult getSyDailyById(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		Long dailyId = MapUtils.getLong(paramsMap, "dailyId");
		SyDailyDTO syDailyDto = syDailyService.findEntity(dailyId);
		if (null != syDailyDto) {
			return RetResponse.makeOKRsp(syDailyDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyDailyDTO syDailyDto)  throws BaseException {
		int record = syDailyService.updateEntity(syDailyDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syDailyService.findEntity(syDailyDto.getDailyId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyDailyList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		System.out.println(paramsMap);
		PageInfo<SyDailyDTO> syDailyDtoList = syDailyService.findEntityList(paramsMap);
		if (null != syDailyDtoList) {
			return RetResponse.makeOKRsp(syDailyDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	// @ApiOperation("查询关键字")
	// @RequestMapping(value = "keyword",method = RequestMethod.POST)
	// public RetResult getSyDailyByKeyword(String field,String keyword ) throws BaseException{
	// 	List<SyDailyDTO> syDailyDtoList = syDailyService.findEntityByKeyword(field,keyword);
	// 	if (null != syDailyDtoList) {
	// 		return RetResponse.makeOKRsp(syDailyDtoList);
	// 	}
	// 	else {
	// 		return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
	// 	}
	// }

	@ApiOperation("查询关键字")
	@RequestMapping(value = "keyword")
	public RetResult getSyDailyByKeyword(HttpServletRequest request) throws BaseException{
		Map paramsMap = ServletUtil.getArrayParams(request);
		System.out.println(paramsMap);
		System.out.println(paramsMap.get("keyword"));
		PageInfo<SyDailyDTO> syDailyDtoList = syDailyService.findEntityByKeyword(paramsMap);
		if (null != syDailyDtoList) {
			return RetResponse.makeOKRsp(syDailyDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "addDailySharePoint")
	public RetResult addDailySharePoint(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		SyDailyDTO syDailyDto = syDailyService.addDailySharePoint(paramsMap);
		if (null != syDailyDto) {
			return RetResponse.makeOKRsp(syDailyDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

}
