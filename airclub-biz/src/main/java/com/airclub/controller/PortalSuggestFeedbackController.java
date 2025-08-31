package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalSuggestFeedbackDTO;
import com.airclub.service.PortalSuggestFeedbackService;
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

@Api(tags = "Interface", description = "/suggest/feedback")
@Transactional
@RestController
@RequestMapping("/suggest/feedback")
public class PortalSuggestFeedbackController {

	private Logger logger = LoggerFactory.getLogger(PortalSuggestFeedbackController.class);

	@Autowired
	private PortalSuggestFeedbackService portalSuggestFeedbackService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException {
		portalSuggestFeedbackDto = portalSuggestFeedbackService.addEntity(portalSuggestFeedbackDto);
		if (null == portalSuggestFeedbackDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalSuggestFeedbackDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException  {
		boolean delReturnBl = portalSuggestFeedbackService.deleteEntity(portalSuggestFeedbackDto.getFeedbackId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalSuggestFeedbackDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalSuggestFeedbackById(@RequestBody PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException {
		portalSuggestFeedbackDto = portalSuggestFeedbackService.findEntity(portalSuggestFeedbackDto.getFeedbackId());
		if (null != portalSuggestFeedbackDto) {
			return RetResponse.makeOKRsp(portalSuggestFeedbackDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalSuggestFeedbackDTO portalSuggestFeedbackDto)  throws BaseException {
		int record = portalSuggestFeedbackService.updateEntity(portalSuggestFeedbackDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalSuggestFeedbackService.findEntity(portalSuggestFeedbackDto.getFeedbackId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalSuggestFeedbackList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalSuggestFeedbackDTO> portalSuggestFeedbackDtoList = portalSuggestFeedbackService.findEntityList(paramsMap);
		if (null != portalSuggestFeedbackDtoList) {
			return RetResponse.makeOKRsp(portalSuggestFeedbackDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
