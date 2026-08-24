package aoc.common;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public enum MD5 {
  SINGLETON;
  private final MessageDigest md5;

  MD5() {
    try {
      md5 = MessageDigest.getInstance("MD5");
    } catch (NoSuchAlgorithmException e) {
      throw new RuntimeException(e);
    }
  }

  byte[] hash(byte[] message) {
    md5.reset();
    md5.update(message);
    return md5.digest();
  }

  public static byte[] computeHash(String message) {
    return computeHash(message.getBytes());
  }

  public static byte[] computeHash(byte[] message) {
    return SINGLETON.hash(message);
  }

  private static final byte[] CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

  public static byte[] hashToChars(byte[] hash) {
    byte[] result = new byte[32];
    for (int i = 0; i < hash.length; i++) {
      result[i * 2] = CHARS[(hash[i] >> 4) & 0xf];
      result[i * 2 + 1] = CHARS[hash[i] & 0xf];
    }
    return result;
  }
}
