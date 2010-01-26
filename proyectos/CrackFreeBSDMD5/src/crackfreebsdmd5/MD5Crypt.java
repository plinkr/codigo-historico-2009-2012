package crackfreebsdmd5;

public class MD5Crypt {
  public static String md5_crypt(String key, String salt) {
    return MD5CryptJNI.md5_crypt(key, salt);
  }

}
