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
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class bgm {
   static final Gson a = new GsonBuilder().registerTypeAdapter(bgm.class, new bgm.a()).registerTypeAdapter(bgm.c.class, new bgm.c.a()).create();
   private final Map<String, bgm.d> b = Maps.newHashMap();

   public static bgm a(Reader var0) {
      return (bgm)a.fromJson(☃, bgm.class);
   }

   public bgm(Collection<bgm.d> var1) {
      for (bgm.d ☃ : ☃) {
         this.b.put(☃.a, ☃);
      }
   }

   public bgm(List<bgm> var1) {
      for (bgm ☃ : ☃) {
         this.b.putAll(☃.b);
      }
   }

   public bgm.d b(String var1) {
      bgm.d ☃ = this.b.get(☃);
      if (☃ == null) {
         throw new bgm.b();
      } else {
         return ☃;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ instanceof bgm) {
         bgm ☃ = (bgm)☃;
         return this.b.equals(☃.b);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.b.hashCode();
   }

   public static class a implements JsonDeserializer<bgm> {
      public bgm a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         List<bgm.d> ☃x = this.a(☃, ☃);
         return new bgm(☃x);
      }

      protected List<bgm.d> a(JsonDeserializationContext var1, JsonObject var2) {
         JsonObject ☃ = ni.s(☃, "variants");
         List<bgm.d> ☃x = Lists.newArrayList();

         for (Entry<String, JsonElement> ☃xx : ☃.entrySet()) {
            ☃x.add(this.a(☃, ☃xx));
         }

         return ☃x;
      }

      protected bgm.d a(JsonDeserializationContext var1, Entry<String, JsonElement> var2) {
         String ☃ = ☃.getKey();
         List<bgm.c> ☃x = Lists.newArrayList();
         JsonElement ☃xx = ☃.getValue();
         if (☃xx.isJsonArray()) {
            for (JsonElement ☃xxx : ☃xx.getAsJsonArray()) {
               ☃x.add((bgm.c)☃.deserialize(☃xxx, bgm.c.class));
            }
         } else {
            ☃x.add((bgm.c)☃.deserialize(☃xx, bgm.c.class));
         }

         return new bgm.d(☃, ☃x);
      }
   }

   public class b extends RuntimeException {
      protected b() {
      }
   }

   public static class c {
      private final jy a;
      private final bor b;
      private final boolean c;
      private final int d;

      public c(jy var1, bor var2, boolean var3, int var4) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }

      public jy a() {
         return this.a;
      }

      public bor b() {
         return this.b;
      }

      public boolean c() {
         return this.c;
      }

      public int d() {
         return this.d;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == ☃) {
            return true;
         } else if (!(☃ instanceof bgm.c)) {
            return false;
         } else {
            bgm.c ☃ = (bgm.c)☃;
            return this.a.equals(☃.a) && this.b == ☃.b && this.c == ☃.c;
         }
      }

      @Override
      public int hashCode() {
         int ☃ = this.a.hashCode();
         ☃ = 31 * ☃ + (this.b != null ? this.b.hashCode() : 0);
         return 31 * ☃ + (this.c ? 1 : 0);
      }

      public static class a implements JsonDeserializer<bgm.c> {
         public bgm.c a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject ☃ = ☃.getAsJsonObject();
            String ☃x = this.b(☃);
            bor ☃xx = this.a(☃);
            boolean ☃xxx = this.d(☃);
            int ☃xxxx = this.c(☃);
            return new bgm.c(this.a(☃x), ☃xx, ☃xxx, ☃xxxx);
         }

         private jy a(String var1) {
            jy ☃ = new jy(☃);
            return new jy(☃.b(), "block/" + ☃.a());
         }

         private boolean d(JsonObject var1) {
            return ni.a(☃, "uvlock", false);
         }

         protected bor a(JsonObject var1) {
            int ☃ = ni.a(☃, "x", 0);
            int ☃x = ni.a(☃, "y", 0);
            bor ☃xx = bor.a(☃, ☃x);
            if (☃xx == null) {
               throw new JsonParseException("Invalid BlockModelRotation x: " + ☃ + ", y: " + ☃x);
            } else {
               return ☃xx;
            }
         }

         protected String b(JsonObject var1) {
            return ni.h(☃, "model");
         }

         protected int c(JsonObject var1) {
            return ni.a(☃, "weight", 1);
         }
      }
   }

   public static class d {
      private final String a;
      private final List<bgm.c> b;

      public d(String var1, List<bgm.c> var2) {
         this.a = ☃;
         this.b = ☃;
      }

      public List<bgm.c> b() {
         return this.b;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == ☃) {
            return true;
         } else if (!(☃ instanceof bgm.d)) {
            return false;
         } else {
            bgm.d ☃ = (bgm.d)☃;
            return !this.a.equals(☃.a) ? false : this.b.equals(☃.b);
         }
      }

      @Override
      public int hashCode() {
         int ☃ = this.a.hashCode();
         return 31 * ☃ + this.b.hashCode();
      }
   }
}
