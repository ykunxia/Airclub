package com.airclub.util;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.ftp.FTPSClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;


@Service
public class SftpUtil {
    Logger logger = LoggerFactory.getLogger(SftpUtil.class);

    @Value("${ftp.ip}")
    private String hostname;

    @Value("${ftp.port}")
    private Integer port;

    @Value("${ftp.username}")
    private String username;

    @Value("${ftp.password}")
    private String password;

    private FTPSClient ftpsClient = null;


    /**
     * 初始化ftp服务器
     */
    public void init() {
        ftpsClient = new FTPSClient(false);
        try {
            ftpsClient.connect(hostname, port);
            int reply = ftpsClient.getReplyCode();
            if (FTPReply.isPositiveCompletion(reply)) {
                // Login
                if (ftpsClient.login(username, password)) {
                    logger.info("connect successfu...");
                    // Set protection buffer size
                    ftpsClient.execPBSZ(0);
                    // Set data channel protection to private
                    ftpsClient.execPROT("P");
                    // Enter local passive mode
                    ftpsClient.enterLocalPassiveMode();
                    //二进制传输
                    ftpsClient.setFileType(FTP.BINARY_FILE_TYPE);
                }
                else {
                    logger.error("FTP login failed");
                }
            }
            else {
                logger.error("FTP connect to host failed");
            }
        }
        catch (IOException ioException) {
            logger.error("===IOException=={}", ioException);
        }
    }

    /***
     * 上传-文件名不变
     * @param localFilePath
     * @param remotePath
     * @return
     */
    public boolean uploadFile(String localFilePath, String remotePath) {
        return uploadFile(localFilePath, remotePath, null);
    }
    /***
     * 上传文件
     * @param localFilePath
     * @param remotePath
     * @param remoteFileName
     * @return
     */
    public boolean uploadFile(String localFilePath, String remotePath, String remoteFileName) {
        try {
            File localFile = new File(localFilePath);
            if (StringUtils.isEmpty(remoteFileName)) {
                remoteFileName = localFile.getName();
            }

            String[] remoteDirectoryArr = remotePath.split("/");
            for (String str : remoteDirectoryArr) {
                ftpsClient.makeDirectory(str);
                ftpsClient.changeWorkingDirectory(str);
            }
            // Store file on host
            InputStream is = new FileInputStream(localFilePath);
            String remoteFilenameTmp = remoteFileName.concat(".tmp");
            if (ftpsClient.storeFile(remoteFilenameTmp, is)) {
                ftpsClient.rename(remoteFilenameTmp, remoteFileName);
                is.close();
            }
            else {
                logger.error("Could not store file");
            }
            // Logout
            ftpsClient.logout();
        }
        catch (FileNotFoundException fileNotFoundException) {
            logger.error("===FileNotFoundException==={}", fileNotFoundException);
        }
        catch (IOException ioException) {
            logger.error("===IOException==={}", ioException);
        }
        return false;
    }
}
