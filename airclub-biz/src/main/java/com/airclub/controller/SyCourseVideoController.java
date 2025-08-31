package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.SyCourseDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.SyCourseVideoDTO;
import com.airclub.service.CommonService;
import com.airclub.service.RandomValueService;
import com.airclub.service.SyCourseService;
import com.airclub.service.SyCourseVideoService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ServletUtil;
import com.airclub.util.VideoUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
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

@Api(tags = "Interface", description = "/course/video")
@Transactional
@RestController
@RequestMapping("/course/video")
public class SyCourseVideoController {
	Logger logger = LoggerFactory.getLogger(SyCourseVideoController.class);

	@Autowired
	private SyCourseVideoService syCourseVideoService;

	@Autowired
	ThreadI18NMessage threadI18NMessage;

	@Autowired
	CommonService commonService;

	@Autowired
	SyCourseService syCourseService;

	@Autowired
	RandomValueService randomValueService;

	@Value("${video.upload.save.path:}")
	private String videoUploadSavePath;

	@ApiOperation("添加")
	@RequestMapping(value = "add", method = RequestMethod.POST)
	public RetResult add(@RequestBody SyCourseVideoDTO syCourseVideoDto) throws BaseException {
		syCourseVideoDto = syCourseVideoService.addEntity(syCourseVideoDto);
		if (null == syCourseVideoDto) {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("save.fail"));
		}
		else {
			return RetResponse.makeOKRsp(syCourseVideoDto);
		}
	}

	@ApiOperation("删除")
	@RequestMapping(value = "delete", method = RequestMethod.DELETE)
	public RetResult delete(@RequestBody SyCourseVideoDTO syCourseVideoDto) throws BaseException  {
		boolean delReturnBl = syCourseVideoService.deleteEntity(syCourseVideoDto.getVideoId());
		if (delReturnBl) {
			return RetResponse.makeOKRsp(syCourseVideoDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
		}
	}

	@ApiOperation("批量删除")
	@RequestMapping(value = "batch_delete", method = RequestMethod.POST)
	public RetResult delete(@RequestBody List<Long> videoIdList) throws BaseException  {
		SyCourseVideoDTO syCourseVideoDTO;
		String uploadPath;
		for (Long videoId : videoIdList) {
			syCourseVideoDTO = syCourseVideoService.findEntity(videoId);
			uploadPath = videoUploadSavePath;
			if (uploadPath.endsWith(File.separator)) {
				uploadPath = uploadPath.substring(0, uploadPath.length() -1);
			}
			uploadPath += syCourseVideoDTO.getVideoUrl();
			File delFile = new File(uploadPath);
			boolean delBl;
			if (delFile.exists()) {
				delBl = delFile.delete();
				logger.info("=====视频{}删除结果：{}", uploadPath, (delBl ? "成功" : "失败") );
				// 删除截图
				if (uploadPath.lastIndexOf(".") > 0) {
					uploadPath = uploadPath.substring(0, uploadPath.lastIndexOf("."));
				}
				uploadPath += ".png";
				delFile = new File(uploadPath);
				delBl = delFile.delete();
				logger.info("=====视频截图{}删除结果：{}", uploadPath, (delBl ? "成功" : "失败") );
			}
			else {
				logger.info("=====视频{}不存在：{}", uploadPath);
			}
			boolean delBoolean = syCourseVideoService.deleteEntity(videoId);
			if (!delBoolean) {
				return RetResponse.makeErrRsp(threadI18NMessage.getMessage("delete.fail"));
			}
		}
		return RetResponse.makeOKRsp(videoIdList);
	}

	@ApiOperation("查单条数据")
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public RetResult getSyCourseVideoById(@RequestBody SyCourseVideoDTO syCourseVideoDto) throws BaseException {
		syCourseVideoDto = syCourseVideoService.findEntity(syCourseVideoDto.getVideoId());
		if (null != syCourseVideoDto) {
			return RetResponse.makeOKRsp(syCourseVideoDto);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
		}
	}

	@ApiOperation("修改")
	@RequestMapping(value = "modify", method = RequestMethod.POST)
	public RetResult modify(@RequestBody SyCourseVideoDTO syCourseVideoDto)  throws BaseException {
		int record = syCourseVideoService.updateEntity(syCourseVideoDto);
		if (record == 1) {
			return RetResponse.makeOKRsp(syCourseVideoService.findEntity(syCourseVideoDto.getVideoId()));
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
		}
	}

	@ApiOperation("查看列表")
	@RequestMapping(value = "list", method = RequestMethod.POST)
	public RetResult getSyCourseVideoList(HttpServletRequest request) throws BaseException {
		Map paramsMap = ServletUtil.getArrayParams(request);
		PageInfo<SyCourseVideoDTO> syCourseVideoDtoList = syCourseVideoService.findEntityList(paramsMap);
		if (null != syCourseVideoDtoList) {
			return RetResponse.makeOKRsp(syCourseVideoDtoList);
		}
		else {
			return RetResponse.makeErrRsp(threadI18NMessage.getMessage("no.data"));
		}
	}

	/****
	 * 课程视频上传
	 * @param files 文件
	 * @param reName 是否重命名，Y-重命名，N-不重命名
	 * @param courseId 课程标识
	 * @param videoUrl 网络视频地址
	 * @param videoTitle 视频标题
	 * @param videoDesc 视频描述
	 * @param request 请求体
	 * @return 视频上传结果
	 * @throws BaseException
	 */
	@ApiOperation(value = "视频上传")
	@PostMapping(value = "/fileUpload/{reName}/{courseId}", produces = "application/json")
	public RetResult fileUpload(@RequestParam("files") MultipartFile[] files, @PathVariable String reName, @PathVariable Long courseId, @Nullable @RequestParam("videoUrl") String videoUrl,@Nullable @RequestParam("videoTitle") String videoTitle,@Nullable @RequestParam("videoDesc") String videoDesc, HttpServletRequest request) throws BaseException {
		logger.info("===fileUpload==courseId:{}", courseId);
		if (null == courseId) {
			throw new BaseException("param.error.miss", "courseId");
		}
		String userName = commonService.getAuthUserName();
		Long userId = commonService.getAuthUserId();

		// 视频/视频图片保存绝对路径
		String uploadAbsolutePath = videoUploadSavePath;
		while (uploadAbsolutePath.endsWith(File.separator)) {
			uploadAbsolutePath = uploadAbsolutePath.substring(0, uploadAbsolutePath.length() -1);
		}
		String uploadRelativePath = File.separator + userId + File.separator;
		uploadAbsolutePath += uploadRelativePath;
		File destFile = new File(uploadAbsolutePath);
		if (!destFile.exists()) {
			destFile.mkdirs();
		}

		SyCourseDTO syCourseDTO = syCourseService.findEntity(courseId);
		Map paramsMap = ServletUtil.getArrayParams(request);
		Map uploadResult = new HashMap();
		List<Map> uploadSuccessFileList = new ArrayList<>();
		List<Map> uploadFailFileList = new ArrayList<>();

		SyCourseVideoDTO syCourseVideoDTO;
		// 文件名
		String videoFileName;
		String videoImageName;
		// 视频保存的相对路径
		String videoSaveRelativePath;
		// 视频截图保存的绝对路径
		String videoImageAbsolutePath;
		// 视频截图保存的相对路径
		String videoImageSaveRelativePath;
		Map uploadAttachFileInfoMap;
		// 文件后缀名
		String suffixName;
		String todayString = ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT);
		// 网络视频
		if (StringUtils.isNotBlank(videoUrl)) {
			if (videoTitle == null) {
				videoTitle = videoUrl.lastIndexOf("/") > 0 ? videoUrl.substring(videoUrl.lastIndexOf("/") + 1) : videoUrl;
				videoTitle = videoTitle.indexOf(".") > 0 ? videoTitle.substring(0, videoTitle.indexOf(".")) : videoTitle;
			}
			videoImageAbsolutePath = uploadAbsolutePath + (videoTitle + ".png");
			videoImageSaveRelativePath = uploadRelativePath + (videoTitle + ".png");

			// 从视频载随机截取一张图片保存到指定位置 --- 网络视频
			VideoUtils.videoScreenshots(videoUrl, videoImageAbsolutePath);

			syCourseVideoDTO = new SyCourseVideoDTO();
			syCourseVideoDTO.setTenantId(MapUtils.getLong(paramsMap, "tenantId"));
			syCourseVideoDTO.setVideoTitle(videoTitle);
			syCourseVideoDTO.setVideoUrl(videoUrl);
			syCourseVideoDTO.setVideoImage(videoImageSaveRelativePath);
			syCourseVideoDTO.setVideoSource("2");
			syCourseVideoDTO.setVideoDesc(videoDesc);
			syCourseVideoDTO.setCourseId(courseId);
			syCourseVideoService.addEntity(syCourseVideoDTO);
		}
		// 本地视频
		else {
			for (MultipartFile file : files) {
				uploadAttachFileInfoMap = new HashMap();
				// 上传的文件名
				videoFileName = file.getOriginalFilename();
				uploadAttachFileInfoMap.put("source", videoFileName);
				Long fileSize = file.getSize();
				uploadAttachFileInfoMap.put("fileSize", fileSize);
				suffixName = "";
				if (videoFileName.lastIndexOf(".") > 0) {
					suffixName = videoFileName.substring(videoFileName.lastIndexOf("."));
				}
				// 指定重命令再用随机命名
				if (StringUtils.isNotBlank(reName) && "Y".equalsIgnoreCase(reName)) {
					// 随机生成
					videoFileName = userName + todayString  + "-" + syCourseDTO.getCourseName() + suffixName;
				}
				if (videoFileName.indexOf(".") > 0) {
					videoImageName = videoFileName.substring(0, videoFileName.indexOf(".")) + ".png";
				}
				else {
					videoImageName = videoFileName + ".png";
				}

				uploadAttachFileInfoMap.put("dest", videoFileName);

				destFile = new File(uploadAbsolutePath + videoFileName);
				if (destFile.exists()) {
					destFile.deleteOnExit();
				}
				videoSaveRelativePath = uploadRelativePath + videoFileName;
				videoImageSaveRelativePath = uploadRelativePath + videoImageName;
				try {
					// MultipartFile 对象的transferTo方法，用于文件保存（效率和操作比原先用FileOutStream方便和高效）
					file.transferTo(destFile);
					// 视频截图保存绝对路径
					videoImageAbsolutePath = destFile.getAbsolutePath().replace(".mp4", ".png");

					// 从视频载随机截取一张图片保存到指定位置 --- 本地视频
					VideoUtils.videoScreenshots(destFile.getAbsolutePath(), videoImageAbsolutePath);

					if (StringUtils.isBlank(videoTitle)) {
						// 如果没有传视频标题，就用视频名称做为视频标题
						videoTitle = videoFileName.substring(0, videoFileName.indexOf("."));
					}

					syCourseVideoDTO = new SyCourseVideoDTO();
					syCourseVideoDTO.setTenantId(MapUtils.getLong(paramsMap, "tenantId"));
					syCourseVideoDTO.setVideoTitle(videoTitle);
					syCourseVideoDTO.setVideoUrl(videoSaveRelativePath);
					syCourseVideoDTO.setVideoImage(videoImageSaveRelativePath);
					syCourseVideoDTO.setVideoSource("1");
					syCourseVideoDTO.setVideoDesc(videoDesc);
					syCourseVideoDTO.setCourseId(courseId);
					syCourseVideoService.addEntity(syCourseVideoDTO);
					uploadSuccessFileList.add(uploadAttachFileInfoMap);
				}
				catch (IOException ex) {
					uploadAttachFileInfoMap.put("msg", ex.getMessage());
					uploadFailFileList.add(uploadAttachFileInfoMap);
					logger.error("=======IOException:", ex);
				}
			}
		}


		uploadResult.put("sucess", uploadSuccessFileList);
		uploadResult.put("fail", uploadFailFileList);
		return RetResponse.makeOKRsp(uploadResult);
	}

}
