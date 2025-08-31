package com.airclub.util;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

@Component
public class ZipUtil {
    Logger logger = LoggerFactory.getLogger(ZipUtil.class);
    private static final int BUFSIZE = 1024;

    public void compress(String srcFilePath, String destFilePath) throws IOException {
        File src = new File(srcFilePath);
        if (!src.exists()) {
            logger.error("{}不存在", srcFilePath);
        }
        File zipFile = new File(destFilePath);
        FileOutputStream fos = new FileOutputStream(zipFile);
        CheckedOutputStream cos = new CheckedOutputStream(fos, new CRC32());
        ZipOutputStream zos = new ZipOutputStream(cos);
        String baseDir = "";
        compressbyType(src, zos, baseDir);
        zos.close();
    }

//    public static void compress(File destFile, File... srcFile) throws IOException {
//        try {
//            FileOutputStream fos = new FileOutputStream(destFile);
//            CheckedOutputStream cos = new CheckedOutputStream(fos, new CRC32());
//            ZipOutputStream zos = new ZipOutputStream(cos);
//            String baseDir = "";
//            for (File src : srcFile) {
//                if (!src.exists()) {
//                    throw new RuntimeException(src.getAbsolutePath() + "不存在");
//                }
//                compressbyType(src, zos, baseDir);
//            }
//            zos.close();
//        } catch (Exception e) {
//            throw e;
//        }
//    }

    public byte[] compress(File... srcFile) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        CheckedOutputStream cos = new CheckedOutputStream(bos, new CRC32());
        ZipOutputStream zos = new ZipOutputStream(cos);
        String baseDir = "";
        for (File src : srcFile) {
            if (!src.exists()) {
                logger.error("{}不存在", src.getAbsolutePath());
            }
            compressbyType(src, zos, baseDir);
        }
        zos.close();
        return bos.toByteArray();
    }

    private void compressbyType(File src, ZipOutputStream zos, String baseDir) throws IOException {
        if (!src.exists()) {
            return;
        }
        if (src.isFile()) {
            compressFile(src, zos, baseDir);
        }
        else if (src.isDirectory()) {
            compressDir(src, zos, baseDir);
        }
    }

    /**
     * 压缩文件
     */
    private void compressFile(File file, ZipOutputStream zos, String baseDir) throws IOException {
        if (!file.exists()) {
            return;
        }
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
        ZipEntry entry = new ZipEntry(baseDir + file.getName());
        zos.putNextEntry(entry);
        int count;
        byte[] buf = new byte[BUFSIZE];
        while ((count = bis.read(buf)) != -1) {
            zos.write(buf, 0, count);
        }
        bis.close();
    }

    /**
     * 压缩文件夹
     */
    private void compressDir(File dir, ZipOutputStream zos, String baseDir) throws IOException {
        if (!dir.exists())
            return;
        File[] files = dir.listFiles();
        if (files.length == 0){
            zos.putNextEntry(new ZipEntry(baseDir + dir.getName() + File.separator));
        }
        for (File file : files) {
            compressbyType(file, zos, baseDir + dir.getName() + File.separator);
        }
    }

    public void decompress(String srcPath, String dest) throws IOException {
        File file = new File(srcPath);
        if (!file.exists()) {
            logger.error("{}所指文件不存在",srcPath);
        }
        ZipFile zf = new ZipFile(file);
        Enumeration entries = zf.entries();
        ZipEntry entry;
        while (entries.hasMoreElements()) {
            entry = (ZipEntry) entries.nextElement();
            if (entry.isDirectory()) {
                String dirPath = dest + File.separator + entry.getName();
                File dir = new File(dirPath);
                dir.mkdirs();
            }
            else {
                // 表示文件
                File f = new File(dest + File.separator + entry.getName());
                if (!f.exists()) {
                    File parentDir = f.getParentFile();
                    parentDir.mkdirs();
                }
                f.createNewFile();
                // 将压缩文件内容写入到这个文件中
                InputStream is = zf.getInputStream(entry);
                FileOutputStream fos = new FileOutputStream(f);
                int count;
                byte[] buf = new byte[8192];
                while ((count = is.read(buf)) != -1) {
                    fos.write(buf, 0, count);
                }
                is.close();
                fos.close();
            }
        }
    }
}
