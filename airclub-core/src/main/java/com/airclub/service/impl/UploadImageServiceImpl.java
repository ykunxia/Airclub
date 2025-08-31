package com.airclub.service.impl;

import com.airclub.bo.ImageUpSizeBO;
import com.airclub.constant.ConfigItemDef;
import com.airclub.constant.ImageDef;
import com.airclub.core.ret.BaseException;
import com.airclub.service.UploadImageService;
import com.airclub.core.util.ImageCompressUtil;
import com.airclub.spring.SpringContext;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.airclub.constant.ConfigItemDef.IMAGE_TYPE_SIZE;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/10/23 下午1:28
 * Description:
 ***/
@Component
public class UploadImageServiceImpl implements UploadImageService {
    Logger logger = LoggerFactory.getLogger(UploadImageServiceImpl.class);

    @Value("${image.upload.repository}")
    private String repository;

    @Value("${image.upload.file.size.max:2048L}")
    private Long fileSizeMax;

    @Value("${image.compress.width.max:300}")
    private int maxWidth;

    @Value("${image.compress.height.max:250}")
    private int maxHeight;

    @Value("${image.compress.delete.source.file:true}")
    private Boolean deleteSourceFile;

    void insertImageUpRecord(String imageUrl, Integer tenantId, String imageType) {
        String insertSQL = "INSERT INTO PORTAL_IMAGE_UPLOAD_RECORD (IMAGE_URL, TENANT_ID, GMT_CREATED, IMAGE_TYPE) VALUES(?, ?, ?, ?)";
        JdbcTemplate jdbcTemplate = SpringContext.getBean("jdbcTemplate", JdbcTemplate.class);
        jdbcTemplate.update(insertSQL, imageUrl, tenantId, new Date(), imageType);
    }

    void deleteImageUpRecord(String imageUrl, Integer tenantId) {
        String deleteSQL = "DELETE FROM PORTAL_IMAGE_UPLOAD_RECORD WHERE IMAGE_URL = ? AND TENANT_ID = ?";
        JdbcTemplate jdbcTemplate = SpringContext.getBean("jdbcTemplate", JdbcTemplate.class);
        jdbcTemplate.update(deleteSQL, imageUrl, tenantId);
    }

    /**
     * 获取图片规格
     * @param imageType
     * @return
     */
    private ImageUpSizeBO getImageMaxSizeByImageType(String imageType) throws BaseException {
        if (StringUtils.isBlank(imageType)) {
            throw new BaseException("param.error.miss", "imageType");
        }
        ImageUpSizeBO imageUpSizeBO = null;
        if (MapUtils.isEmpty(ConfigItemDef.imageUpSizeMap)) {
            JdbcTemplate jdbcTemplate = SpringContext.getBean("jdbcTemplate", JdbcTemplate.class);
            List<Map<String, Object>> configItemParamList;
            Object[] args = new Object[]{IMAGE_TYPE_SIZE};
            String selectSQL = "SELECT PARAM_CODE, PARAM_VALUE, DEFAULT_VALUE from CONFIG_ITEM_PARAM WHERE PARAM_CODE = ?";
            configItemParamList = jdbcTemplate.queryForList(selectSQL, args);
            if (null == configItemParamList || configItemParamList.isEmpty()) {
                logger.error("========【CONFIG_ITEM_PARAM】没查到数据");
            }
            else if (configItemParamList.size() == 1) {
                String paramValue = MapUtils.getString(configItemParamList.get(0), "PARAM_VALUE");
                if (Objects.isNull(paramValue)) {
                    paramValue = MapUtils.getString(configItemParamList.get(0), "DEFAULT_VALUE");
                }
                JSONObject imageTypeSizeJsonObject = JSONObject.parseObject(paramValue);
                ConfigItemDef.imageUpSizeMap = new HashMap<>();
                for (String jsonKey : imageTypeSizeJsonObject.keySet()) {
                    imageUpSizeBO = imageTypeSizeJsonObject.getObject(jsonKey, ImageUpSizeBO.class);
                    ConfigItemDef.imageUpSizeMap.put(jsonKey, imageUpSizeBO);
                }
            }
        }
        if (MapUtils.isEmpty(ConfigItemDef.imageUpSizeMap)) {
            logger.error("==========imageUpSizeMap=====isNull");
            return imageUpSizeBO;
        }
        imageUpSizeBO = ConfigItemDef.imageUpSizeMap.get(imageType);
        if (null == imageUpSizeBO) {
            logger.error("==========缺少配置，请向【CONFIG_ITEM_PARAM】表新增您要上传的图片类型");
        }
        return imageUpSizeBO;
    }

    @Override
    public Map<String, Object> singleImageUpLoad(MultipartFile file, Map<String, Object> paramsMap) throws BaseException, IOException {
        // 租户标识
        Integer tenantId = MapUtils.getInteger(paramsMap, "tenantId");
        String oldFile = MapUtils.getString(paramsMap, "oldFile");
        String imageType = MapUtils.getString(paramsMap, "imageType");
        //失败集合
        List<Map> listFailure = new ArrayList();
        Map<String, Object> uploadResultMap = uploadImage(file, tenantId, listFailure, oldFile, imageType);
        if (CollectionUtils.isNotEmpty(listFailure)) {
            uploadResultMap = new HashMap<>();
            uploadResultMap.put("result", "false");
            uploadResultMap = listFailure.get(0);
        }
        return uploadResultMap;
    }

    @Override
    public Map<String, List> multiImageUpLoad(@RequestParam("files") MultipartFile[] files, Map<String, Object> paramsMap) throws BaseException, IOException {
        // 租户标识
        Integer tenantId = MapUtils.getInteger(paramsMap, "tenantId");
        String imageType = MapUtils.getString(paramsMap, "imageType");
        //返回的结果
        Map<String, List> returnMap = new HashMap();
        //成功集合
        List listSuccess = new ArrayList();
        //失败集合
        List listFailure = new ArrayList();

        Map uploadResultMap;
        for (MultipartFile file : files) {
            uploadResultMap = uploadImage(file, tenantId, listFailure, null, imageType);
            if (null != uploadResultMap) {
                listSuccess.add(uploadResultMap);
            }
        }
        returnMap.put("successList", listSuccess);
        returnMap.put("failList", listFailure);
        return returnMap;
    }

    @Override
    public Map<String, List> batchDeleteImageFile(List<String> deleteImageList, Map paramsMap) throws BaseException, IOException {
        //返回的结果
        Map<String, List> returnMap = new HashMap();
        //成功集合
        List listSuccess = new ArrayList();
        //失败集合
        List listFailure = new ArrayList();
        Integer tenantId = MapUtils.getInteger(paramsMap, "tenantId");
        for (String oldFile : deleteImageList) {
            boolean deleteBl = deleteImageFile(oldFile, tenantId);
            if (deleteBl) {
                listSuccess.add(oldFile);
            }
            else {
                listFailure.add(oldFile);
            }
        }
        returnMap.put("successList", listSuccess);
        returnMap.put("failList", listFailure);
        return returnMap;
    }

    // 删除文件
    private boolean deleteImageFile(String oldFile, Integer tenantId) {
        boolean deleteBl = false;
        if (StringUtils.isNotBlank(oldFile) && oldFile.indexOf(ImageDef.uploadImageUrlPrefix) > -1) {
            oldFile = oldFile.substring(oldFile.indexOf(ImageDef.uploadImageUrlPrefix));
            File deleteFile = new File(repository + oldFile);
            deleteBl = deleteFile.delete();
            if (logger.isInfoEnabled()) {
                logger.info("=======delete=old-file:[{}], {}", deleteBl, deleteFile.getAbsolutePath());
            }
            deleteImageUpRecord(oldFile, tenantId);
        }
        return deleteBl;
    }

    /***
     * 上传文件
     * @param file
     * @param tenantId
     * @param listFailure
     * @return
     * @throws BaseException
     * @throws IOException
     */
    @Transactional(timeout = 15)
    Map uploadImage(MultipartFile file, Integer tenantId, List listFailure, String oldFile, String imageType) throws BaseException, IOException {

        // 要上传压缩图片的规格
        ImageUpSizeBO imageUpSizeBO = getImageMaxSizeByImageType(imageType);

        //返回的文件上传结果对象
        Map uploadResultMap;

        // 文件保存的相对路径
        String sourceFileRelativePath;
        // 压缩文件的相对路径
        String compressFileRelativePath;
        // 源文件的绝对路径
        String sourceFileAbsolutePath;
        // 保存的源文件的文件对象
        File sourceFile;
        // 压缩文件的文件对象
        File compressFile;
        //
        StringBuilder stringBuilder;

        // 上传文件的文件名
        String fileName;
        // 文件后缀名
        String suffixName;
        // 文件大小
        Long fileSize;
        fileName = file.getOriginalFilename();
        //文件大小
        fileSize = file.getSize();
        if (fileSize == 0) {
            uploadResultMap = new HashMap();
            uploadResultMap.put("fileName", fileName);
            uploadResultMap.put("fileSize", fileSize);
            uploadResultMap.put("errorMsg", "File can not be empty!");
            listFailure.add(uploadResultMap);
            return null;
        }
        if (fileSize > fileSizeMax) {
            logger.warn("上传的文件=>文件名:{},大小为:{};系统设置上传的文件最大：{}B", fileName, fileSize, fileSizeMax);
            //上传的文件大小超标
            uploadResultMap = new HashMap();
            uploadResultMap.put("fileName", fileName);
            uploadResultMap.put("fileSize", fileSize);
            uploadResultMap.put("errorMsg", "上传文件最大：" + fileSizeMax + "B");
            listFailure.add(uploadResultMap);
            return null;
        }
        if (StringUtils.isBlank(fileName) || fileName.indexOf(".") <= 0) {
            uploadResultMap = new HashMap();
            uploadResultMap.put("fileName", fileName);
            uploadResultMap.put("errorMsg", "File Name Exception [{" + fileName + "}]");
            listFailure.add(uploadResultMap);
            return null;
        }
        //文件后缀，带.
        suffixName = fileName.substring(fileName.lastIndexOf("."));
        if (!".jpg".equalsIgnoreCase(suffixName) && !".png".equalsIgnoreCase(suffixName)) {
            logger.info("不是图片类型，不压缩:{}", fileName);
            uploadResultMap = new HashMap();
            uploadResultMap.put("fileName", fileName);
            uploadResultMap.put("errorMsg", "不是图片类型，不压缩");
            listFailure.add(uploadResultMap);
            return null;
        }


        // 规范路径格式
        if (!repository.endsWith(File.separator)) {
            repository += File.separator;
        }

        // 删除旧文件
        deleteImageFile(oldFile, tenantId);

        //上传目录
        StringBuilder uploadRepository = new StringBuilder(repository);
        uploadRepository.append(ImageDef.uploadImageUrlPrefix);
        if (null != tenantId) {
            uploadRepository.append(tenantId + File.separator);
        }
        Date todayDate = new Date();
        // 存放的目录
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        SimpleDateFormat sdfTime = new SimpleDateFormat("HHmmssms");
        uploadRepository.append(sdf.format(todayDate));
        uploadRepository.append(File.separator);
        // 临时文件夹不存在,新建临时上传路径
        File newRepositoryPath = new File(uploadRepository.toString());
        if (!newRepositoryPath.exists()) {
            newRepositoryPath.mkdirs();
        }

        stringBuilder = new StringBuilder();
        stringBuilder.append(fileName, 0, fileName.lastIndexOf("."));
        stringBuilder.append("_" + sdfTime.format(todayDate));
        //要保存的压缩文件名
        compressFileRelativePath = stringBuilder.toString() + "_small";

        // 保存的源文件和压缩目前文件加上后缀名
        stringBuilder.append(suffixName);
        compressFileRelativePath += suffixName;

        sourceFileRelativePath = stringBuilder.toString();

        sourceFileAbsolutePath = uploadRepository.toString() + sourceFileRelativePath;
        sourceFile = new File(sourceFileAbsolutePath);
        //上传目录是否存在，不存在，则新建
        if (!sourceFile.getParentFile().exists()) {
            sourceFile.getParentFile().mkdirs();
        }
        // 生成源文件
        file.transferTo(sourceFile);

        // 压缩文件
        compressFile = new File(uploadRepository.toString() + compressFileRelativePath);

        // 图片压缩后最大宽度
        int imageCompressMaxWidth;
        // 图片压缩后最大调试
        int imageCompressMaxHeight;
        if (Objects.nonNull(imageUpSizeBO)) {
            imageCompressMaxWidth = imageUpSizeBO.getMaxWidth() == 0 ? maxWidth : imageUpSizeBO.getMaxWidth();
            imageCompressMaxHeight = imageUpSizeBO.getMaxHeight() == 0 ? maxHeight : imageUpSizeBO.getMaxHeight();
        }
        else {
            imageCompressMaxWidth = maxWidth;
            imageCompressMaxHeight = maxHeight;
            logger.warn("========使用默认的宽高比，maxWidth:{}, maxHeight:{}", imageCompressMaxWidth, imageCompressMaxHeight);
        }
        // 生成压缩文件
        compressFileRelativePath = ImageCompressUtil.compressImageFile(sourceFile, compressFile, imageCompressMaxWidth, imageCompressMaxHeight, 0.9f);
        if (logger.isInfoEnabled()) {
            logger.info("上传的文件压缩文件已经生成:{}", compressFileRelativePath);
        }
        compressFileRelativePath = compressFileRelativePath.replace("\\", "/");

        repository = repository.replace("/\\", "/");

        uploadResultMap = new HashMap();
        if (compressFileRelativePath.startsWith(repository)) {
            compressFileRelativePath = compressFileRelativePath.substring(repository.length());
        }
        if (compressFileRelativePath.startsWith(File.separator)) {
            compressFileRelativePath = compressFileRelativePath.substring(1);
        }

        uploadResultMap.put("compressFile", compressFileRelativePath);
        uploadResultMap.put("compressFileSize", compressFile.length() + "B");
        if (deleteSourceFile) {
            sourceFile.delete();
        }
        if (logger.isInfoEnabled()) {
            logger.info("UploadFile success. FilePath-[{}].", sourceFileAbsolutePath);
        }
        // 记录图片上传记录
        insertImageUpRecord(compressFileRelativePath, tenantId, imageType);
        return uploadResultMap;
    }
}
