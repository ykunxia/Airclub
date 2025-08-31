package com.airclub.util;

import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Java2DFrameConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/6/24 下午7:12
 * Description:
 ***/
public class VideoUtils {
    static Logger logger = LoggerFactory.getLogger(VideoUtils.class);

    /****
     * 从视频中随机截取一张图片保存
     * @param videoAbsolutePath 视频绝对地址
     * @param videoScreenshotSavePath 截取得到的视频图片保存的绝对地址
     * @return
     */
    public static boolean videoScreenshots(String videoAbsolutePath, String videoScreenshotSavePath) {
        // 是否成功
        boolean returnBl = false;
        try {
            // 从视频中截取一张图片
            FFmpegFrameGrabber fmpegFrameGrabber = new FFmpegFrameGrabber(videoAbsolutePath);
            fmpegFrameGrabber.start();
            //获取影片的总时长，单位秒
            long totalSeconds = fmpegFrameGrabber.getLengthInTime() / (1000 * 1000L);
            long captureTimeSecond = nextLong(totalSeconds);
            //期望截取的图片所在的时间，单位秒
            fmpegFrameGrabber.setVideoTimestamp(captureTimeSecond * 1000 * 1000L);
            BufferedImage grabbedImage = new Java2DFrameConverter().convert(fmpegFrameGrabber.grabImage());
            ImageIO.write(grabbedImage, "png", new File(videoScreenshotSavePath));
            fmpegFrameGrabber.stop();
            returnBl = true;
        }
        catch (IOException ioException) {
            logger.error("====IOException=====", ioException);
        }
        return returnBl;
    }

    /***
     *
     * @param maxLong
     * @return
     */
    private static long nextLong(long maxLong) {
        // error checking and 2^x checking removed for simplicity.
        Random rng = new Random();
        long bits;
        long val;
        do {
            bits = (rng.nextLong() << 1) >>> 1;
            val = bits % maxLong;
        } while (bits - val + (maxLong - 1) < 0L);
        return val;
    }
}
