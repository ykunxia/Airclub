package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyHarvestDiscussDTO;
import com.airclub.service.SyHarvestDiscussService;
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

@Api(tags = "Interface", description = "/harvest/discuss")
@Transactional
@RestController
@RequestMapping("/harvest/discuss")
public class SyHarvestDiscussController {

	private Logger logger = LoggerFactory.getLogger(SyHarvestDiscussController.class);

	@Autowired
	private SyHarvestDiscussService syHarvestDiscussService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException {
		syHarvestDiscussDto = syHarvestDiscussService.addEntity(syHarvestDiscussDto);
		if (null == syHarvestDiscussDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syHarvestDiscussDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException  {
		boolean delReturnBl = syHarvestDiscussService.deleteEntity(syHarvestDiscussDto.getDiscussId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syHarvestDiscussDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyHarvestDiscussById(@RequestBody SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException {
		syHarvestDiscussDto = syHarvestDiscussService.findEntity(syHarvestDiscussDto.getDiscussId());
		if (null != syHarvestDiscussDto) {
			return RetResponse.makeOKRsp(syHarvestDiscussDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyHarvestDiscussDTO syHarvestDiscussDto)  throws BaseException {
		int record = syHarvestDiscussService.updateEntity(syHarvestDiscussDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syHarvestDiscussService.findEntity(syHarvestDiscussDto.getDiscussId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyHarvestDiscussList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyHarvestDiscussDTO> syHarvestDiscussDtoList = syHarvestDiscussService.findEntityList(paramsMap);
		if (null != syHarvestDiscussDtoList) {
			return RetResponse.makeOKRsp(syHarvestDiscussDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
