package com.airclub.util;

import org.icepdf.core.pobjects.Document;
import org.icepdf.core.util.GraphicsRenderingHints;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/12/29 上午9:59
 * Description:
 ***/
public class PDFUtils {

    /****
     * PDF文件转图片，每页PDF生成一张图片
     * @param pdfPath PDF文件绝对路径
     * @param path 生成图片的路径
     * @param fileName 生成的图片名称
     * @param scaleFloat 缩放比例，默认是2.5（放大2.5倍大）
     * @param rotationFloat 旋转角度，默认是0
     * @return 生成的图片路径List
     * @throws Exception
     */
    public static List<String> pdf2Pic(String pdfPath, String path, String fileName, Float scaleFloat, Float rotationFloat) throws Exception {
        Document document = new Document();
        document.setFile(pdfPath);
        //缩放比例
        float scale = (null == scaleFloat ? 2.5f : scaleFloat);
        //旋转角度
        float rotation = (rotationFloat == null ? 0f : rotationFloat);
        List<String> imagePathList = new ArrayList();
        for (int i = 0; i < document.getNumberOfPages(); i++) {
            BufferedImage image = (BufferedImage)
                    document.getPageImage(i, GraphicsRenderingHints.SCREEN, org.icepdf.core.pobjects.Page.BOUNDARY_CROPBOX, rotation, scale);
            RenderedImage rendImage = image;
            try {
                File fileDir = new File(path);
                if (!fileDir.exists()) {
                    fileDir.mkdirs();
                }
                String imgName = fileName + ACDateUtils.getInstance().getCurrentDateFormat(ACDateUtils.PATTERN_TIME_DATE_FORMAT) + ".png";
                File file = new File(path + imgName);
                imagePathList.add(file.getAbsolutePath());
                ImageIO.write(rendImage, "png", file);
            } catch (IOException e) {
                e.printStackTrace();
            }
            image.flush();
        }
        document.dispose();
        return imagePathList;
    }
}
