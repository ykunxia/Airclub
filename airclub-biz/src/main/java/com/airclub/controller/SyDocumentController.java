package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalUserDTO;
import com.airclub.model.SyCourseDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyDocumentDTO;
import com.airclub.service.SyCourseService;
import com.airclub.service.SyDocumentService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Api(tags = "Interface", description = "/document")
@Transactional
@RestController
@RequestMapping("/document")
public class SyDocumentController {

	private Logger logger = LoggerFactory.getLogger(SyDocumentController.class);

	@Autowired
	private SyDocumentService syDocumentService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@Autowired
	SyCourseService syCourseService;

	@Value("${document.upload.save.path:}")
	private String documentUploadSavePath;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyDocumentDTO syDocumentDto) throws BaseException {
		syDocumentDto = syDocumentService.addEntity(syDocumentDto);
		if (null == syDocumentDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syDocumentDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyDocumentDTO syDocumentDto) throws BaseException  {
		boolean delReturnBl = syDocumentService.deleteEntity(syDocumentDto.getDocumentId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syDocumentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("批量删除")
	@RequestMapping(value = "batch_delete", method = RequestMethod.POST)
	public RetResult delete(@RequestBody List<Long> documentIdList) throws BaseException  {
		SyDocumentDTO syDocumentDTO;
		String uploadPath;
		for (Long documentId : documentIdList) {
			syDocumentDTO = syDocumentService.findEntity(documentId);
			uploadPath = documentUploadSavePath;
			if (uploadPath.endsWith(File.separator)) {
				uploadPath = uploadPath.substring(0, uploadPath.length() -1);
			}
			uploadPath += syDocumentDTO.getDocumentPath();
			uploadPath += syDocumentDTO.getDocumentName();
			File delFile = new File(uploadPath);
			if (delFile.exists()) {
				delFile.delete();
			}
			boolean delBoolean = syDocumentService.deleteEntity(documentId);
			if (!delBoolean) {
				return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
			}
		}
		return RetResponse.makeOKRsp(documentIdList);
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyDocumentById(@RequestBody SyDocumentDTO syDocumentDto) throws BaseException {
		syDocumentDto = syDocumentService.findEntity(syDocumentDto.getDocumentId());
		if (null != syDocumentDto) {
			return RetResponse.makeOKRsp(syDocumentDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyDocumentDTO syDocumentDto)  throws BaseException {
		int record = syDocumentService.updateEntity(syDocumentDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syDocumentService.findEntity(syDocumentDto.getDocumentId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyDocumentList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyDocumentDTO> syDocumentDtoList = syDocumentService.findEntityList(paramsMap);
		if (null != syDocumentDtoList) {
			return RetResponse.makeOKRsp(syDocumentDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	@ApiOperation(value = "文档上传")
	@PostMapping(value = "/fileUpload/{reName}/{courseId}", produces = "application/json")
	public RetResult fileUpload(@RequestParam("files") MultipartFile[] files, @PathVariable String reName, @PathVariable Long courseId, HttpServletRequest request) throws BaseException {
		logger.info("===fileUpload==courseId:{}", courseId);
		if (null == courseId) {
			throw new BaseException("param.error.miss", "courseId");
		}
		String userName;
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			userName = loginUserDTO.getUserName();
		}
		else {
			throw new BaseException("login.info.get.fail");
		}

		SyCourseDTO syCourseDTO = syCourseService.findEntity(courseId);
		Map paramsMap = ServletUtil.getArrayParams(request);
		Map uploadResult = new HashMap();
		List<Map> uploadSuccessFileList = new ArrayList<>();
		List<Map> uploadFailFileList = new ArrayList<>();

		SyDocumentDTO syDocumentDto;
		// 文档保存的相对路径
		String documentPath;
		Map uploadAttachFileInfoMap;
		// 文件后缀名
		String suffixName;
		String todayString = ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT);
		for (MultipartFile file : files) {
			uploadAttachFileInfoMap = new HashMap();
			// 上传的文件名
			String filename = file.getOriginalFilename();
			uploadAttachFileInfoMap.put("source", filename);
			Long fileSize = file.getSize();
			uploadAttachFileInfoMap.put("fileSize", fileSize);
			suffixName = "";
			if (filename.lastIndexOf(".") > 0) {
				suffixName = filename.substring(filename.lastIndexOf("."));
			}
			// 指定重命令再用随机命名
			if (StringUtils.isNotBlank(reName) && "Y".equalsIgnoreCase(reName)) {
				// 随机生成
				filename = loginUserDTO.getUserName() + todayString  + "-" + syCourseDTO.getCourseName() + suffixName;
			}

			uploadAttachFileInfoMap.put("dest", filename);
			String uploadPath = documentUploadSavePath;
			if (!uploadPath.endsWith(File.separator)) {
				uploadPath += File.separator;
			}
			uploadPath += loginUserDTO.getUserId() + File.separator;
			documentPath = File.separator + loginUserDTO.getUserId() + File.separator;
			File dest = new File(uploadPath);
			if (!dest.exists()) {
				dest.mkdirs();
			}
			dest = new File(uploadPath + filename);
			if (dest.exists()) {
				dest.deleteOnExit();
			}
			try {
				// MultipartFile 对象的transferTo方法，用于文件保存（效率和操作比原先用FileOutStream方便和高效）
				file.transferTo(dest);
				syDocumentDto = new SyDocumentDTO();
				syDocumentDto.setTenantId(MapUtils.getLong(paramsMap, "tenantId"));
				syDocumentDto.setUserId(loginUserDTO.getUserId());
				syDocumentDto.setDocumentName(filename);
				syDocumentDto.setDocumentPath(documentPath);
				syDocumentDto.setCourseId(courseId);
				SyDocumentDTO syDocumentDTO = syDocumentService.addEntity(syDocumentDto);
				uploadSuccessFileList.add(uploadAttachFileInfoMap);
			} catch (IOException ex) {
				uploadAttachFileInfoMap.put("msg", ex.getMessage());
				uploadFailFileList.add(uploadAttachFileInfoMap);
				logger.error("=======IOException:", ex);
			}
		}
		uploadResult.put("sucess", uploadSuccessFileList);
		uploadResult.put("fail", uploadFailFileList);
		return RetResponse.makeOKRsp(uploadResult);
	}

}
