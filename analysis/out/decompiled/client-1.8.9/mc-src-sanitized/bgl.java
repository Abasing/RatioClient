import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bgl {
   private static final Logger f = LogManager.getLogger();
   static final Gson a = new GsonBuilder()
      .registerTypeAdapter(bgl.class, new bgl.b())
      .registerTypeAdapter(bgh.class, new bgh.a())
      .registerTypeAdapter(bgi.class, new bgi.a())
      .registerTypeAdapter(bgk.class, new bgk.a())
      .registerTypeAdapter(bgq.class, new bgq.a())
      .registerTypeAdapter(bgr.class, new bgr.a())
      .create();
   private final List<bgh> g;
   private final boolean h;
   private final boolean i;
   private bgr j;
   public String b = "";
   protected final Map<String, String> c;
   protected bgl d;
   protected jy e;

   public static bgl a(Reader var0) {
      return (bgl)a.fromJson(snowman, bgl.class);
   }

   public static bgl a(String var0) {
      return a(new StringReader(snowman));
   }

   protected bgl(List<bgh> var1, Map<String, String> var2, boolean var3, boolean var4, bgr var5) {
      this(null, snowman, snowman, snowman, snowman, snowman);
   }

   protected bgl(jy var1, Map<String, String> var2, boolean var3, boolean var4, bgr var5) {
      this(snowman, Collections.emptyList(), snowman, snowman, snowman, snowman);
   }

   private bgl(jy var1, List<bgh> var2, Map<String, String> var3, boolean var4, boolean var5, bgr var6) {
      this.g = snowman;
      this.i = snowman;
      this.h = snowman;
      this.c = snowman;
      this.e = snowman;
      this.j = snowman;
   }

   public List<bgh> a() {
      return this.h() ? this.d.a() : this.g;
   }

   private boolean h() {
      return this.d != null;
   }

   public boolean b() {
      return this.h() ? this.d.b() : this.i;
   }

   public boolean c() {
      return this.h;
   }

   public boolean d() {
      return this.e == null || this.d != null && this.d.d();
   }

   public void a(Map<jy, bgl> var1) {
      if (this.e != null) {
         this.d = snowman.get(this.e);
      }
   }

   public boolean b(String var1) {
      return !"missingno".equals(this.c(snowman));
   }

   public String c(String var1) {
      if (!this.d(snowman)) {
         snowman = '#' + snowman;
      }

      return this.a(snowman, new bgl.a(this));
   }

   private String a(String var1, bgl.a var2) {
      if (this.d(snowman)) {
         if (this == snowman.b) {
            f.warn("Unable to resolve texture due to upward reference: " + snowman + " in " + this.b);
            return "missingno";
         } else {
            String snowman = this.c.get(snowman.substring(1));
            if (snowman == null && this.h()) {
               snowman = this.d.a(snowman, snowman);
            }

            snowman.b = this;
            if (snowman != null && this.d(snowman)) {
               snowman = snowman.a.a(snowman, snowman);
            }

            return snowman != null && !this.d(snowman) ? snowman : "missingno";
         }
      } else {
         return snowman;
      }
   }

   private boolean d(String var1) {
      return snowman.charAt(0) == '#';
   }

   public jy e() {
      return this.e;
   }

   public bgl f() {
      return this.h() ? this.d.f() : this;
   }

   public bgr g() {
      bgq snowman = this.a(bgr.b.b);
      bgq snowmanx = this.a(bgr.b.c);
      bgq snowmanxx = this.a(bgr.b.d);
      bgq snowmanxxx = this.a(bgr.b.e);
      bgq snowmanxxxx = this.a(bgr.b.f);
      bgq snowmanxxxxx = this.a(bgr.b.g);
      return new bgr(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   private bgq a(bgr.b var1) {
      return this.d != null && !this.j.c(snowman) ? this.d.a(snowman) : this.j.b(snowman);
   }

   public static void b(Map<jy, bgl> var0) {
      for (bgl snowman : snowman.values()) {
         try {
            bgl snowmanx = snowman.d;

            for (bgl snowmanxx = snowmanx.d; snowmanx != snowmanxx; snowmanxx = snowmanxx.d.d) {
               snowmanx = snowmanx.d;
            }

            throw new bgl.c();
         } catch (NullPointerException var5) {
         }
      }
   }

   static final class a {
      public final bgl a;
      public bgl b;

      private a(bgl var1) {
         this.a = snowman;
      }
   }

   public static class b implements JsonDeserializer<bgl> {
      public bgl a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         List<bgh> snowmanx = this.a(snowman, snowman);
         String snowmanxx = this.c(snowman);
         boolean snowmanxxx = StringUtils.isEmpty(snowmanxx);
         boolean snowmanxxxx = snowmanx.isEmpty();
         if (snowmanxxxx && snowmanxxx) {
            throw new JsonParseException("BlockModel requires either elements or parent, found neither");
         } else if (!snowmanxxx && !snowmanxxxx) {
            throw new JsonParseException("BlockModel requires either elements or parent, found both");
         } else {
            Map<String, String> snowmanxxxxx = this.b(snowman);
            boolean snowmanxxxxxx = this.a(snowman);
            bgr snowmanxxxxxxx = bgr.a;
            if (snowman.has("display")) {
               JsonObject snowmanxxxxxxxx = ni.s(snowman, "display");
               snowmanxxxxxxx = (bgr)snowman.deserialize(snowmanxxxxxxxx, bgr.class);
            }

            return snowmanxxxx ? new bgl(new jy(snowmanxx), snowmanxxxxx, snowmanxxxxxx, true, snowmanxxxxxxx) : new bgl(snowmanx, snowmanxxxxx, snowmanxxxxxx, true, snowmanxxxxxxx);
         }
      }

      private Map<String, String> b(JsonObject var1) {
         Map<String, String> snowman = Maps.newHashMap();
         if (snowman.has("textures")) {
            JsonObject snowmanx = snowman.getAsJsonObject("textures");

            for (Entry<String, JsonElement> snowmanxx : snowmanx.entrySet()) {
               snowman.put(snowmanxx.getKey(), snowmanxx.getValue().getAsString());
            }
         }

         return snowman;
      }

      private String c(JsonObject var1) {
         return ni.a(snowman, "parent", "");
      }

      protected boolean a(JsonObject var1) {
         return ni.a(snowman, "ambientocclusion", true);
      }

      protected List<bgh> a(JsonDeserializationContext var1, JsonObject var2) {
         List<bgh> snowman = Lists.newArrayList();
         if (snowman.has("elements")) {
            for (JsonElement snowmanx : ni.t(snowman, "elements")) {
               snowman.add((bgh)snowman.deserialize(snowmanx, bgh.class));
            }
         }

         return snowman;
      }
   }

   public static class c extends RuntimeException {
   }
}
