package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.result.obj.RetResult;
import com.airclub.service.UploadImageService;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/10/23 下午1:47
 * Description:
 ***/
@Api(tags = "Interface", description = "/upload/image")
@Transactional
@RestController
@RequestMapping("/upload/image")
public class PortalUploadImageController {

    @Autowired
    UploadImageService uploadImageService;

    @ApiOperation("单个图片上传")
    @RequestMapping(value = "single_image_upLoad", method = RequestMethod.POST)
    public RetResult singleImageUpLoad(@RequestParam("file") MultipartFile file, @RequestParam("oldFile") String oldFile, @RequestParam("imageType") String imageType, HttpServletRequest request) throws BaseException, IOException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        if (Objects.nonNull(oldFile)) {
            paramsMap.put("oldFile", oldFile);
        }
        if (Objects.nonNull(imageType)) {
            paramsMap.put("imageType", imageType);
        }
        Map<String, Object> uploadResultMap =  uploadImageService.singleImageUpLoad(file, paramsMap);
        if ("false".equals(MapUtils.getString(uploadResultMap, "result"))) {
            return RetResponse.makeErrRsp(uploadResultMap);
        }
        else {
            return RetResponse.makeOKRsp(uploadResultMap);
        }
    }

    @ApiOperation("多图片上传")
    @RequestMapping(value = "multi_image_upLoad", method = RequestMethod.POST)
    public RetResult multiImageUpLoad(@RequestParam("files") MultipartFile[] files, @RequestParam("imageType") String imageType, HttpServletRequest request) throws BaseException, IOException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        if (Objects.nonNull(imageType)) {
            paramsMap.put("imageType", imageType);
        }
        Map<String, List> uploadResultMap =  uploadImageService.multiImageUpLoad(files, paramsMap);
        if (CollectionUtils.isNotEmpty(uploadResultMap.get("failList"))) {
            return RetResponse.makeErrRsp(uploadResultMap.get("failList"));
        }
        else if (CollectionUtils.isNotEmpty(uploadResultMap.get("successList"))) {
            return RetResponse.makeOKRsp(uploadResultMap.get("successList"));
        }
        else {
            return RetResponse.makeErrRsp(uploadResultMap);
        }
    }

    @ApiOperation("单个图片上传")
    @RequestMapping(value = "batch_delete_image", method = RequestMethod.POST)
    public RetResult avatar(@RequestBody List<String> deleteImageList, HttpServletRequest request) throws BaseException, IOException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Map<String, List> deleteImageFileResultMap =  uploadImageService.batchDeleteImageFile(deleteImageList, paramsMap);
        return RetResponse.makeOKRsp(deleteImageFileResultMap);
    }
}
