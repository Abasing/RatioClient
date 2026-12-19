import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mv extends nb {
   private static final Logger b = LogManager.getLogger();
   private final MinecraftServer c;
   private final File d;
   private final Set<mw> e = Sets.newHashSet();
   private int f = -300;
   private boolean g = false;

   public mv(MinecraftServer var1, File var2) {
      this.c = snowman;
      this.d = snowman;
   }

   public void a() {
      if (this.d.isFile()) {
         try {
            this.a.clear();
            this.a.putAll(this.a(FileUtils.readFileToString(this.d)));
         } catch (IOException var2) {
            b.error("Couldn't read statistics file " + this.d, var2);
         } catch (JsonParseException var3) {
            b.error("Couldn't parse statistics file " + this.d, var3);
         }
      }
   }

   public void b() {
      try {
         FileUtils.writeStringToFile(this.d, a(this.a));
      } catch (IOException var2) {
         b.error("Couldn't save stats", var2);
      }
   }

   @Override
   public void a(wn var1, mw var2, int var3) {
      int snowman = snowman.d() ? this.a(snowman) : 0;
      super.a(snowman, snowman, snowman);
      this.e.add(snowman);
      if (snowman.d() && snowman == 0 && snowman > 0) {
         this.g = true;
         if (this.c.aB()) {
            this.c.ap().a(new fb("chat.type.achievement", snowman.f_(), snowman.j()));
         }
      }

      if (snowman.d() && snowman > 0 && snowman == 0) {
         this.g = true;
         if (this.c.aB()) {
            this.c.ap().a(new fb("chat.type.achievement.taken", snowman.f_(), snowman.j()));
         }
      }
   }

   public Set<mw> c() {
      Set<mw> snowman = Sets.newHashSet(this.e);
      this.e.clear();
      this.g = false;
      return snowman;
   }

   public Map<mw, my> a(String var1) {
      JsonElement snowman = new JsonParser().parse(snowman);
      if (!snowman.isJsonObject()) {
         return Maps.newHashMap();
      } else {
         JsonObject snowmanx = snowman.getAsJsonObject();
         Map<mw, my> snowmanxx = Maps.newHashMap();

         for (Entry<String, JsonElement> snowmanxxx : snowmanx.entrySet()) {
            mw snowmanxxxx = na.a(snowmanxxx.getKey());
            if (snowmanxxxx != null) {
               my snowmanxxxxx = new my();
               if (snowmanxxx.getValue().isJsonPrimitive() && snowmanxxx.getValue().getAsJsonPrimitive().isNumber()) {
                  snowmanxxxxx.a(snowmanxxx.getValue().getAsInt());
               } else if (snowmanxxx.getValue().isJsonObject()) {
                  JsonObject snowmanxxxxxx = snowmanxxx.getValue().getAsJsonObject();
                  if (snowmanxxxxxx.has("value") && snowmanxxxxxx.get("value").isJsonPrimitive() && snowmanxxxxxx.get("value").getAsJsonPrimitive().isNumber()) {
                     snowmanxxxxx.a(snowmanxxxxxx.getAsJsonPrimitive("value").getAsInt());
                  }

                  if (snowmanxxxxxx.has("progress") && snowmanxxxx.l() != null) {
                     try {
                        Constructor<? extends mz> snowmanxxxxxxx = snowmanxxxx.l().getConstructor();
                        mz snowmanxxxxxxxx = snowmanxxxxxxx.newInstance();
                        snowmanxxxxxxxx.a(snowmanxxxxxx.get("progress"));
                        snowmanxxxxx.a(snowmanxxxxxxxx);
                     } catch (Throwable var12) {
                        b.warn("Invalid statistic progress in " + this.d, var12);
                     }
                  }
               }

               snowmanxx.put(snowmanxxxx, snowmanxxxxx);
            } else {
               b.warn("Invalid statistic in " + this.d + ": Don't know what " + snowmanxxx.getKey() + " is");
            }
         }

         return snowmanxx;
      }
   }

   public static String a(Map<mw, my> var0) {
      JsonObject snowman = new JsonObject();

      for (Entry<mw, my> snowmanx : snowman.entrySet()) {
         if (snowmanx.getValue().b() != null) {
            JsonObject snowmanxx = new JsonObject();
            snowmanxx.addProperty("value", snowmanx.getValue().a());

            try {
               snowmanxx.add("progress", snowmanx.getValue().<mz>b().a());
            } catch (Throwable var6) {
               b.warn("Couldn't save statistic " + snowmanx.getKey().e() + ": error serializing progress", var6);
            }

            snowman.add(snowmanx.getKey().e, snowmanxx);
         } else {
            snowman.addProperty(snowmanx.getKey().e, snowmanx.getValue().a());
         }
      }

      return snowman.toString();
   }

   public void d() {
      for (mw snowman : this.a.keySet()) {
         this.e.add(snowman);
      }
   }

   public void a(lf var1) {
      int snowman = this.c.at();
      Map<mw, Integer> snowmanx = Maps.newHashMap();
      if (this.g || snowman - this.f > 300) {
         this.f = snowman;

         for (mw snowmanxx : this.c()) {
            snowmanx.put(snowmanxx, this.a(snowmanxx));
         }
      }

      snowman.a.a(new fr(snowmanx));
   }

   public void b(lf var1) {
      Map<mw, Integer> snowman = Maps.newHashMap();

      for (mq snowmanx : mr.e) {
         if (this.a(snowmanx)) {
            snowman.put(snowmanx, this.a(snowmanx));
            this.e.remove(snowmanx);
         }
      }

      snowman.a.a(new fr(snowman));
   }

   public boolean e() {
      return this.g;
   }
}
