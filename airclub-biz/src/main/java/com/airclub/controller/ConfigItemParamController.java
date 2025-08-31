package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.ConfigItemParamDTO;
import com.airclub.service.ConfigItemParamService;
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

@Api(tags = "Interface", description = "/item/param")
@Transactional
@RestController
@RequestMapping("config/item/param")
public class ConfigItemParamController {
	@Autowired
	private ConfigItemParamService configItemParamService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody ConfigItemParamDTO configItemParamDto) throws BaseException {
		configItemParamDto = configItemParamService.addEntity(configItemParamDto);
		if (null == configItemParamDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(configItemParamDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody ConfigItemParamDTO configItemParamDto) throws BaseException  {
		boolean delReturnBl = configItemParamService.deleteEntity(configItemParamDto.getParamCode());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(configItemParamDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getConfigItemParamById(@RequestBody ConfigItemParamDTO configItemParamDto) throws BaseException {
		configItemParamDto = configItemParamService.findEntity(configItemParamDto.getParamCode());
		if (null != configItemParamDto) {
			return RetResponse.makeOKRsp(configItemParamDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody ConfigItemParamDTO configItemParamDto)  throws BaseException {
		int record = configItemParamService.updateEntity(configItemParamDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(configItemParamService.findEntity(configItemParamDto.getParamCode()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getConfigItemParamList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<ConfigItemParamDTO> configItemParamDtoList = configItemParamService.findEntityList(paramsMap);
		if (null != configItemParamDtoList) {
			return RetResponse.makeOKRsp(configItemParamDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
