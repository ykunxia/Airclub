package com.airclub.service.impl;

import com.airclub.service.UpLoadService;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.ftp.FTPSClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.PrintWriter;


@Component
public class UpLoadServiceImpl implements UpLoadService {
    Logger logger = LoggerFactory.getLogger(UpLoadServiceImpl.class);

    @Value("${ftp.ip}")
    String ftpsIP;

    @Value("${ftp.port}")
    Integer ftpsPort;

    @Value("${ftp.username}")
    String ftpsUserName;

    @Value("${ftp.password}")
    String ftpsPassWord;

    /***
     * 辉县农商行认证数据上传
     */
    @Override
    public void ftpsAuthDataUpLoad1(String filePath) {
        ByteArrayOutputStream Log = new ByteArrayOutputStream();
        PrintStream printLog = new PrintStream(Log);
        PrintWriter LogPrinter = new PrintWriter(Log);
        try {
            org.apache.commons.net.ftp.FTPSClient FTPs = new org.apache.commons.net.ftp.FTPSClient(false);
            FTPs.addProtocolCommandListener(new org.apache.commons.net.PrintCommandListener(LogPrinter));
            FTPs.setDefaultTimeout(10000);
            FTPs.connect(ftpsIP, ftpsPort); // ftp://ftpstest.forus.com 100MB, bandwidth limited, no MkDir, supports FTP Active, and FTPS Active & Passive. Please delete files
            FTPs.setSoTimeout(900000); // 15 minutes, a massive file transfer.
            logger.info("==ftps建立连接==");
            FTPs.getReplyCode();
            FTPs.execPBSZ(0); // RFC2228 requires that the PBSZ subcommand be issued prior to the PROT subcommand. However, TLS/SSL handles blocking of data, so '0' is the only value accepted.
            FTPs.execPROT("P"); // P(rivate) data channel, which needs certs if "Active". E and S: '536 Requested PROT level not supported by mechanism.'. C is default, but has clear text data channel - http://www.nabble.com/TLS-for-FTP-td6645485.html
            FTPs.login(ftpsUserName, ftpsPassWord);
            logger.info("==ftps登录成功==");
            //FTPs.changeWorkingDirectory("F:\\IdeaProjects\\dev\\");
            java.io.FileInputStream fileStream = new java.io.FileInputStream(filePath);
            FTPs.setDataTimeout(5000);
            // Active is the default, which very few clients can suppart in SSL (firewalls can't detect "PORT" command, and thus cant open/map local port). Active will also require keys/certs.
            FTPs.enterLocalPassiveMode();
            printLog.println("(call store file...)");
            String fileName = "txt";
            if (filePath.lastIndexOf("\\") > 0 && filePath.length() > 1) {
                fileName = filePath.substring(filePath.lastIndexOf("\\") + 1);
            }
            else if (filePath.lastIndexOf("/") > 0 && filePath.length() > 1) {
                fileName = filePath.substring(filePath.lastIndexOf("/") + 1);
            }
            logger.info("==sfts上传ezip文件名=={}", fileName);
            FTPs.storeFile(fileName, fileStream);
            logger.info("==ftps登录成功==");

            File file = new File(filePath.concat(".ok"));
            file.createNewFile();
            logger.info("==sfts上传ezip.ok文件名=={}", file.getName());
            FTPs.storeFile(file.getName(), new java.io.FileInputStream(file));
            file = null;
            logger.info("==sfts上传完毕==");
            fileStream.close();
            FTPs.disconnect();
            logger.info("FTP COMMAND LOG:{}", Log.toString());
        }
        catch (Exception e) {
            logger.error("==Exception=={}", e.getMessage());
        }
    }

    @Override
    public Boolean ftpsAuthDataUpLoad2(String localFileAbsolutePath, String remoteFilename, String remoteDirectory) {
        try {
            FTPSClient ftpClient = new FTPSClient(false);
            // Connect to host
            ftpClient.connect(ftpsIP, ftpsPort);
            int reply = ftpClient.getReplyCode();
            if (FTPReply.isPositiveCompletion(reply)) {
                // Login
                if (ftpClient.login(ftpsUserName, ftpsPassWord)) {
                    // Set protection buffer size
                    ftpClient.execPBSZ(0);
                    // Set data channel protection to private
                    ftpClient.execPROT("P");
                    // Enter local passive mode
                    ftpClient.enterLocalPassiveMode();
                    ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
                    String[] remoteDirectoryArr = remoteDirectory.split("/");
                    for (String str : remoteDirectoryArr) {
                        ftpClient.makeDirectory(str);
                        ftpClient.changeWorkingDirectory(str);
                    }
                    // Store file on host
                    InputStream is = new FileInputStream(localFileAbsolutePath);
                    String remoteFilenameTmp = remoteFilename.concat(".tmp");
                    if (ftpClient.storeFile(remoteFilenameTmp, is)) {
                        ftpClient.rename(remoteFilenameTmp, remoteFilename);
                        //Ok
                        is = new ByteArrayInputStream(("1").getBytes());
                        remoteFilename = remoteFilename.concat(".ok");
                        remoteFilenameTmp = remoteFilename.concat(".tmp");
                        logger.info("ok:{}", remoteFilename);
                        ftpClient.storeFile(remoteFilenameTmp, is);
                        ftpClient.rename(remoteFilenameTmp, remoteFilename);
                        is.close();
                        //上传成功后删除源文件
                        File deleteFile = new File(localFileAbsolutePath);
                        deleteFile.deleteOnExit();
                    }
                    else {
                        logger.error("Could not store file");
                        return false;
                    }
                    // Logout
                    ftpClient.logout();
                }
                else {
                    logger.error("FTP login failed");
                    return false;
                }
                // Disconnect
                ftpClient.disconnect();
            }
            else {
                logger.error("FTP connect to host failed");
                return false;
            }
        }
        catch (IOException ioe) {
            logger.error("FTP client received network error:{}", ioe.getMessage());
            return false;
        }
        return true;
    }

    @Override
    public Boolean ftpsRemoteFileReName(String remoteFilename, String newFileName, String remoteDirectory) {
        boolean bl = false;
        try {
            FTPSClient ftpClient = new FTPSClient(false);
            // Connect to host
            ftpClient.connect(ftpsIP, ftpsPort);
            int reply = ftpClient.getReplyCode();
            if (FTPReply.isPositiveCompletion(reply)) {
                // Login
                if (ftpClient.login(ftpsUserName, ftpsPassWord)) {
                    // Set protection buffer size
                    ftpClient.execPBSZ(0);
                    // Set data channel protection to private
                    ftpClient.execPROT("P");
                    // Enter local passive mode
                    ftpClient.enterLocalPassiveMode();
                    String[] remoteDirectoryArr = remoteDirectory.split("/");
                    for (String str : remoteDirectoryArr) {
                        ftpClient.changeWorkingDirectory(str);
                    }
                    bl = ftpClient.rename(remoteFilename, newFileName);
                    // Logout
                    ftpClient.logout();
                }
                else {
                    logger.error("FTP login failed");
                }
                // Disconnect
                ftpClient.disconnect();
            }
            else {
                logger.error("FTP connect to host failed");
            }
        }
        catch (IOException ioe) {
            logger.error("FTP client received network error:{}", ioe.getMessage());
        }
        return bl;
    }
}
