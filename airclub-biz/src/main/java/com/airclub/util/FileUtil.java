package com.airclub.util;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileUtil {

    Logger logger = LoggerFactory.getLogger(FileUtil.class);

    @Autowired
    public Des des;

    @Autowired
    public ZipUtil zipUtil;

    /***
     * 获取文件列表
     * @param strPath
     * @return
     */
    public List<File> getFileList(String strPath) {
        List<File> fileList = new ArrayList();
        File fileDir = new File(strPath);
        if (null != fileDir && fileDir.isDirectory()) {
            File[] files = fileDir.listFiles();

            if (null != files) {
                for (int i = 0; i < files.length; i++) {
                    // 如果是文件夹 继续读取
                    if (files[i].isDirectory()) {
                        getFileList(files[i].getAbsolutePath());
                    }
                    else {
                        String strFileName = files[i].getAbsolutePath();
                        if (null != strFileName && !strFileName.endsWith(".jar") && !strFileName.endsWith(".cmd")
                                && !strFileName.endsWith(".xlsx")) {
                            logger.info("---{}", strFileName);
                            fileList.add(files[i]);
                        }
                    }
                }
            }
            else {
                if (null != fileDir) {
                    String strFileName = fileDir.getAbsolutePath();
                    // 排除jar cmd 和 xlsx （根据需求需要）
                    if (null != strFileName && !strFileName.endsWith(".jar") && !strFileName.endsWith(".cmd")
                            && !strFileName.endsWith(".xlsx")) {
                        logger.info("---{}", strFileName);
                        fileList.add(fileDir);
                    }
                }
            }
        }
        // 定义的全去文件列表的变量
        return fileList;
    }

    public boolean fileIsExist(String filePath) {
        if (filePath == null || filePath.length() == 0) {
            return false;
        }
        File file = new File(filePath);
        return file.exists();
    }

    /**
     * 创建文件
     * @throws IOException
     */
    public static boolean creatTxtFile(String path, String name) throws IOException {
        boolean flag = false;
        String filenameTemp = path + name;
        File filename = new File(filenameTemp);
        if (!filename.exists()) {
            filename.createNewFile();
            flag = true;
        }
        return flag;
    }

    /**
     * 写文件
     *
     * @param contantStr
     *            新内容
     * @throws IOException
     */
    /***
     * 写文件
     * @param file
     * @param contantStr 新内容
     * @return 成功 or 失败
     * @throws IOException
     */
    public boolean writeTxtFile(File file, String contantStr) throws IOException {
        // 先读取原有文件内容，然后进行写入操作
        boolean flag = false;
        String filein = contantStr + "\r\n";
        String temp = "";

        FileInputStream fis = null;
        InputStreamReader isr = null;
        BufferedReader br = null;

        FileOutputStream fos = null;
        PrintWriter pw = null;
        try {
            // 将文件读入输入流
            fis = new FileInputStream(file);
            isr = new InputStreamReader(fis);
            br = new BufferedReader(isr);
            StringBuffer buf = new StringBuffer();
            // 保存该文件原有的内容
            for (;br.readLine() != null;) {
                temp = br.readLine();
                buf = buf.append(temp);
                // System.getProperty("line.separator")
                // 行与行之间的分隔符 相当于“\n”
                buf = buf.append(System.getProperty("line.separator"));
            }
            buf.append(filein);

            fos = new FileOutputStream(file);
            pw = new PrintWriter(fos);
            pw.write(buf.toString().toCharArray());
            pw.flush();
            flag = true;
        }
        catch (IOException e1) {
            // TODO 自动生成 catch 块
            logger.error("==IOException=={}", e1.getMessage());
        }
        finally {
            if (pw != null) {
                pw.close();
            }
            if (fos != null) {
                fos.close();
            }
            if (br != null) {
                br.close();
            }
            if (isr != null) {
                isr.close();
            }
            if (fis != null) {
                fis.close();
            }
        }
        return flag;
    }

    public void zipAndEncrypt(String src, String key, String iv) throws NoSuchPaddingException, InvalidKeyException, IOException, IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeySpecException {
        File fileSource = new File(src);
        byte[] compressedData = zipUtil.compress(fileSource);
        byte[] encData = des.encryptWithoutBase64(compressedData, key, iv);
        File desFile = new File(src.replaceAll("log$", "ezip"));
        FileUtils.writeByteArrayToFile(desFile, encData);
        fileSource.deleteOnExit();
//        FileUtils.touch(new File(desFile.getAbsolutePath() + ".ok"));
    }

    public void encryptAndZip(String src, String key, String iv) throws IOException, NoSuchPaddingException, InvalidKeyException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException, InvalidKeySpecException {
        byte[] encData = des.encryptWithoutBase64(FileUtils.readFileToByteArray(new File(src)), key, iv);
        File encFile = new File(src + ".pad.enc");
        FileUtils.writeByteArrayToFile(encFile, encData);

        String zipPath = encFile.getAbsolutePath() + ".zip";
        File zipFile = new File(zipPath);
        FileUtils.writeByteArrayToFile(zipFile, zipUtil.compress(encFile));
        String unzipDir = new File(src).getParent() + "/unzip";
        zipUtil.decompress(zipPath, unzipDir);
        File unzipFile = new File(unzipDir, encFile.getName());

        byte[] decData = des.decryptWithoutBase64(FileUtils.readFileToByteArray(unzipFile), key, iv);
        FileUtils.writeByteArrayToFile(new File(unzipFile.getAbsolutePath() + ".dec"), decData);
    }

    // 判断文件是否存在
    public void judeFileExists(File file) {
        if (file.exists()) {
            logger.info("file exists");
        }
        else {
            logger.info("file not exists, create it ...");
            try {
                file.createNewFile();
            }
            catch (IOException e) {
                // TODO Auto-generated catch block
                logger.error("==IOException=={}", e.getMessage());
            }
        }
    }

    // 判断文件夹是否存在
    public void judeDirExists(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
//                System.out.println("dir exists");
            } else {
                logger.info("the same name file exists, can not create dir");
            }
        }
        else {
            logger.info("dir not exists, create it ...");
            file.mkdir();
        }
    }
}
