package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyDailyAuditTaskDTO;
import com.airclub.service.SyDailyAuditTaskService;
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

@Api(tags = "Interface", description = "/daily/audit/task")
@Transactional
@RestController
@RequestMapping("/daily/audit/task")
public class SyDailyAuditTaskController {

	private Logger logger = LoggerFactory.getLogger(SyDailyAuditTaskController.class);

	@Autowired
	private SyDailyAuditTaskService syDailyAuditTaskService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException {
		syDailyAuditTaskDto = syDailyAuditTaskService.addEntity(syDailyAuditTaskDto);
		if (null == syDailyAuditTaskDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syDailyAuditTaskDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException  {
		boolean delReturnBl = syDailyAuditTaskService.deleteEntity(syDailyAuditTaskDto.getTaskId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syDailyAuditTaskDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyDailyAuditTaskById(@RequestBody SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException {
		syDailyAuditTaskDto = syDailyAuditTaskService.findEntity(syDailyAuditTaskDto.getTaskId());
		if (null != syDailyAuditTaskDto) {
			return RetResponse.makeOKRsp(syDailyAuditTaskDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyDailyAuditTaskDTO syDailyAuditTaskDto)  throws BaseException {
		int record = syDailyAuditTaskService.updateEntity(syDailyAuditTaskDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syDailyAuditTaskService.findEntity(syDailyAuditTaskDto.getTaskId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyDailyAuditTaskList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyDailyAuditTaskDTO> syDailyAuditTaskDtoList = syDailyAuditTaskService.findEntityList(paramsMap);
		if (null != syDailyAuditTaskDtoList) {
			return RetResponse.makeOKRsp(syDailyAuditTaskDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
