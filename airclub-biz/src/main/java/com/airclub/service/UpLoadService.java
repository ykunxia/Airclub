package com.airclub.service;

public interface UpLoadService {

    /***
     * 辉县农商行认证数据上传:方式一
     */
    void ftpsAuthDataUpLoad1(String filePath);

    /***
     *
     * 辉县农商行认证数据上传:方式二
     * @param localFileAbsolutePath
     * @param remoteFilename
     * @param remoteDirectory
     */
    Boolean ftpsAuthDataUpLoad2(String localFileAbsolutePath, String remoteFilename, String remoteDirectory);

    /***
     * 修改文件名
     * @param remoteFilename
     * @param newFileName
     * @param remoteDirectory
     */
    Boolean ftpsRemoteFileReName(String remoteFilename, String newFileName, String remoteDirectory);
}
