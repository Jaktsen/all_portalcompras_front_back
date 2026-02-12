package com.claro.util;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

public class AES128 {

  public static String encryptAES128(String strToEncrypt, String secretKey,
      String salt) throws NoSuchAlgorithmException, InvalidKeySpecException,
      NoSuchPaddingException, InvalidKeyException,
      InvalidAlgorithmParameterException, IllegalBlockSizeException,
      BadPaddingException, UnsupportedEncodingException {

    byte[] iv = new byte[16];
    IvParameterSpec ivspec = new IvParameterSpec(iv);

    SecretKeyFactory factory = SecretKeyFactory
        .getInstance("PBKDF2WithHmacSHA1");
    KeySpec spec = new PBEKeySpec(secretKey.toCharArray(), salt.getBytes(),
        1000, 128);
    SecretKey tmp = factory.generateSecret(spec);
    SecretKeySpec secretKeySpec = new SecretKeySpec(tmp.getEncoded(), "AES");
    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
    cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, ivspec);
    return new String(Base64.encodeBase64(cipher.doFinal(strToEncrypt
        .getBytes("UTF-8"))));
  }

  public static String decryptAES128(String strToDecrypt, String secretKey,
      String salt) throws NoSuchAlgorithmException, InvalidKeySpecException,
      NoSuchPaddingException, InvalidKeyException,
      InvalidAlgorithmParameterException, IllegalBlockSizeException,
      BadPaddingException, UnsupportedEncodingException {

    byte[] iv = new byte[16];
    IvParameterSpec ivspec = new IvParameterSpec(iv);
    SecretKeyFactory factory = SecretKeyFactory
        .getInstance("PBKDF2WithHmacSHA1");
    KeySpec spec = new PBEKeySpec(secretKey.toCharArray(), salt.getBytes(),
        1000, 128);
    SecretKey tmp = factory.generateSecret(spec);
    SecretKeySpec secretKeySpec = new SecretKeySpec(tmp.getEncoded(), "AES");

    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
    cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, ivspec);
    return new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt)),
        "ISO_8859_1");

  }

}