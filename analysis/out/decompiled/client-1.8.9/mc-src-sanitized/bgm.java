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
      return (bgm)a.fromJson(snowman, bgm.class);
   }

   public bgm(Collection<bgm.d> var1) {
      for (bgm.d snowman : snowman) {
         this.b.put(snowman.a, snowman);
      }
   }

   public bgm(List<bgm> var1) {
      for (bgm snowman : snowman) {
         this.b.putAll(snowman.b);
      }
   }

   public bgm.d b(String var1) {
      bgm.d snowman = this.b.get(snowman);
      if (snowman == null) {
         throw new bgm.b();
      } else {
         return snowman;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman instanceof bgm) {
         bgm snowman = (bgm)snowman;
         return this.b.equals(snowman.b);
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
         JsonObject snowman = snowman.getAsJsonObject();
         List<bgm.d> snowmanx = this.a(snowman, snowman);
         return new bgm(snowmanx);
      }

      protected List<bgm.d> a(JsonDeserializationContext var1, JsonObject var2) {
         JsonObject snowman = ni.s(snowman, "variants");
         List<bgm.d> snowmanx = Lists.newArrayList();

         for (Entry<String, JsonElement> snowmanxx : snowman.entrySet()) {
            snowmanx.add(this.a(snowman, snowmanxx));
         }

         return snowmanx;
      }

      protected bgm.d a(JsonDeserializationContext var1, Entry<String, JsonElement> var2) {
         String snowman = snowman.getKey();
         List<bgm.c> snowmanx = Lists.newArrayList();
         JsonElement snowmanxx = snowman.getValue();
         if (snowmanxx.isJsonArray()) {
            for (JsonElement snowmanxxx : snowmanxx.getAsJsonArray()) {
               snowmanx.add((bgm.c)snowman.deserialize(snowmanxxx, bgm.c.class));
            }
         } else {
            snowmanx.add((bgm.c)snowman.deserialize(snowmanxx, bgm.c.class));
         }

         return new bgm.d(snowman, snowmanx);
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
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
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
         if (this == snowman) {
            return true;
         } else if (!(snowman instanceof bgm.c)) {
            return false;
         } else {
            bgm.c snowman = (bgm.c)snowman;
            return this.a.equals(snowman.a) && this.b == snowman.b && this.c == snowman.c;
         }
      }

      @Override
      public int hashCode() {
         int snowman = this.a.hashCode();
         snowman = 31 * snowman + (this.b != null ? this.b.hashCode() : 0);
         return 31 * snowman + (this.c ? 1 : 0);
      }

      public static class a implements JsonDeserializer<bgm.c> {
         public bgm.c a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject snowman = snowman.getAsJsonObject();
            String snowmanx = this.b(snowman);
            bor snowmanxx = this.a(snowman);
            boolean snowmanxxx = this.d(snowman);
            int snowmanxxxx = this.c(snowman);
            return new bgm.c(this.a(snowmanx), snowmanxx, snowmanxxx, snowmanxxxx);
         }

         private jy a(String var1) {
            jy snowman = new jy(snowman);
            return new jy(snowman.b(), "block/" + snowman.a());
         }

         private boolean d(JsonObject var1) {
            return ni.a(snowman, "uvlock", false);
         }

         protected bor a(JsonObject var1) {
            int snowman = ni.a(snowman, "x", 0);
            int snowmanx = ni.a(snowman, "y", 0);
            bor snowmanxx = bor.a(snowman, snowmanx);
            if (snowmanxx == null) {
               throw new JsonParseException("Invalid BlockModelRotation x: " + snowman + ", y: " + snowmanx);
            } else {
               return snowmanxx;
            }
         }

         protected String b(JsonObject var1) {
            return ni.h(snowman, "model");
         }

         protected int c(JsonObject var1) {
            return ni.a(snowman, "weight", 1);
         }
      }
   }

   public static class d {
      private final String a;
      private final List<bgm.c> b;

      public d(String var1, List<bgm.c> var2) {
         this.a = snowman;
         this.b = snowman;
      }

      public List<bgm.c> b() {
         return this.b;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == snowman) {
            return true;
         } else if (!(snowman instanceof bgm.d)) {
            return false;
         } else {
            bgm.d snowman = (bgm.d)snowman;
            return !this.a.equals(snowman.a) ? false : this.b.equals(snowman.b);
         }
      }

      @Override
      public int hashCode() {
         int snowman = this.a.hashCode();
         return 31 * snowman + this.b.hashCode();
      }
   }
}
