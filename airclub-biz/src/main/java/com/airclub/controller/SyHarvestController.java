package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyHarvestDTO;
import com.airclub.service.SyHarvestService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Api(tags = "Interface", description = "/harvest")
@Transactional
@RestController
@RequestMapping("/harvest")
public class SyHarvestController {

	private Logger logger = LoggerFactory.getLogger(SyHarvestController.class);

	@Autowired
	private SyHarvestService syHarvestService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyHarvestDTO syHarvestDto) throws BaseException {
		syHarvestDto = syHarvestService.addEntity(syHarvestDto);
		if (null == syHarvestDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syHarvestDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyHarvestDTO syHarvestDto) throws BaseException  {
		boolean delReturnBl = syHarvestService.deleteEntity(syHarvestDto.getHarvestId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syHarvestDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyHarvestById(@RequestBody SyHarvestDTO syHarvestDto) throws BaseException {
		syHarvestDto = syHarvestService.findEntity(syHarvestDto.getHarvestId());
		if (null != syHarvestDto) {
			return RetResponse.makeOKRsp(syHarvestDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyHarvestDTO syHarvestDto)  throws BaseException {
		int record = syHarvestService.updateEntity(syHarvestDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syHarvestService.findEntity(syHarvestDto.getHarvestId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}
	@ApiOperation("评优")
	@RequestMapping(value = "modify_score", method = RequestMethod.POST)
	public RetResult modifyScore(@RequestBody SyHarvestDTO syHarvestDto)  throws BaseException {
		int record = syHarvestService.updateEntityScore(syHarvestDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syHarvestService.findEntity(syHarvestDto.getHarvestId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyHarvestList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyHarvestDTO> syHarvestDtoList = syHarvestService.findEntityList(paramsMap);
		if (null != syHarvestDtoList) {
			return RetResponse.makeOKRsp(syHarvestDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
