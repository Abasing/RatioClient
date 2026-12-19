import com.google.common.collect.Lists;
import java.util.List;

public class avu {
   public static String a(String var0, boolean var1) {
      return !snowman && !ave.A().t.n ? a.a(snowman) : snowman;
   }

   public static List<eu> a(eu var0, int var1, avn var2, boolean var3, boolean var4) {
      int snowman = 0;
      eu snowmanx = new fa("");
      List<eu> snowmanxx = Lists.newArrayList();
      List<eu> snowmanxxx = Lists.newArrayList(snowman);

      for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.size(); snowmanxxxx++) {
         eu snowmanxxxxx = snowmanxxx.get(snowmanxxxx);
         String snowmanxxxxxx = snowmanxxxxx.e();
         boolean snowmanxxxxxxx = false;
         if (snowmanxxxxxx.contains("\n")) {
            int snowmanxxxxxxxx = snowmanxxxxxx.indexOf(10);
            String snowmanxxxxxxxxx = snowmanxxxxxx.substring(snowmanxxxxxxxx + 1);
            snowmanxxxxxx = snowmanxxxxxx.substring(0, snowmanxxxxxxxx + 1);
            fa snowmanxxxxxxxxxx = new fa(snowmanxxxxxxxxx);
            snowmanxxxxxxxxxx.a(snowmanxxxxx.b().m());
            snowmanxxx.add(snowmanxxxx + 1, snowmanxxxxxxxxxx);
            snowmanxxxxxxx = true;
         }

         String snowmanxxxxxxxx = a(snowmanxxxxx.b().k() + snowmanxxxxxx, snowman);
         String snowmanxxxxxxxxx = snowmanxxxxxxxx.endsWith("\n") ? snowmanxxxxxxxx.substring(0, snowmanxxxxxxxx.length() - 1) : snowmanxxxxxxxx;
         int snowmanxxxxxxxxxx = snowman.a(snowmanxxxxxxxxx);
         fa snowmanxxxxxxxxxxx = new fa(snowmanxxxxxxxxx);
         snowmanxxxxxxxxxxx.a(snowmanxxxxx.b().m());
         if (snowman + snowmanxxxxxxxxxx > snowman) {
            String snowmanxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxx, snowman - snowman, false);
            String snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.length() < snowmanxxxxxxxx.length() ? snowmanxxxxxxxx.substring(snowmanxxxxxxxxxxxx.length()) : null;
            if (snowmanxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxx.length() > 0) {
               int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.lastIndexOf(" ");
               if (snowmanxxxxxxxxxxxxxx >= 0 && snowman.a(snowmanxxxxxxxx.substring(0, snowmanxxxxxxxxxxxxxx)) > 0) {
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxx.substring(0, snowmanxxxxxxxxxxxxxx);
                  if (snowman) {
                     snowmanxxxxxxxxxxxxxx++;
                  }

                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx.substring(snowmanxxxxxxxxxxxxxx);
               } else if (snowman > 0 && !snowmanxxxxxxxx.contains(" ")) {
                  snowmanxxxxxxxxxxxx = "";
                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx;
               }

               fa snowmanxxxxxxxxxxxxxxx = new fa(snowmanxxxxxxxxxxxxx);
               snowmanxxxxxxxxxxxxxxx.a(snowmanxxxxx.b().m());
               snowmanxxx.add(snowmanxxxx + 1, snowmanxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxxxx);
            snowmanxxxxxxxxxxx = new fa(snowmanxxxxxxxxxxxx);
            snowmanxxxxxxxxxxx.a(snowmanxxxxx.b().m());
            snowmanxxxxxxx = true;
         }

         if (snowman + snowmanxxxxxxxxxx <= snowman) {
            snowman += snowmanxxxxxxxxxx;
            snowmanx.a(snowmanxxxxxxxxxxx);
         } else {
            snowmanxxxxxxx = true;
         }

         if (snowmanxxxxxxx) {
            snowmanxx.add(snowmanx);
            snowman = 0;
            snowmanx = new fa("");
         }
      }

      snowmanxx.add(snowmanx);
      return snowmanxx;
   }
}
