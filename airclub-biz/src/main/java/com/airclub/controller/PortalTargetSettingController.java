package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalTargetSettingDTO;
import com.airclub.service.PortalTargetSettingService;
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

@Api(tags = "Interface", description = "/target/setting")
@Transactional
@RestController
@RequestMapping("/target/setting")
public class PortalTargetSettingController {

	private Logger logger = LoggerFactory.getLogger(PortalTargetSettingController.class);

	@Autowired
	private PortalTargetSettingService portalTargetSettingService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalTargetSettingDTO portalTargetSettingDto) throws BaseException {
		portalTargetSettingDto = portalTargetSettingService.addEntity(portalTargetSettingDto);
		if (null == portalTargetSettingDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalTargetSettingDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalTargetSettingDTO portalTargetSettingDto) throws BaseException  {
		boolean delReturnBl = portalTargetSettingService.deleteEntity(portalTargetSettingDto.getTargetId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalTargetSettingDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalTargetSettingById(@RequestBody PortalTargetSettingDTO portalTargetSettingDto) throws BaseException {
		portalTargetSettingDto = portalTargetSettingService.findEntity(portalTargetSettingDto.getTargetId());
		if (null != portalTargetSettingDto) {
			return RetResponse.makeOKRsp(portalTargetSettingDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalTargetSettingDTO portalTargetSettingDto)  throws BaseException {
		int record = portalTargetSettingService.updateEntity(portalTargetSettingDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalTargetSettingService.findEntity(portalTargetSettingDto.getTargetId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalTargetSettingList(@RequestBody Map paramsMap) throws BaseException {
//		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalTargetSettingDTO> portalTargetSettingDtoList = portalTargetSettingService.findEntityList(paramsMap);
		if (null != portalTargetSettingDtoList) {
			return RetResponse.makeOKRsp(portalTargetSettingDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
