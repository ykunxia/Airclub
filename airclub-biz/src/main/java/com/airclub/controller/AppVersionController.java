package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.AppVersionDTO;
import com.airclub.service.AppVersionService;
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
import java.util.Map;

@Api(tags = "Interface", description = "/version")
@Transactional
@RestController
@RequestMapping("/version")
public class AppVersionController {

	private Logger logger = LoggerFactory.getLogger(AppVersionController.class);

	@Autowired
	private AppVersionService appVersionService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody AppVersionDTO appVersionDto) throws BaseException {
		appVersionDto = appVersionService.addEntity(appVersionDto);
		if (null == appVersionDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(appVersionDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody AppVersionDTO appVersionDto) throws BaseException  {
		boolean delReturnBl = appVersionService.deleteEntity(appVersionDto.getAppId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(appVersionDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getAppVersionById(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		Long appId = MapUtils.getLong(paramsMap, "appId");
		AppVersionDTO appVersionDto = appVersionService.findEntity(appId);
		if (null != appVersionDto) {
			return RetResponse.makeOKRsp(appVersionDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("获取最新版本")
	@RequestMapping(value = "get_latest_version")
	public RetResult getLatestVersion() throws BaseException {
		AppVersionDTO appVersionDto = appVersionService.getLatestVersion();
		if (null != appVersionDto) {
			return RetResponse.makeOKRsp(appVersionDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody AppVersionDTO appVersionDto)  throws BaseException {
		int record = appVersionService.updateEntity(appVersionDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(appVersionService.findEntity(appVersionDto.getAppId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getAppVersionList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<AppVersionDTO> appVersionDtoList = appVersionService.findEntityList(paramsMap);
		if (null != appVersionDtoList) {
			return RetResponse.makeOKRsp(appVersionDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
