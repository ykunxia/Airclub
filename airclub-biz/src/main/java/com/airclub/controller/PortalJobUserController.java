package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.service.PortalJobUserService;
import com.airclub.service.PortalUserService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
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

@Api(tags = "Interface", description = "/job/user")
@Transactional
@RestController
@RequestMapping("/job/user")
public class PortalJobUserController {

	private Logger logger = LoggerFactory.getLogger(PortalJobUserController.class);

	@Autowired
	private PortalJobUserService portalJobUserService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@Autowired
	PortalUserService portalUserService;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalJobUserDTO portalJobUserDto) throws BaseException {
		if (CollectionUtils.isNotEmpty(portalJobUserDto.getSelStaffIdList())) {
			portalJobUserDto = portalJobUserService.batchAddEntity(portalJobUserDto);
		}
		else {
			portalJobUserDto = portalJobUserService.addEntity(portalJobUserDto);
		}
		if (null == portalJobUserDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalJobUserDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody PortalJobUserDTO portalJobUserDto) throws BaseException  {
		boolean delReturnBl = portalJobUserService.deleteEntity(portalJobUserDto.getJobUserId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(portalJobUserDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalJobUserById(@RequestBody PortalJobUserDTO portalJobUserDto) throws BaseException {
		portalJobUserDto = portalJobUserService.findEntity(portalJobUserDto.getJobUserId());
		if (null != portalJobUserDto) {
			return RetResponse.makeOKRsp(portalJobUserDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalJobUserDTO portalJobUserDto)  throws BaseException {
		int record = portalJobUserService.updateEntity(portalJobUserDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalJobUserService.findEntity(portalJobUserDto.getJobUserId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalJobUserList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalJobUserDTO> portalJobUserDtoList = portalJobUserService.findEntityList(paramsMap);
		if (null != portalJobUserDtoList) {
			return RetResponse.makeOKRsp(portalJobUserDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("查询同部门的员工，不包括自己")
	@RequestMapping(value = "same_department_staff_list", method = RequestMethod.POST)
	public RetResult<List<PortalJobUserDTO>> getSameDepartmentStaffList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<PortalJobUserDTO> portalJobUserDtoList = portalJobUserService.findSameDepartmentStaffList(paramsMap);
		if (null != portalJobUserDtoList) {
			return RetResponse.makeOKRsp(portalJobUserDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("查看租户所有员工(员工)")
	@RequestMapping(value = "tenant_staff", method = RequestMethod.POST)
	public RetResult getPortalUserList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalUserDTO> portalUserDTOPageInfo = portalUserService.findEntityList(paramsMap);
		if (null != portalUserDTOPageInfo) {
			return RetResponse.makeOKRsp(portalUserDTOPageInfo);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
