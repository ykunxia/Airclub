package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalSmsRecordDTO;
import com.airclub.service.PortalSmsRecordService;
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

@Api(tags = "Interface", description = "/sms/record")
@Transactional
@RestController
@RequestMapping("/sms/record")
public class PortalSmsRecordController {

	private Logger logger = LoggerFactory.getLogger(PortalSmsRecordController.class);

	@Autowired
	private PortalSmsRecordService portalSmsRecordService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalSmsRecordDTO portalSmsRecordDto) throws BaseException {
		portalSmsRecordDto = portalSmsRecordService.addEntity(portalSmsRecordDto);
		if (null == portalSmsRecordDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalSmsRecordDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalSmsRecordDTO portalSmsRecordDto) throws BaseException  {
		boolean delReturnBl = portalSmsRecordService.deleteEntity(portalSmsRecordDto.getRecordId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalSmsRecordDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalSmsRecordById(@RequestBody PortalSmsRecordDTO portalSmsRecordDto) throws BaseException {
		portalSmsRecordDto = portalSmsRecordService.findEntity(portalSmsRecordDto.getRecordId());
		if (null != portalSmsRecordDto) {
			return RetResponse.makeOKRsp(portalSmsRecordDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalSmsRecordDTO portalSmsRecordDto)  throws BaseException {
		int record = portalSmsRecordService.updateEntity(portalSmsRecordDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalSmsRecordService.findEntity(portalSmsRecordDto.getRecordId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("检查短信验证码是否在有效时间内")
	@RequestMapping(value = "checkSmsIsOrNotDuration", method = RequestMethod.POST)
	public RetResult<Boolean> checkSmsIsOrNotDuration(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		boolean checkSmsIsOrNotDuration = portalSmsRecordService.checkSmsIsOrNotDuration(paramsMap);
		if (!checkSmsIsOrNotDuration) {
			return RetResponse.makeErrRsp("验证码错误或过期.");
		}
		return RetResponse.makeOKRsp(true);
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalSmsRecordList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalSmsRecordDTO> portalSmsRecordDtoList = portalSmsRecordService.findEntityList(paramsMap);
		if (null != portalSmsRecordDtoList) {
			return RetResponse.makeOKRsp(portalSmsRecordDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
