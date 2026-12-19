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
      if (☃.length < 2) {
         throw new cf("commands.title.usage");
      } else {
         if (☃.length < 3) {
            if ("title".equals(☃[1]) || "subtitle".equals(☃[1])) {
               throw new cf("commands.title.usage.title");
            }

            if ("times".equals(☃[1])) {
               throw new cf("commands.title.usage.times");
            }
         }

         lf ☃ = a(☃, ☃[0]);
         hv.a ☃x = hv.a.a(☃[1]);
         if (☃x != hv.a.d && ☃x != hv.a.e) {
            if (☃x == hv.a.c) {
               if (☃.length != 5) {
                  throw new cf("commands.title.usage");
               } else {
                  int ☃xx = a(☃[2]);
                  int ☃xxx = a(☃[3]);
                  int ☃xxxx = a(☃[4]);
                  hv ☃xxxxx = new hv(☃xx, ☃xxx, ☃xxxx);
                  ☃.a.a(☃xxxxx);
                  a(☃, this, "commands.title.success", new Object[0]);
               }
            } else if (☃.length < 3) {
               throw new cf("commands.title.usage");
            } else {
               String ☃xx = a(☃, 2);

               eu ☃xxx;
               try {
                  ☃xxx = eu.a.a(☃xx);
               } catch (JsonParseException var9) {
                  Throwable ☃xxxx = ExceptionUtils.getRootCause(var9);
                  throw new cc("commands.tellraw.jsonException", ☃xxxx == null ? "" : ☃xxxx.getMessage());
               }

               hv ☃xxxx = new hv(☃x, ev.a(☃, ☃xxx, ☃));
               ☃.a.a(☃xxxx);
               a(☃, this, "commands.title.success", new Object[0]);
            }
         } else if (☃.length != 2) {
            throw new cf("commands.title.usage");
         } else {
            hv ☃xx = new hv(☃x, null);
            ☃.a.a(☃xx);
            a(☃, this, "commands.title.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, MinecraftServer.N().K());
      } else {
         return ☃.length == 2 ? a(☃, hv.a.a()) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
