import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import java.util.UUID;

public class js {
   private eu a;
   private js.a b;
   private js.c c;
   private String d;

   public eu a() {
      return this.a;
   }

   public void a(eu var1) {
      this.a = ☃;
   }

   public js.a b() {
      return this.b;
   }

   public void a(js.a var1) {
      this.b = ☃;
   }

   public js.c c() {
      return this.c;
   }

   public void a(js.c var1) {
      this.c = ☃;
   }

   public void a(String var1) {
      this.d = ☃;
   }

   public String d() {
      return this.d;
   }

   public static class a {
      private final int a;
      private final int b;
      private GameProfile[] c;

      public a(int var1, int var2) {
         this.a = ☃;
         this.b = ☃;
      }

      public int a() {
         return this.a;
      }

      public int b() {
         return this.b;
      }

      public GameProfile[] c() {
         return this.c;
      }

      public void a(GameProfile[] var1) {
         this.c = ☃;
      }

      public static class a implements JsonDeserializer<js.a>, JsonSerializer<js.a> {
         public js.a a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject ☃ = ni.l(☃, "players");
            js.a ☃x = new js.a(ni.m(☃, "max"), ni.m(☃, "online"));
            if (ni.d(☃, "sample")) {
               JsonArray ☃xx = ni.t(☃, "sample");
               if (☃xx.size() > 0) {
                  GameProfile[] ☃xxx = new GameProfile[☃xx.size()];

                  for (int ☃xxxx = 0; ☃xxxx < ☃xxx.length; ☃xxxx++) {
                     JsonObject ☃xxxxx = ni.l(☃xx.get(☃xxxx), "player[" + ☃xxxx + "]");
                     String ☃xxxxxx = ni.h(☃xxxxx, "id");
                     ☃xxx[☃xxxx] = new GameProfile(UUID.fromString(☃xxxxxx), ni.h(☃xxxxx, "name"));
                  }

                  ☃x.a(☃xxx);
               }
            }

            return ☃x;
         }

         public JsonElement a(js.a var1, Type var2, JsonSerializationContext var3) {
            JsonObject ☃ = new JsonObject();
            ☃.addProperty("max", ☃.a());
            ☃.addProperty("online", ☃.b());
            if (☃.c() != null && ☃.c().length > 0) {
               JsonArray ☃x = new JsonArray();

               for (int ☃xx = 0; ☃xx < ☃.c().length; ☃xx++) {
                  JsonObject ☃xxx = new JsonObject();
                  UUID ☃xxxx = ☃.c()[☃xx].getId();
                  ☃xxx.addProperty("id", ☃xxxx == null ? "" : ☃xxxx.toString());
                  ☃xxx.addProperty("name", ☃.c()[☃xx].getName());
                  ☃x.add(☃xxx);
               }

               ☃.add("sample", ☃x);
            }

            return ☃;
         }
      }
   }

   public static class b implements JsonDeserializer<js>, JsonSerializer<js> {
      public js a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ni.l(☃, "status");
         js ☃x = new js();
         if (☃.has("description")) {
            ☃x.a((eu)☃.deserialize(☃.get("description"), eu.class));
         }

         if (☃.has("players")) {
            ☃x.a((js.a)☃.deserialize(☃.get("players"), js.a.class));
         }

         if (☃.has("version")) {
            ☃x.a((js.c)☃.deserialize(☃.get("version"), js.c.class));
         }

         if (☃.has("favicon")) {
            ☃x.a(ni.h(☃, "favicon"));
         }

         return ☃x;
      }

      public JsonElement a(js var1, Type var2, JsonSerializationContext var3) {
         JsonObject ☃ = new JsonObject();
         if (☃.a() != null) {
            ☃.add("description", ☃.serialize(☃.a()));
         }

         if (☃.b() != null) {
            ☃.add("players", ☃.serialize(☃.b()));
         }

         if (☃.c() != null) {
            ☃.add("version", ☃.serialize(☃.c()));
         }

         if (☃.d() != null) {
            ☃.addProperty("favicon", ☃.d());
         }

         return ☃;
      }
   }

   public static class c {
      private final String a;
      private final int b;

      public c(String var1, int var2) {
         this.a = ☃;
         this.b = ☃;
      }

      public String a() {
         return this.a;
      }

      public int b() {
         return this.b;
      }

      public static class a implements JsonDeserializer<js.c>, JsonSerializer<js.c> {
         public js.c a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject ☃ = ni.l(☃, "version");
            return new js.c(ni.h(☃, "name"), ni.m(☃, "protocol"));
         }

         public JsonElement a(js.c var1, Type var2, JsonSerializationContext var3) {
            JsonObject ☃ = new JsonObject();
            ☃.addProperty("name", ☃.a());
            ☃.addProperty("protocol", ☃.b());
            return ☃;
         }
      }
   }
}
