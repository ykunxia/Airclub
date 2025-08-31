package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalDepartmentDTO;
import com.airclub.service.PortalDepartmentService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/department")
@Transactional
@RestController
@RequestMapping("/department")
public class PortalDepartmentController {

	private Logger logger = LoggerFactory.getLogger(PortalDepartmentController.class);

	@Autowired
	private PortalDepartmentService portalDepartmentService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalDepartmentDTO portalDepartmentDto) throws BaseException {
		portalDepartmentDto = portalDepartmentService.addEntity(portalDepartmentDto);
		if (null == portalDepartmentDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalDepartmentDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalDepartmentDTO portalDepartmentDto) throws BaseException  {
		boolean delReturnBl = portalDepartmentService.deleteEntity(portalDepartmentDto.getDepartmentId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalDepartmentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalDepartmentById(@RequestBody PortalDepartmentDTO portalDepartmentDto) throws BaseException {
		portalDepartmentDto = portalDepartmentService.findEntity(portalDepartmentDto.getDepartmentId());
		if (null != portalDepartmentDto) {
			return RetResponse.makeOKRsp(portalDepartmentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalDepartmentDTO portalDepartmentDto)  throws BaseException {
		int record = portalDepartmentService.updateEntity(portalDepartmentDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalDepartmentService.findEntity(portalDepartmentDto.getDepartmentId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalDepartmentList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalDepartmentDTO> portalDepartmentDtoList = portalDepartmentService.findEntityList(paramsMap);
		if (null != portalDepartmentDtoList) {
			return RetResponse.makeOKRsp(portalDepartmentDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("查看租户下面所有部门")
	@RequestMapping(value = "list_for_tenant", method = RequestMethod.POST)
	public RetResult getTenantAllDepartmentList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<PortalDepartmentDTO> portalDepartmentDtoList = portalDepartmentService.findList(paramsMap);
		if (null != portalDepartmentDtoList) {
			if (StringUtils.isNotBlank(MapUtils.getString(paramsMap, "qryAll"))) {
				PortalDepartmentDTO portalDepartmentDTO = new PortalDepartmentDTO();
				portalDepartmentDTO.setDepartmentId(0L);
				portalDepartmentDTO.setDepartmentName("全部");
				portalDepartmentDtoList.add(0, portalDepartmentDTO);
			}
			return RetResponse.makeOKRsp(portalDepartmentDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("根据名称查单条数据")
	@RequestMapping(value = "getDepartmentByName", method = RequestMethod.POST)
	public RetResult<PortalDepartmentDTO> getDepartmentByName(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PortalDepartmentDTO portalDepartmentDTO = portalDepartmentService.findEntityByName(paramsMap);
		if (null != portalDepartmentDTO) {
			return RetResponse.makeOKRsp(portalDepartmentDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

}
