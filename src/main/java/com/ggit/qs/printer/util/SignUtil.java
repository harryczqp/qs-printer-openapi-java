package com.ggit.qs.printer.util;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 签名工具类
 * sign = md5(uid+appid+stime+appsecrect+请求Json内容)
 */
public class SignUtil {

    /**
     * 生成签名
     */
    public static String generateSign(String uid, String appId, long stime, String appSecret, String jsonBody) {
        String rawString = uid + appId + stime + appSecret + jsonBody;
        return md5(rawString);
    }

    /**
     * 计算 MD5
     */
    private static String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes("UTF-8"));

            // 将字节数组转换为16进制字符串
            BigInteger no = new BigInteger(1, messageDigest);
            String hashtext = no.toString(16);

            // 补齐前导零，确保32位
            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
            return hashtext;
        } catch (NoSuchAlgorithmException e) {
            // MD5 算法是 Java 核心库保证的，理论上不会发生
            throw new RuntimeException("MD5 算法不可用", e);
        } catch (UnsupportedEncodingException e) {
            // UTF-8 编码也是 Java 核心库保证的
            throw new RuntimeException("UTF-8 编码不支持", e);
        }
    }
}