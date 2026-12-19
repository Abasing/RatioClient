import com.google.common.collect.Lists;
import java.util.List;

public class avu {
   public static String a(String var0, boolean var1) {
      return !☃ && !ave.A().t.n ? a.a(☃) : ☃;
   }

   public static List<eu> a(eu var0, int var1, avn var2, boolean var3, boolean var4) {
      int ☃ = 0;
      eu ☃x = new fa("");
      List<eu> ☃xx = Lists.newArrayList();
      List<eu> ☃xxx = Lists.newArrayList(☃);

      for (int ☃xxxx = 0; ☃xxxx < ☃xxx.size(); ☃xxxx++) {
         eu ☃xxxxx = ☃xxx.get(☃xxxx);
         String ☃xxxxxx = ☃xxxxx.e();
         boolean ☃xxxxxxx = false;
         if (☃xxxxxx.contains("\n")) {
            int ☃xxxxxxxx = ☃xxxxxx.indexOf(10);
            String ☃xxxxxxxxx = ☃xxxxxx.substring(☃xxxxxxxx + 1);
            ☃xxxxxx = ☃xxxxxx.substring(0, ☃xxxxxxxx + 1);
            fa ☃xxxxxxxxxx = new fa(☃xxxxxxxxx);
            ☃xxxxxxxxxx.a(☃xxxxx.b().m());
            ☃xxx.add(☃xxxx + 1, ☃xxxxxxxxxx);
            ☃xxxxxxx = true;
         }

         String ☃xxxxxxxx = a(☃xxxxx.b().k() + ☃xxxxxx, ☃);
         String ☃xxxxxxxxx = ☃xxxxxxxx.endsWith("\n") ? ☃xxxxxxxx.substring(0, ☃xxxxxxxx.length() - 1) : ☃xxxxxxxx;
         int ☃xxxxxxxxxx = ☃.a(☃xxxxxxxxx);
         fa ☃xxxxxxxxxxx = new fa(☃xxxxxxxxx);
         ☃xxxxxxxxxxx.a(☃xxxxx.b().m());
         if (☃ + ☃xxxxxxxxxx > ☃) {
            String ☃xxxxxxxxxxxx = ☃.a(☃xxxxxxxx, ☃ - ☃, false);
            String ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.length() < ☃xxxxxxxx.length() ? ☃xxxxxxxx.substring(☃xxxxxxxxxxxx.length()) : null;
            if (☃xxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxx.length() > 0) {
               int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.lastIndexOf(" ");
               if (☃xxxxxxxxxxxxxx >= 0 && ☃.a(☃xxxxxxxx.substring(0, ☃xxxxxxxxxxxxxx)) > 0) {
                  ☃xxxxxxxxxxxx = ☃xxxxxxxx.substring(0, ☃xxxxxxxxxxxxxx);
                  if (☃) {
                     ☃xxxxxxxxxxxxxx++;
                  }

                  ☃xxxxxxxxxxxxx = ☃xxxxxxxx.substring(☃xxxxxxxxxxxxxx);
               } else if (☃ > 0 && !☃xxxxxxxx.contains(" ")) {
                  ☃xxxxxxxxxxxx = "";
                  ☃xxxxxxxxxxxxx = ☃xxxxxxxx;
               }

               fa ☃xxxxxxxxxxxxxxx = new fa(☃xxxxxxxxxxxxx);
               ☃xxxxxxxxxxxxxxx.a(☃xxxxx.b().m());
               ☃xxx.add(☃xxxx + 1, ☃xxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxx = ☃.a(☃xxxxxxxxxxxx);
            ☃xxxxxxxxxxx = new fa(☃xxxxxxxxxxxx);
            ☃xxxxxxxxxxx.a(☃xxxxx.b().m());
            ☃xxxxxxx = true;
         }

         if (☃ + ☃xxxxxxxxxx <= ☃) {
            ☃ += ☃xxxxxxxxxx;
            ☃x.a(☃xxxxxxxxxxx);
         } else {
            ☃xxxxxxx = true;
         }

         if (☃xxxxxxx) {
            ☃xx.add(☃x);
            ☃ = 0;
            ☃x = new fa("");
         }
      }

      ☃xx.add(☃x);
      return ☃xx;
   }
}
