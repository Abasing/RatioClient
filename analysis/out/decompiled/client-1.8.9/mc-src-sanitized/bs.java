import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bs extends i {
   private static final Logger a = LogManager.getLogger();

   @Override
   public String c() {
      return "title";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.title.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 2) {
         throw new cf("commands.title.usage");
      } else {
         if (snowman.length < 3) {
            if ("title".equals(snowman[1]) || "subtitle".equals(snowman[1])) {
               throw new cf("commands.title.usage.title");
            }

            if ("times".equals(snowman[1])) {
               throw new cf("commands.title.usage.times");
            }
         }

         lf snowman = a(snowman, snowman[0]);
         hv.a snowmanx = hv.a.a(snowman[1]);
         if (snowmanx != hv.a.d && snowmanx != hv.a.e) {
            if (snowmanx == hv.a.c) {
               if (snowman.length != 5) {
                  throw new cf("commands.title.usage");
               } else {
                  int snowmanxx = a(snowman[2]);
                  int snowmanxxx = a(snowman[3]);
                  int snowmanxxxx = a(snowman[4]);
                  hv snowmanxxxxx = new hv(snowmanxx, snowmanxxx, snowmanxxxx);
                  snowman.a.a(snowmanxxxxx);
                  a(snowman, this, "commands.title.success", new Object[0]);
               }
            } else if (snowman.length < 3) {
               throw new cf("commands.title.usage");
            } else {
               String snowmanxx = a(snowman, 2);

               eu snowmanxxx;
               try {
                  snowmanxxx = eu.a.a(snowmanxx);
               } catch (JsonParseException var9) {
                  Throwable snowmanxxxx = ExceptionUtils.getRootCause(var9);
                  throw new cc("commands.tellraw.jsonException", snowmanxxxx == null ? "" : snowmanxxxx.getMessage());
               }

               hv snowmanxxxx = new hv(snowmanx, ev.a(snowman, snowmanxxx, snowman));
               snowman.a.a(snowmanxxxx);
               a(snowman, this, "commands.title.success", new Object[0]);
            }
         } else if (snowman.length != 2) {
            throw new cf("commands.title.usage");
         } else {
            hv snowmanxx = new hv(snowmanx, null);
            snowman.a.a(snowmanxx);
            a(snowman, this, "commands.title.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, MinecraftServer.N().K());
      } else {
         return snowman.length == 2 ? a(snowman, hv.a.a()) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
