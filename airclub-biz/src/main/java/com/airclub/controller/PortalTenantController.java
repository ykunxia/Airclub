package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalTenantDTO;
import com.airclub.service.PortalTenantService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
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
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/tenant")
@Transactional
@RestController
@RequestMapping("/tenant")
public class PortalTenantController {

	private Logger logger = LoggerFactory.getLogger(PortalTenantController.class);

	@Autowired
	private PortalTenantService portalTenantService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("保存-兼容添加、编辑")
	@RequestMapping(value = "save", method = RequestMethod.POST)
	public RetResult save(@RequestBody PortalTenantDTO portalTenantDTO) throws BaseException {
		portalTenantDTO = portalTenantService.save(portalTenantDTO);
		if (null == portalTenantDTO) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
	}


	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalTenantDTO portalTenantDTO) throws BaseException {
		portalTenantDTO = portalTenantService.addEntity(portalTenantDTO);
		if (null == portalTenantDTO) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalTenantDTO portalTenantDTO) throws BaseException  {
		boolean delReturnBl = portalTenantService.deleteEntity(portalTenantDTO.getOperateTenantId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("批量删除")
	@RequestMapping(value = "batch_delete", method = RequestMethod.POST)
	public RetResult delete(@RequestBody List<Long> tenantIdList) throws BaseException  {
		boolean delReturnBl = portalTenantService.deleteEntity(tenantIdList);
		if (delReturnBl) {
			return RetResponse.makeOKRsp(tenantIdList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalTenantById(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		Long tenantId = MapUtils.getLong(paramsMap, "operateTenantId");
		PortalTenantDTO portalTenantDTO = new PortalTenantDTO();
		portalTenantDTO.setTenantId(tenantId);
		portalTenantDTO = portalTenantService.findEntity(portalTenantDTO);
		if (null != portalTenantDTO) {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalTenantDTO portalTenantDTO)  throws BaseException {
		int record = portalTenantService.updateEntity(portalTenantDTO);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalTenantList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
		PageInfo<PortalTenantDTO> portalTenantDTOList = portalTenantService.findEntityList(paramsMap);
		if (null != portalTenantDTOList) {
			return RetResponse.makeOKRsp(portalTenantDTOList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("注册展示租户列表")
	@RequestMapping(value = "register_show_tenant_list", method = RequestMethod.POST)
	public RetResult<List<PortalTenantDTO>> registerShowTenant(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		logger.info("======paramsMap:{}", JSON.toJSONString(paramsMap));
		List<PortalTenantDTO> portalTenantDTOList = portalTenantService.registerShowTenant(paramsMap);
		if (null != portalTenantDTOList) {
			return RetResponse.makeOKRsp(portalTenantDTOList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("根据名称查单条数据")
	@RequestMapping(value = "getTenantByName", method = RequestMethod.POST)
	public RetResult<PortalTenantDTO> getTenantByName(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PortalTenantDTO portalTenantDTO = portalTenantService.findEntityByName(paramsMap);
		if (null != portalTenantDTO) {
			return RetResponse.makeOKRsp(portalTenantDTO);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

}
