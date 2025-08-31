package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalEquipmentDTO;
import com.airclub.service.PortalEquipmentService;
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

@Api(tags = "Interface", description = "/equipment")
@Transactional
@RestController
@RequestMapping("/equipment")
public class PortalEquipmentController {

	private Logger logger = LoggerFactory.getLogger(PortalEquipmentController.class);

	@Autowired
	private PortalEquipmentService portalEquipmentService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalEquipmentDTO portalEquipmentDto) throws BaseException {
		portalEquipmentDto = portalEquipmentService.addEntity(portalEquipmentDto);
		if (null == portalEquipmentDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalEquipmentDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalEquipmentDTO portalEquipmentDto) throws BaseException  {
		boolean delReturnBl = portalEquipmentService.deleteEntity(portalEquipmentDto.getEquipmentId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalEquipmentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalEquipmentById(@RequestBody PortalEquipmentDTO portalEquipmentDto) throws BaseException {
		portalEquipmentDto = portalEquipmentService.findEntity(portalEquipmentDto.getEquipmentId());
		if (null != portalEquipmentDto) {
			return RetResponse.makeOKRsp(portalEquipmentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalEquipmentDTO portalEquipmentDto)  throws BaseException {
		int record = portalEquipmentService.updateEntity(portalEquipmentDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalEquipmentService.findEntity(portalEquipmentDto.getEquipmentId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalEquipmentList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalEquipmentDTO> portalEquipmentDtoList = portalEquipmentService.findEntityList(paramsMap);
		if (null != portalEquipmentDtoList) {
			return RetResponse.makeOKRsp(portalEquipmentDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
