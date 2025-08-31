package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyScoreDTO;
import com.airclub.service.SyScoreService;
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
import java.util.List;
import java.util.Map;

@Api(tags = "Interface", description = "/score")
@Transactional
@RestController
@RequestMapping("/score")
public class SyScoreController {

	private Logger logger = LoggerFactory.getLogger(SyScoreController.class);

	@Autowired
	private SyScoreService syScoreService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyScoreDTO syScoreDto) throws BaseException {
		syScoreDto = syScoreService.addEntity(syScoreDto);
		if (null == syScoreDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syScoreDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyScoreDTO syScoreDto) throws BaseException  {
		boolean delReturnBl = syScoreService.deleteEntity(syScoreDto.getScoreId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syScoreDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyScoreById(@RequestBody SyScoreDTO syScoreDto) throws BaseException {
		syScoreDto = syScoreService.findEntity(syScoreDto.getScoreId());
		if (null != syScoreDto) {
			return RetResponse.makeOKRsp(syScoreDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyScoreDTO syScoreDto)  throws BaseException {
		int record = syScoreService.updateEntity(syScoreDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syScoreService.findEntity(syScoreDto.getScoreId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyScoreList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyScoreDTO> syScoreDtoList = syScoreService.findEntityList(paramsMap);
		if (null != syScoreDtoList) {
			return RetResponse.makeOKRsp(syScoreDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("查询同部门人指定课程的成绩")
	@RequestMapping(value = "get_same_department_staff_score", method = RequestMethod.POST)
	public RetResult getSameDepartmentStaffScoreList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		List<SyScoreDTO> syScoreDtoList = syScoreService.findSameDepartmentStaffScoreList(paramsMap);
		if (null != syScoreDtoList) {
			return RetResponse.makeOKRsp(syScoreDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation("按部门录入成绩")
	@RequestMapping(value = "save_same_department_staff_score", method = RequestMethod.POST)
	public RetResult saveSameDepartmentStaffScoreList(@RequestBody SyScoreDTO syScoreDTO) throws BaseException {
		Integer record = syScoreService.saveSameDepartmentStaffScore(syScoreDTO);
		if (null != record) {
			return RetResponse.makeOKRsp(record);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
	}

}
