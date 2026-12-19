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
      this.c = ☃;
      this.d = ☃;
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
      int ☃ = ☃.d() ? this.a(☃) : 0;
      super.a(☃, ☃, ☃);
      this.e.add(☃);
      if (☃.d() && ☃ == 0 && ☃ > 0) {
         this.g = true;
         if (this.c.aB()) {
            this.c.ap().a(new fb("chat.type.achievement", ☃.f_(), ☃.j()));
         }
      }

      if (☃.d() && ☃ > 0 && ☃ == 0) {
         this.g = true;
         if (this.c.aB()) {
            this.c.ap().a(new fb("chat.type.achievement.taken", ☃.f_(), ☃.j()));
         }
      }
   }

   public Set<mw> c() {
      Set<mw> ☃ = Sets.newHashSet(this.e);
      this.e.clear();
      this.g = false;
      return ☃;
   }

   public Map<mw, my> a(String var1) {
      JsonElement ☃ = new JsonParser().parse(☃);
      if (!☃.isJsonObject()) {
         return Maps.newHashMap();
      } else {
         JsonObject ☃x = ☃.getAsJsonObject();
         Map<mw, my> ☃xx = Maps.newHashMap();

         for (Entry<String, JsonElement> ☃xxx : ☃x.entrySet()) {
            mw ☃xxxx = na.a(☃xxx.getKey());
            if (☃xxxx != null) {
               my ☃xxxxx = new my();
               if (☃xxx.getValue().isJsonPrimitive() && ☃xxx.getValue().getAsJsonPrimitive().isNumber()) {
                  ☃xxxxx.a(☃xxx.getValue().getAsInt());
               } else if (☃xxx.getValue().isJsonObject()) {
                  JsonObject ☃xxxxxx = ☃xxx.getValue().getAsJsonObject();
                  if (☃xxxxxx.has("value") && ☃xxxxxx.get("value").isJsonPrimitive() && ☃xxxxxx.get("value").getAsJsonPrimitive().isNumber()) {
                     ☃xxxxx.a(☃xxxxxx.getAsJsonPrimitive("value").getAsInt());
                  }

                  if (☃xxxxxx.has("progress") && ☃xxxx.l() != null) {
                     try {
                        Constructor<? extends mz> ☃xxxxxxx = ☃xxxx.l().getConstructor();
                        mz ☃xxxxxxxx = ☃xxxxxxx.newInstance();
                        ☃xxxxxxxx.a(☃xxxxxx.get("progress"));
                        ☃xxxxx.a(☃xxxxxxxx);
                     } catch (Throwable var12) {
                        b.warn("Invalid statistic progress in " + this.d, var12);
                     }
                  }
               }

               ☃xx.put(☃xxxx, ☃xxxxx);
            } else {
               b.warn("Invalid statistic in " + this.d + ": Don't know what " + ☃xxx.getKey() + " is");
            }
         }

         return ☃xx;
      }
   }

   public static String a(Map<mw, my> var0) {
      JsonObject ☃ = new JsonObject();

      for (Entry<mw, my> ☃x : ☃.entrySet()) {
         if (☃x.getValue().b() != null) {
            JsonObject ☃xx = new JsonObject();
            ☃xx.addProperty("value", ☃x.getValue().a());

            try {
               ☃xx.add("progress", ☃x.getValue().<mz>b().a());
            } catch (Throwable var6) {
               b.warn("Couldn't save statistic " + ☃x.getKey().e() + ": error serializing progress", var6);
            }

            ☃.add(☃x.getKey().e, ☃xx);
         } else {
            ☃.addProperty(☃x.getKey().e, ☃x.getValue().a());
         }
      }

      return ☃.toString();
   }

   public void d() {
      for (mw ☃ : this.a.keySet()) {
         this.e.add(☃);
      }
   }

   public void a(lf var1) {
      int ☃ = this.c.at();
      Map<mw, Integer> ☃x = Maps.newHashMap();
      if (this.g || ☃ - this.f > 300) {
         this.f = ☃;

         for (mw ☃xx : this.c()) {
            ☃x.put(☃xx, this.a(☃xx));
         }
      }

      ☃.a.a(new fr(☃x));
   }

   public void b(lf var1) {
      Map<mw, Integer> ☃ = Maps.newHashMap();

      for (mq ☃x : mr.e) {
         if (this.a(☃x)) {
            ☃.put(☃x, this.a(☃x));
            this.e.remove(☃x);
         }
      }

      ☃.a.a(new fr(☃));
   }

   public boolean e() {
      return this.g;
   }
}
