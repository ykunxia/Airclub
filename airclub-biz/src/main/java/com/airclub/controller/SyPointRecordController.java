package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyPointRecordDTO;
import com.airclub.model.SyPointRecordDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.service.SyPointRecordService;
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

@Api(tags = "Interface", description = "/point/record")
@Transactional
@RestController
@RequestMapping("/point/record")
public class SyPointRecordController {
    private Logger logger = LoggerFactory.getLogger(SyPointRecordController.class);

    @Autowired
    private SyPointRecordService syPointRecordService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;


    @ApiOperation("添加")
    @RequestMapping(value = "add", method = RequestMethod.POST)
    public RetResult add(@RequestBody SyPointRecordDTO syPointRecordDto) throws BaseException {
        syPointRecordDto = syPointRecordService.addEntity(syPointRecordDto);
        if (null == syPointRecordDto) {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
        }
        else {
            return RetResponse.makeOKRsp(syPointRecordDto);
        }
    }

    @ApiOperation("删除")
    @RequestMapping(value = "delete", method = RequestMethod.DELETE)
    public RetResult delete(@RequestBody SyPointRecordDTO spPointRecordDto) throws BaseException  {
        boolean delReturnBl = syPointRecordService.deleteEntity(spPointRecordDto.getRecordId());
        if (delReturnBl) {
            return RetResponse.makeOKRsp(spPointRecordDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPointRecordById(@RequestBody SyPointRecordDTO spPointRecordDto) throws BaseException {
        spPointRecordDto = syPointRecordService.findEntity(spPointRecordDto.getRecordId());
        if (null != spPointRecordDto) {
            return RetResponse.makeOKRsp(spPointRecordDto);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyPointRecordDTO syPointRecordDto)  throws BaseException {
		int record = syPointRecordService.updateEntity(syPointRecordDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syPointRecordService.findEntity(syPointRecordDto));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

    @ApiOperation("查看列表")
    @RequestMapping(value = "list", method = RequestMethod.POST)
    public RetResult getSyPointRecordList(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PageInfo<SyPointRecordDTO> syPointRecordDtoList = syPointRecordService.findEntityList(paramsMap);
        if (null != syPointRecordDtoList) {
            return RetResponse.makeOKRsp(syPointRecordDtoList);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
        }
    }
}
