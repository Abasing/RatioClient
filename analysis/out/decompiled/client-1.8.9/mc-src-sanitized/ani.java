import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class ani {
   private static final Map<File, anh> a = Maps.newHashMap();

   public static synchronized anh a(File var0, int var1, int var2) {
      File snowman = new File(snowman, "region");
      File snowmanx = new File(snowman, "r." + (snowman >> 5) + "." + (snowman >> 5) + ".mca");
      anh snowmanxx = a.get(snowmanx);
      if (snowmanxx != null) {
         return snowmanxx;
      } else {
         if (!snowman.exists()) {
            snowman.mkdirs();
         }

         if (a.size() >= 256) {
            a();
         }

         anh snowmanxxx = new anh(snowmanx);
         a.put(snowmanx, snowmanxxx);
         return snowmanxxx;
      }
   }

   public static synchronized void a() {
      for (anh snowman : a.values()) {
         try {
            if (snowman != null) {
               snowman.c();
            }
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

      a.clear();
   }

   public static DataInputStream c(File var0, int var1, int var2) {
      anh snowman = a(snowman, snowman, snowman);
      return snowman.a(snowman & 31, snowman & 31);
   }

   public static DataOutputStream d(File var0, int var1, int var2) {
      anh snowman = a(snowman, snowman, snowman);
      return snowman.b(snowman & 31, snowman & 31);
   }
}
