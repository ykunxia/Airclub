package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalJobDTO;
import com.airclub.service.PortalJobService;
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

@Api(tags = "Interface", description = "/job")
@Transactional
@RestController
@RequestMapping("/job")
public class PortalJobController {

	private Logger logger = LoggerFactory.getLogger(PortalJobController.class);

	@Autowired
	private PortalJobService portalJobService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalJobDTO portalJobDto) throws BaseException {
		portalJobDto = portalJobService.addEntity(portalJobDto);
		if (null == portalJobDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalJobDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalJobDTO portalJobDto) throws BaseException  {
		boolean delReturnBl = portalJobService.deleteEntity(portalJobDto.getJobId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalJobDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalJobById(@RequestBody PortalJobDTO portalJobDto) throws BaseException {
		portalJobDto = portalJobService.findEntity(portalJobDto.getJobId());
		if (null != portalJobDto) {
			return RetResponse.makeOKRsp(portalJobDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalJobDTO portalJobDto)  throws BaseException {
		int record = portalJobService.updateEntity(portalJobDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalJobService.findEntity(portalJobDto.getJobId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalJobList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalJobDTO> portalJobDtoList = portalJobService.findEntityList(paramsMap);
		if (null != portalJobDtoList) {
			return RetResponse.makeOKRsp(portalJobDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
