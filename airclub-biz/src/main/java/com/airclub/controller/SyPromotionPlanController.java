package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyPromotionPlanDTO;
import com.airclub.service.SyPromotionPlanService;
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

@Api(tags = "Interface", description = "/promotion/plan")
@Transactional
@RestController
@RequestMapping("/promotion/plan")
public class SyPromotionPlanController {

	private Logger logger = LoggerFactory.getLogger(SyPromotionPlanController.class);

	@Autowired
	private SyPromotionPlanService syPromotionPlanService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyPromotionPlanDTO syPromotionPlanDto) throws BaseException {
		syPromotionPlanDto = syPromotionPlanService.addEntity(syPromotionPlanDto);
		if (null == syPromotionPlanDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syPromotionPlanDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyPromotionPlanDTO syPromotionPlanDto) throws BaseException  {
		boolean delReturnBl = syPromotionPlanService.deleteEntity(syPromotionPlanDto.getPlanId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syPromotionPlanDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyPromotionPlanById(@RequestBody SyPromotionPlanDTO syPromotionPlanDto) throws BaseException {
		syPromotionPlanDto = syPromotionPlanService.findEntity(syPromotionPlanDto.getPlanId());
		if (null != syPromotionPlanDto) {
			return RetResponse.makeOKRsp(syPromotionPlanDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyPromotionPlanDTO syPromotionPlanDto)  throws BaseException {
		int record = syPromotionPlanService.updateEntity(syPromotionPlanDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syPromotionPlanService.findEntity(syPromotionPlanDto.getPlanId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyPromotionPlanList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyPromotionPlanDTO> syPromotionPlanDtoList = syPromotionPlanService.findEntityList(paramsMap);
		if (null != syPromotionPlanDtoList) {
			return RetResponse.makeOKRsp(syPromotionPlanDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

}
