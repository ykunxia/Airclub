package com.airclub.util;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPReply;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.util.List;

/**
 * @author lyd
 * @date 2018/9/5 14:10
 */
@Service
public class FtpUtil {
    Logger logger = LoggerFactory.getLogger(FtpUtil.class);
    //ftp服务器地址
    @Value("${ftp.ip}")
    private String hostname;
    //ftp服务器端口号默认为3379
    @Value("${ftp.port}")
    private Integer port;
    //ftp登录账号
    @Value("${ftp.username}")
    private String username;
    //ftp登录密码
    @Value("${ftp.password}")
    private String password;

    private FTPClient ftpClient = null;

    /**
     * 初始化ftp服务器
     */
    public void init() {
        ftpClient = new FTPClient();
        ftpClient.setControlEncoding("utf-8");
        try {
            logger.info("connecting...ftp服务器:" + hostname + ":" + port);
            ftpClient.connect(hostname, port); //连接ftp服务器
            ftpClient.login(username, password); //登录ftp服务器
            int replyCode = ftpClient.getReplyCode(); //是否成功登录服务器
            if (!FTPReply.isPositiveCompletion(replyCode)) {
                logger.info("connect failed...ftp服务器:{}:{},username:{},password:{}", hostname, port, username, password);
            }
            else {
                logger.info("connect successfu...");
            }
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
        }
        catch (MalformedURLException e) {
            logger.error("==MalformedURLException=={}", e.getMessage());
        }
        catch (IOException e) {
            logger.error("==IOException=={}", e.getMessage());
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
            String remote = remotePath;
            if (remotePath != null && (!remotePath.endsWith("/") || !remotePath.endsWith("\\"))) {
//                remotePath += "/";
            }
            if (StringUtils.isEmpty(remoteFileName)) {
                remote += localFile.getName();
            }
            else {
                remote += remoteFileName;
            }
            //获取上传文件的输入流
            FileInputStream fileInputStream = new FileInputStream(localFile);
            //把文件推到服务器上
            ftpClient.storeFile(remote, fileInputStream);
            ftpClient.logout();
        }
        catch (FileNotFoundException ex) {
            logger.error("上传文件失败FileNotFoundException：{}", ex.getMessage());
        }
        catch (IOException ioex) {
            logger.error("上传文件失败IOException：{}", ioex.getMessage());
        }
        finally {
            if (ftpClient.isConnected()) {
                try {
                    ftpClient.disconnect();
                }
                catch (IOException e) {
                    logger.error("==IOException=={}", e.getMessage());
                }
            }
        }
        return false;
    }

    /**
     * 下载文件 *
     * @param pathname  FTP服务器文件目录 *
     * @param filename  文件名称 *
     * @param localpath 下载后的文件路径 *
     * @return
     */
    public boolean downloadFile(String pathname, String filename, String localpath) {
        ftpClient.enterLocalPassiveMode();
        boolean flag = false;
        OutputStream os = null;
        try {
            logger.info("开始下载文件");
            //切换FTP目录
            ftpClient.changeWorkingDirectory(pathname);
            FTPFile[] ftpFiles = ftpClient.listFiles();
            for (FTPFile file : ftpFiles) {
                if (filename.equalsIgnoreCase(file.getName())) {
                    File localFile = new File(localpath + file.getName());
                    os = new FileOutputStream(localFile);
                    ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
                    flag = ftpClient.retrieveFile(file.getName(), os);
                    if (!flag) {
                        logger.info("下载文件失败");
                    }
                    else {
                        logger.info("下载文件成功");
                    }
                    os.close();
                }
            }
            ftpClient.logout();
        }
        catch (Exception e) {
            logger.error("下载文件失败{}", e.getMessage());
        }
        finally {
            if (ftpClient.isConnected()) {
                try {
                    ftpClient.disconnect();
                }
                catch (IOException e) {
                    logger.error("==IOException=={}", e.getMessage());
                }
            }
            if (null != os) {
                try {
                    os.close();
                }
                catch (IOException e) {
                    logger.error("==IOException=={}", e.getMessage());
                }
            }
        }
        return flag;
    }

    /**
     * 删除文件
     * @param filename 要删除的文件名称 *
     * @return
     */
    public boolean deleteFile(String filename, String pathname) {
        init();
        ftpClient.enterLocalPassiveMode();
        boolean flag = false;
        try {
            ftpClient.changeWorkingDirectory(pathname);
            logger.info("开始删除文件");
            flag = ftpClient.deleteFile(pathname + filename);
            ftpClient.logout();
            logger.info("删除文件成功");
        }
        catch (Exception e) {
            logger.info("删除文件失败");
        }
        finally {
            if (ftpClient.isConnected()) {
                try {
                    ftpClient.disconnect();
                }
                catch (IOException e) {
                    logger.error("==IOException=={}", e.getMessage());
                }
            }
        }
        return flag;
    }


    /**
     * 递归遍历出目录下面所有文件
     * @param pathName 需要遍历的目录，必须以"/"开始和结束
     * @throws IOException
     */
    public void list(String pathName, List<String> arFiles) throws IOException {
        ftpClient.enterLocalPassiveMode();
        if (pathName.startsWith("/") && pathName.endsWith("/")) {
            String directory = pathName;
            //更换目录到当前目录
            this.ftpClient.changeWorkingDirectory(directory);
            FTPFile[] files = this.ftpClient.listFiles();
            for (FTPFile file : files) {
                if (file.isFile()) {
                    arFiles.add(directory + file.getName());
                }
                else if (file.isDirectory()) {
                    list(directory + file.getName() + "/", arFiles);
                }
            }
        }
    }

    /**
     * 递归遍历目录下面指定的文件名
     *
     * @param pathName 需要遍历的目录，必须以"/"开始和结束
     * @param ext      文件的扩展名
     * @throws IOException
     */
    public void list(String pathName, String ext, List<String> arFiles) throws IOException {
        ftpClient.enterLocalPassiveMode();
        if (pathName.startsWith("/") && pathName.endsWith("/")) {
            String directory = pathName;
            //更换目录到当前目录
            this.ftpClient.changeWorkingDirectory(directory);
            FTPFile[] files = this.ftpClient.listFiles();
            for (FTPFile file : files) {
                if (file.isFile()) {
                    if (file.getName().endsWith(ext)) {
                        arFiles.add(file.getName());
                    }
                }
                else if (file.isDirectory()) {
                    list(directory + file.getName() + "/", ext, arFiles);
                }
            }
        }
    }
}