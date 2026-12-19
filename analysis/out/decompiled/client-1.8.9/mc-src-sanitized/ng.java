import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ng {
   private static final Logger a = LogManager.getLogger();

   public static SecretKey a() {
      try {
         KeyGenerator snowman = KeyGenerator.getInstance("AES");
         snowman.init(128);
         return snowman.generateKey();
      } catch (NoSuchAlgorithmException var1) {
         throw new Error(var1);
      }
   }

   public static KeyPair b() {
      try {
         KeyPairGenerator snowman = KeyPairGenerator.getInstance("RSA");
         snowman.initialize(1024);
         return snowman.generateKeyPair();
      } catch (NoSuchAlgorithmException var1) {
         var1.printStackTrace();
         a.error("Key pair generation failed!");
         return null;
      }
   }

   public static byte[] a(String var0, PublicKey var1, SecretKey var2) {
      try {
         return a("SHA-1", snowman.getBytes("ISO_8859_1"), snowman.getEncoded(), snowman.getEncoded());
      } catch (UnsupportedEncodingException var4) {
         var4.printStackTrace();
         return null;
      }
   }

   private static byte[] a(String var0, byte[]... var1) {
      try {
         MessageDigest snowman = MessageDigest.getInstance(snowman);

         for (byte[] snowmanx : snowman) {
            snowman.update(snowmanx);
         }

         return snowman.digest();
      } catch (NoSuchAlgorithmException var7) {
         var7.printStackTrace();
         return null;
      }
   }

   public static PublicKey a(byte[] var0) {
      try {
         EncodedKeySpec snowman = new X509EncodedKeySpec(snowman);
         KeyFactory snowmanx = KeyFactory.getInstance("RSA");
         return snowmanx.generatePublic(snowman);
      } catch (NoSuchAlgorithmException var3) {
      } catch (InvalidKeySpecException var4) {
      }

      a.error("Public key reconstitute failed!");
      return null;
   }

   public static SecretKey a(PrivateKey var0, byte[] var1) {
      return new SecretKeySpec(b(snowman, snowman), "AES");
   }

   public static byte[] a(Key var0, byte[] var1) {
      return a(1, snowman, snowman);
   }

   public static byte[] b(Key var0, byte[] var1) {
      return a(2, snowman, snowman);
   }

   private static byte[] a(int var0, Key var1, byte[] var2) {
      try {
         return a(snowman, snowman.getAlgorithm(), snowman).doFinal(snowman);
      } catch (IllegalBlockSizeException var4) {
         var4.printStackTrace();
      } catch (BadPaddingException var5) {
         var5.printStackTrace();
      }

      a.error("Cipher data failed!");
      return null;
   }

   private static Cipher a(int var0, String var1, Key var2) {
      try {
         Cipher snowman = Cipher.getInstance(snowman);
         snowman.init(snowman, snowman);
         return snowman;
      } catch (InvalidKeyException var4) {
         var4.printStackTrace();
      } catch (NoSuchAlgorithmException var5) {
         var5.printStackTrace();
      } catch (NoSuchPaddingException var6) {
         var6.printStackTrace();
      }

      a.error("Cipher creation failed!");
      return null;
   }

   public static Cipher a(int var0, Key var1) {
      try {
         Cipher snowman = Cipher.getInstance("AES/CFB8/NoPadding");
         snowman.init(snowman, snowman, new IvParameterSpec(snowman.getEncoded()));
         return snowman;
      } catch (GeneralSecurityException var3) {
         throw new RuntimeException(var3);
      }
   }
}
