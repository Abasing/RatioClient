import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class ani {
   private static final Map<File, anh> a = Maps.newHashMap();

   public static synchronized anh a(File var0, int var1, int var2) {
      File ☃ = new File(☃, "region");
      File ☃x = new File(☃, "r." + (☃ >> 5) + "." + (☃ >> 5) + ".mca");
      anh ☃xx = a.get(☃x);
      if (☃xx != null) {
         return ☃xx;
      } else {
         if (!☃.exists()) {
            ☃.mkdirs();
         }

         if (a.size() >= 256) {
            a();
         }

         anh ☃xxx = new anh(☃x);
         a.put(☃x, ☃xxx);
         return ☃xxx;
      }
   }

   public static synchronized void a() {
      for (anh ☃ : a.values()) {
         try {
            if (☃ != null) {
               ☃.c();
            }
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

      a.clear();
   }

   public static DataInputStream c(File var0, int var1, int var2) {
      anh ☃ = a(☃, ☃, ☃);
      return ☃.a(☃ & 31, ☃ & 31);
   }

   public static DataOutputStream d(File var0, int var1, int var2) {
      anh ☃ = a(☃, ☃, ☃);
      return ☃.b(☃ & 31, ☃ & 31);
   }
}
