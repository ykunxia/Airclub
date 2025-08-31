package com.airclub.service;

import com.airclub.core.ret.BaseException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface UploadImageService {

    /***
     * 单图片上传
     * @param paramsMap
     * @return
     */
    Map<String, Object> singleImageUpLoad(MultipartFile file, Map<String, Object> paramsMap) throws BaseException, IOException;

    /***
     * 多图片上传
     * @param paramsMap
     * @return
     */
    Map<String, List> multiImageUpLoad(MultipartFile[] files, Map<String, Object> paramsMap) throws BaseException, IOException;

    /***
     * 批量删除图片
     * @param deleteImageList
     * @return
     * @throws BaseException
     * @throws IOException
     */
    Map<String, List> batchDeleteImageFile(List<String> deleteImageList, Map paramsMap) throws BaseException, IOException;
}
