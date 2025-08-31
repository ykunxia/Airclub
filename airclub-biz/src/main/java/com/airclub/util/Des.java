package com.airclub.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;

@Component
public class Des {
    private Logger logger = LogManager.getLogger(Des.class);
    private static final String _DES = "DES";
    private static final String encoding = "utf-8";
    //private final static String mode = "DES/CBC/PKCS5Padding";
    private static final String mode = "DES/CBC/NoPadding";
    private static final String END_FLAG = "ABCD";
    private static final char NUL = '\0';

    public byte[] encryptWithoutBase64(byte[] data, String key, String iv) throws UnsupportedEncodingException, NoSuchPaddingException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException, InvalidKeySpecException {
        if (data == null) {
            return null;
        }
        byte[] bytes = padExtraInfo(data);
        return encrypt(bytes, key.getBytes(encoding), iv.getBytes(encoding));
    }

    public byte[] decryptWithoutBase64(byte[] data, String key, String iv) throws UnsupportedEncodingException, NoSuchPaddingException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException, InvalidKeySpecException {
        if (data == null) {
            return null;
        }
        byte[] decryptBytes = decrypt(data, key.getBytes(encoding), iv.getBytes(encoding));
        return trimExtraInfo(decryptBytes);
    }

    public byte[] padExtraInfo(byte[] data) throws UnsupportedEncodingException {
        byte[] originalBytes = data;
        int len = originalBytes.length;
        int zeroNum = (8 - (len + 8) % 8) % 8;
        byte[] extraInfo = new byte[8 + zeroNum];
        System.arraycopy(int2bytes(len), 0, extraInfo, 0, 4);
        System.arraycopy(END_FLAG.getBytes(encoding), 0, extraInfo, 4, 4);

        byte[] dataBytes = new byte[len + extraInfo.length];
        System.arraycopy(originalBytes, 0, dataBytes, 0, len);
        System.arraycopy(extraInfo, 0, dataBytes, len, extraInfo.length);
        return dataBytes;
    }

    public byte[] int2bytes(int v) {
        byte[] bs = new byte[4];
        bs[0] = (byte) ((v >>> 24) & 0xFF);
        bs[1] = (byte) ((v >>> 16) & 0xFF);
        bs[2] = (byte) ((v >>> 8) & 0xFF);
        bs[3] = (byte) ((v >>> 0) & 0xFF);
        return bs;
    }

    private byte[] trimExtraInfo(byte[] data) {
        if (data.length % 8 != 0) {
            logger.error("Data length is not multiples of 8, the length is : {}", data.length);
        }
        int validLenth = data.length;
        for (int i = data.length - 1; i >= 0; i--) {
            if (data[i] == NUL) {
                validLenth--;
            }
            else {
                break;
            }
        }
        //数据长度加ABCD
        validLenth -= 8;
        String endFlag = new String(data, validLenth + 4, 4);
        if (!END_FLAG.equals(endFlag)) {
            logger.error("Expected end flag is ABCD, actual is: {}", endFlag);
        }

        int dataLen = 0;
        for (int i = 0; i < 4; i++) {
            dataLen |= (data[i + validLenth] & 0xFF) << ((3 - i) * 8);
        }
        if (dataLen != validLenth) {
            logger.error("Data length write in the end is {}, but actually data length is {}", dataLen, validLenth);
        }
        return Arrays.copyOf(data, validLenth);
    }

    /**
     * Description 根据键值进行加密
     * @param data
     * @param key  加密键byte数组
     * @return
     * @throws Exception
     */
    public byte[] encrypt(byte[] data, byte[] key, byte[] iv) throws InvalidKeyException, NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidAlgorithmParameterException, BadPaddingException, IllegalBlockSizeException {
        // 从原始密钥数据创建DESKeySpec对象
        DESKeySpec dks = new DESKeySpec(key);
        // 创建一个密钥工厂，然后用它把DESKeySpec转换成SecretKey对象
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance(_DES);
        SecretKey securekey = keyFactory.generateSecret(dks);
        // Cipher对象实际完成加密操作
        Cipher cipher = Cipher.getInstance(mode);
        IvParameterSpec ivs = new IvParameterSpec(iv);
        // 用密钥初始化Cipher对象
        cipher.init(Cipher.ENCRYPT_MODE, securekey, ivs);
        return cipher.doFinal(data);
    }
     
     
    /**
     * Description 根据键值进行解密
     * @param data
     * @param key  加密键byte数组
     * @return
     * @throws Exception
     */
    public byte[] decrypt(byte[] data, byte[] key, byte[] iv) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, BadPaddingException, IllegalBlockSizeException {
        // 从原始密钥数据创建DESKeySpec对象
        DESKeySpec dks = new DESKeySpec(key);
        // 创建一个密钥工厂，然后用它把DESKeySpec转换成SecretKey对象
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance(_DES);
        SecretKey securekey = keyFactory.generateSecret(dks);
        // Cipher对象实际完成解密操作//
        Cipher cipher = Cipher.getInstance(mode);
        IvParameterSpec ivs = new IvParameterSpec(iv);
        // 用密钥初始化Cipher对象
        cipher.init(Cipher.DECRYPT_MODE, securekey, ivs);
        return cipher.doFinal(data);
    }
}
