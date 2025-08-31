package com.airclub.servlet;

import com.airclub.core.ret.obj.RetResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.airclub.core.util.ImageCompressUtil;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@WebServlet(urlPatterns = "/image/uploadServlet")
public class ImageUploadServlet extends HttpServlet {
    private static final long serialVersionUID = 4276338672428787623L;

    Logger logger = LoggerFactory.getLogger(ImageUploadServlet.class);

    @Value("${image.upload.repository}")
    private String repository;

    @Value("${image.upload.file.size.max}")
    private Long fileSizeMax;

    @Value("${image.compress.width.max}")
    private Integer maxWidth;

    @Value("${image.compress.height.max}")
    private Integer maxHeight;

    @Value("${image.compress.delete.source.file}")
    private Boolean deleteSourceFile;

    /***
     * 设置是否将上传文件已临时文件的形式保存在磁盘的临界值（以[字节]为单位的int值）
     * 4M
     */
    Integer thresholdSize = 4096000;

    /**
     * 构造方法
     */
    public ImageUploadServlet() {
        super();
    }

    /**
     * 本地编码
     */
    private static final String LOCAL_CHARSET = "UTF-8";

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:ms");

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        logger.info("=============service=={}============", sdf.format(new Date()));
        super.service(req, resp);
    }

    @Override
    public void init() throws ServletException {
        logger.info("=============init=={}============", sdf.format(new Date()));
        super.init();
    }

    /***
     *
     */
    @Override
    public void destroy() {
        logger.info("=============destroy=={}============", sdf.format(new Date()));
        super.destroy();
    }

    /***
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        upload(request, response);
    }

    /***
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        upload(request, response);
    }

    /***
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    private void upload(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            request.setCharacterEncoding(LOCAL_CHARSET);
        }
        catch (UnsupportedEncodingException ex) {
            logger.error("UnsupportedEncodingException:{}", ex.getMessage());
            response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(500, ex.getMessage())));
            response.flushBuffer();
            return;
        }
        response.setContentType("text/plain; charset=" + LOCAL_CHARSET);
        //返回的结果
        Map returnMap = new HashMap();
        //成功集合
        List listSuccess = new ArrayList();
        //失败集合
        List listFailure = new ArrayList();
        //返回的文件上传结果对象
        JSONObject jsonObject;
        //上传目录
        StringBuilder uploadRepository = new StringBuilder(repository);

        //上传文件
        DiskFileItemFactory factory = new DiskFileItemFactory();
        if (fileSizeMax == null || fileSizeMax == 0) {
            fileSizeMax = 2048L;
        }
        // 规范路径格式
        if (StringUtils.isNoneBlank(repository) && !(repository.endsWith("/") || repository.endsWith(File.separator))) {
            uploadRepository.append(repository);
            uploadRepository.append(File.separator);
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM/dd");
        SimpleDateFormat sdfTime = new SimpleDateFormat("HHmmssms");
        uploadRepository.append(sdf.format(new Date()));
        uploadRepository.append(File.separator);
        // 临时文件夹不存在,新建临时上传路径
        File newRepositoryPath = new File(uploadRepository.toString());
        if (!newRepositoryPath.exists()) {
            newRepositoryPath.mkdirs();
        }
        // Set factory constraints
        // 设置最多只允许在内存中存储的数据,单位:字节
        // 设置是否将上传文件已临时文件的形式保存在磁盘的临界值（以[字节]为单位的int值），如果从没有调用该方法设置此临界值，将会采用系统默认值10KB
        factory.setSizeThreshold(thresholdSize);
        factory.setRepository(new File(uploadRepository.toString()));
        // Create a new file upload handler
        ServletFileUpload upload = new ServletFileUpload(factory);
        // Set overall request size constraint
        upload.setSizeMax(fileSizeMax);
        // Parse the request
        List<?> fileItems;
        try {
            fileItems = upload.parseRequest(request);
        }
        catch (FileUploadException ex) {
            logger.error("FileUploadException:{}", ex.getMessage());
            response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(406, ex.getMessage())));
            response.flushBuffer();
            return;
        }
        // 依次处理每个上传的文件
        Iterator<?> iterator = fileItems.iterator();
        //多文件上传，单个文件
        FileItem fileItem;
        //上传文件的文件名
        String fileName;
        //文件大小
        Long fileSize;
        //服务器端保存的文件名
        String saveFileName;
        //服务器端保存的压缩文件名
        String saveCompressFileName;
        //服务器端保存文件路径
        String saveFilePath;
        //服务器端保存文件
        File saveFile;
        StringBuilder stringBuilder;
        //服务器端保存压缩文件
        File saveCompressFile;
        //后缀名
        String subfix;
        while (iterator.hasNext()) {
            fileItem = (FileItem) iterator.next();
            // 忽略其他不是文件域的所有表单信息
            if (fileItem.isFormField()) {
                logger.error("不是文件域");
                jsonObject = new JSONObject();
                jsonObject.put("errorMsg", "不是文件域!");
                if (fileItems.size() == 1) {
                    response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(406, jsonObject.getString("errorMsg"))));
                    response.flushBuffer();
                    return;
                }
                listFailure.add(jsonObject);
                break;
            }
            fileName = fileItem.getName();
            //文件大小
            fileSize = fileItem.getSize();
            if (fileSize == 0) {
                jsonObject = new JSONObject();
                jsonObject.put("fileName", fileName);
                jsonObject.put("fileSize", fileSize);
                jsonObject.put("errorMsg", "File can not be empty!");
                if (fileItems.size() == 1) {
                    response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(406, jsonObject.getString("errorMsg"))));
                    response.flushBuffer();
                    return;
                }
                listFailure.add(jsonObject);
                break;
            }
            else if (fileSize > fileSizeMax) {
                logger.warn("上传的文件=>文件名:{},大小为:{};系统设置上传的文件最大：{}B", fileName, fileSize, fileSizeMax);
                //上传的文件大小超标
                jsonObject = new JSONObject();
                jsonObject.put("fileName", fileName);
                jsonObject.put("fileSize", fileSize);
                jsonObject.put("errorMsg", "上传文件最大：" + fileSizeMax + "B");
                if (fileItems.size() == 1) {
                    response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(406, jsonObject.getString("errorMsg"))));
                    response.flushBuffer();
                    return;
                }
                listFailure.add(jsonObject);
                break;
            }
            if (StringUtils.isBlank(fileName) || fileName.indexOf(".") <= 0) {
                jsonObject = new JSONObject();
                jsonObject.put("fileName", fileName);
                jsonObject.put("errorMsg", "File Name Exception [{" + fileName + "}]");
                if (fileItems.size() == 1) {
                    response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(406, jsonObject.getString("errorMsg"))));
                    response.flushBuffer();
                    return;
                }
                listFailure.add(jsonObject);
                break;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(fileName.substring(0, fileName.lastIndexOf(".")));
            stringBuilder.append("_");
            stringBuilder.append(sdfTime.format(new Date()));
            //要保存的压缩文件名
            saveCompressFileName = stringBuilder.toString() + "_small";
            //文件后缀，带.
            subfix = fileName.substring(fileName.lastIndexOf("."));
            stringBuilder.append(subfix);
            saveCompressFileName += subfix;
            saveFileName = stringBuilder.toString();

            saveFilePath = uploadRepository.toString() + saveFileName;
            saveFile = new File(saveFilePath);
            saveCompressFile = new File(uploadRepository.toString() + saveCompressFileName);
            //上传目录是否存在，不存在，则新建
            if (!saveFile.getParentFile().exists()) {
                saveFile.getParentFile().mkdirs();
            }
            if (saveFile.exists()) {
                logger.warn("File Name Exists,FilePath [{}]", saveFilePath);
                jsonObject = new JSONObject();
                jsonObject.put("fileName", fileName);
                jsonObject.put("errorMsg", "File Name Exists,FilePath [{" + saveFilePath + "}]");
                if (fileItems.size() == 1) {
                    response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(400, jsonObject.getString("errorMsg"))));
                    response.flushBuffer();
                    return;
                }
                listFailure.add(jsonObject);
                break;
            }
            jsonObject = new JSONObject();
            try {
                // save file to directory of upload
                fileItem.write(saveFile);
                if (".jpg".equalsIgnoreCase(subfix) || ".png".equalsIgnoreCase(subfix)) {
                    saveCompressFileName = ImageCompressUtil.compressImageFile(saveFile, saveCompressFile, maxWidth, maxHeight, 0.9f);
                    logger.info("上传的文件压缩文件已经生成:{}", saveCompressFileName);
                    jsonObject.put("compressFile", saveCompressFile.getAbsolutePath().substring(saveCompressFile.getAbsolutePath().indexOf(repository)));
                    jsonObject.put("compressFileSize", saveCompressFile.length() + "B");
                    if (deleteSourceFile) {
                        saveFile.delete();
                    }
                    else {
                        jsonObject.put("file", saveFile.getAbsolutePath().substring(saveFile.getAbsolutePath().indexOf(repository)));
                        jsonObject.put("fileSize", fileSize + "B");
                    }
                }
                else {
                    logger.info("不是图片类型，不压缩:{}", saveCompressFileName);
                }
            }
            catch (Exception ex) {
                logger.error("FileItem.Write-Exception:{}", ex.getMessage());
                response.getWriter().print(JSON.toJSONString(RetResponse.makeRsp(500, ex.getMessage())));
                response.flushBuffer();
                return;
            }

            logger.info("UploadFile success. FilePath-[{}].", saveFilePath);
            if (fileItems.size() == 1) {
                response.getWriter().print(JSON.toJSONString(RetResponse.makeOKRsp(jsonObject)));
                response.flushBuffer();
                return;
            }
            listSuccess.add(jsonObject);
        }

        returnMap.put("successList", listSuccess);
        returnMap.put("failList", listFailure);
        response.getWriter().print(JSON.toJSONString(RetResponse.makeOKRsp(returnMap)));
        response.flushBuffer();
    }
}
