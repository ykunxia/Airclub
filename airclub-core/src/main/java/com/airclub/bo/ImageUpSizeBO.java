package com.airclub.bo;

import java.io.Serializable;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/11/27 上午11:14
 * Description: 图片尺寸
 ***/
public class ImageUpSizeBO implements Serializable {
    private int maxWidth;
    private int maxHeight;

    public int getMaxWidth() {
        return maxWidth;
    }

    public void setMaxWidth(int maxWidth) {
        this.maxWidth = maxWidth;
    }

    public int getMaxHeight() {
        return maxHeight;
    }

    public void setMaxHeight(int maxHeight) {
        this.maxHeight = maxHeight;
    }
}
