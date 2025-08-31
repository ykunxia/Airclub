package com.airclub.util;

import com.airclub.core.util.ImageCompressUtil;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class ImageCompressUtilTest {

    Logger logger = LoggerFactory.getLogger(com.airclub.core.util.ImageCompressUtil.class);

    @Test
    public void testZipImageFile(){
        String oldImagePath = "D:\\TempFile\\image\\2019-05-01 184707_small.jpg";
        String newImagePath = "D:\\TempFile\\image\\2019-05-01 184707_small2.jpg";
        int newImageWidth = 980;
        int newImageHeight = 1280;
        String newImageSrc = ImageCompressUtil.compressImageFile(new File(oldImagePath), new File(newImagePath), newImageWidth, newImageHeight, 0.7f);

        logger.info("ok:{}", newImageSrc);
    }
}
