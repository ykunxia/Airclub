package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalEquipmentRecordDTO;
import com.airclub.service.PortalEquipmentRecordService;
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

@Api(tags = "Interface", description = "/equipment/record")
@Transactional
@RestController
@RequestMapping("/equipment/record")
public class PortalEquipmentRecordController {

	private Logger logger = LoggerFactory.getLogger(PortalEquipmentRecordController.class);

	@Autowired
	private PortalEquipmentRecordService portalEquipmentRecordService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException {
		portalEquipmentRecordDto = portalEquipmentRecordService.addEntity(portalEquipmentRecordDto);
		if (null == portalEquipmentRecordDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(portalEquipmentRecordDto);
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getPortalEquipmentRecordById(@RequestBody PortalEquipmentRecordDTO portalEquipmentRecordDto) throws BaseException {
		portalEquipmentRecordDto = portalEquipmentRecordService.findEntity(portalEquipmentRecordDto.getRecordId());
		if (null != portalEquipmentRecordDto) {
			return RetResponse.makeOKRsp(portalEquipmentRecordDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody PortalEquipmentRecordDTO portalEquipmentRecordDto)  throws BaseException {
		int record = portalEquipmentRecordService.updateEntity(portalEquipmentRecordDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(portalEquipmentRecordService.findEntity(portalEquipmentRecordDto.getRecordId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getPortalEquipmentRecordList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<PortalEquipmentRecordDTO> portalEquipmentRecordDtoList = portalEquipmentRecordService.findEntityList(paramsMap);
		if (null != portalEquipmentRecordDtoList) {
			return RetResponse.makeOKRsp(portalEquipmentRecordDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
