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
      return (bgl)a.fromJson(☃, bgl.class);
   }

   public static bgl a(String var0) {
      return a(new StringReader(☃));
   }

   protected bgl(List<bgh> var1, Map<String, String> var2, boolean var3, boolean var4, bgr var5) {
      this(null, ☃, ☃, ☃, ☃, ☃);
   }

   protected bgl(jy var1, Map<String, String> var2, boolean var3, boolean var4, bgr var5) {
      this(☃, Collections.emptyList(), ☃, ☃, ☃, ☃);
   }

   private bgl(jy var1, List<bgh> var2, Map<String, String> var3, boolean var4, boolean var5, bgr var6) {
      this.g = ☃;
      this.i = ☃;
      this.h = ☃;
      this.c = ☃;
      this.e = ☃;
      this.j = ☃;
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
         this.d = ☃.get(this.e);
      }
   }

   public boolean b(String var1) {
      return !"missingno".equals(this.c(☃));
   }

   public String c(String var1) {
      if (!this.d(☃)) {
         ☃ = '#' + ☃;
      }

      return this.a(☃, new bgl.a(this));
   }

   private String a(String var1, bgl.a var2) {
      if (this.d(☃)) {
         if (this == ☃.b) {
            f.warn("Unable to resolve texture due to upward reference: " + ☃ + " in " + this.b);
            return "missingno";
         } else {
            String ☃ = this.c.get(☃.substring(1));
            if (☃ == null && this.h()) {
               ☃ = this.d.a(☃, ☃);
            }

            ☃.b = this;
            if (☃ != null && this.d(☃)) {
               ☃ = ☃.a.a(☃, ☃);
            }

            return ☃ != null && !this.d(☃) ? ☃ : "missingno";
         }
      } else {
         return ☃;
      }
   }

   private boolean d(String var1) {
      return ☃.charAt(0) == '#';
   }

   public jy e() {
      return this.e;
   }

   public bgl f() {
      return this.h() ? this.d.f() : this;
   }

   public bgr g() {
      bgq ☃ = this.a(bgr.b.b);
      bgq ☃x = this.a(bgr.b.c);
      bgq ☃xx = this.a(bgr.b.d);
      bgq ☃xxx = this.a(bgr.b.e);
      bgq ☃xxxx = this.a(bgr.b.f);
      bgq ☃xxxxx = this.a(bgr.b.g);
      return new bgr(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   private bgq a(bgr.b var1) {
      return this.d != null && !this.j.c(☃) ? this.d.a(☃) : this.j.b(☃);
   }

   public static void b(Map<jy, bgl> var0) {
      for (bgl ☃ : ☃.values()) {
         try {
            bgl ☃x = ☃.d;

            for (bgl ☃xx = ☃x.d; ☃x != ☃xx; ☃xx = ☃xx.d.d) {
               ☃x = ☃x.d;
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
         this.a = ☃;
      }
   }

   public static class b implements JsonDeserializer<bgl> {
      public bgl a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         List<bgh> ☃x = this.a(☃, ☃);
         String ☃xx = this.c(☃);
         boolean ☃xxx = StringUtils.isEmpty(☃xx);
         boolean ☃xxxx = ☃x.isEmpty();
         if (☃xxxx && ☃xxx) {
            throw new JsonParseException("BlockModel requires either elements or parent, found neither");
         } else if (!☃xxx && !☃xxxx) {
            throw new JsonParseException("BlockModel requires either elements or parent, found both");
         } else {
            Map<String, String> ☃xxxxx = this.b(☃);
            boolean ☃xxxxxx = this.a(☃);
            bgr ☃xxxxxxx = bgr.a;
            if (☃.has("display")) {
               JsonObject ☃xxxxxxxx = ni.s(☃, "display");
               ☃xxxxxxx = (bgr)☃.deserialize(☃xxxxxxxx, bgr.class);
            }

            return ☃xxxx ? new bgl(new jy(☃xx), ☃xxxxx, ☃xxxxxx, true, ☃xxxxxxx) : new bgl(☃x, ☃xxxxx, ☃xxxxxx, true, ☃xxxxxxx);
         }
      }

      private Map<String, String> b(JsonObject var1) {
         Map<String, String> ☃ = Maps.newHashMap();
         if (☃.has("textures")) {
            JsonObject ☃x = ☃.getAsJsonObject("textures");

            for (Entry<String, JsonElement> ☃xx : ☃x.entrySet()) {
               ☃.put(☃xx.getKey(), ☃xx.getValue().getAsString());
            }
         }

         return ☃;
      }

      private String c(JsonObject var1) {
         return ni.a(☃, "parent", "");
      }

      protected boolean a(JsonObject var1) {
         return ni.a(☃, "ambientocclusion", true);
      }

      protected List<bgh> a(JsonDeserializationContext var1, JsonObject var2) {
         List<bgh> ☃ = Lists.newArrayList();
         if (☃.has("elements")) {
            for (JsonElement ☃x : ni.t(☃, "elements")) {
               ☃.add((bgh)☃.deserialize(☃x, bgh.class));
            }
         }

         return ☃;
      }
   }

   public static class c extends RuntimeException {
   }
}
