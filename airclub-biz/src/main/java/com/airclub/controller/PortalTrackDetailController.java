package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalTrackDetailDTO;
import com.airclub.service.PortalTrackDetailService;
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

@Api(tags = "Interface", description = "/track/detail")
@Transactional
@RestController
@RequestMapping("/track/detail")
public class PortalTrackDetailController {

	private Logger logger = LoggerFactory.getLogger(PortalTrackDetailController.class);

	@Autowired
	private PortalTrackDetailService portalTrackDetailService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalTrackDetailDTO portalTrackDetailDto) throws BaseException {
		portalTrackDetailDto = portalTrackDetailService.addEntity(portalTrackDetailDto);
		if (null == portalTrackDetailDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalTrackDetailDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalTrackDetailDTO portalTrackDetailDto) throws BaseException  {
		boolean delReturnBl = portalTrackDetailService.deleteEntity(portalTrackDetailDto.getTrackId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalTrackDetailDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalTrackDetailById(@RequestBody PortalTrackDetailDTO portalTrackDetailDto) throws BaseException {
		portalTrackDetailDto = portalTrackDetailService.findEntity(portalTrackDetailDto.getTrackId());
		if (null != portalTrackDetailDto) {
			return RetResponse.makeOKRsp(portalTrackDetailDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalTrackDetailDTO portalTrackDetailDto)  throws BaseException {
		int record = portalTrackDetailService.updateEntity(portalTrackDetailDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalTrackDetailService.findEntity(portalTrackDetailDto.getTrackId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalTrackDetailList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalTrackDetailDTO> portalTrackDetailDtoList = portalTrackDetailService.findEntityList(paramsMap);
		if (null != portalTrackDetailDtoList) {
			return RetResponse.makeOKRsp(portalTrackDetailDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
