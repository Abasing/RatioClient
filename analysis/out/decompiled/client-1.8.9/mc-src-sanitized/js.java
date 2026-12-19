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
      this.a = snowman;
   }

   public js.a b() {
      return this.b;
   }

   public void a(js.a var1) {
      this.b = snowman;
   }

   public js.c c() {
      return this.c;
   }

   public void a(js.c var1) {
      this.c = snowman;
   }

   public void a(String var1) {
      this.d = snowman;
   }

   public String d() {
      return this.d;
   }

   public static class a {
      private final int a;
      private final int b;
      private GameProfile[] c;

      public a(int var1, int var2) {
         this.a = snowman;
         this.b = snowman;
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
         this.c = snowman;
      }

      public static class a implements JsonDeserializer<js.a>, JsonSerializer<js.a> {
         public js.a a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject snowman = ni.l(snowman, "players");
            js.a snowmanx = new js.a(ni.m(snowman, "max"), ni.m(snowman, "online"));
            if (ni.d(snowman, "sample")) {
               JsonArray snowmanxx = ni.t(snowman, "sample");
               if (snowmanxx.size() > 0) {
                  GameProfile[] snowmanxxx = new GameProfile[snowmanxx.size()];

                  for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.length; snowmanxxxx++) {
                     JsonObject snowmanxxxxx = ni.l(snowmanxx.get(snowmanxxxx), "player[" + snowmanxxxx + "]");
                     String snowmanxxxxxx = ni.h(snowmanxxxxx, "id");
                     snowmanxxx[snowmanxxxx] = new GameProfile(UUID.fromString(snowmanxxxxxx), ni.h(snowmanxxxxx, "name"));
                  }

                  snowmanx.a(snowmanxxx);
               }
            }

            return snowmanx;
         }

         public JsonElement a(js.a var1, Type var2, JsonSerializationContext var3) {
            JsonObject snowman = new JsonObject();
            snowman.addProperty("max", snowman.a());
            snowman.addProperty("online", snowman.b());
            if (snowman.c() != null && snowman.c().length > 0) {
               JsonArray snowmanx = new JsonArray();

               for (int snowmanxx = 0; snowmanxx < snowman.c().length; snowmanxx++) {
                  JsonObject snowmanxxx = new JsonObject();
                  UUID snowmanxxxx = snowman.c()[snowmanxx].getId();
                  snowmanxxx.addProperty("id", snowmanxxxx == null ? "" : snowmanxxxx.toString());
                  snowmanxxx.addProperty("name", snowman.c()[snowmanxx].getName());
                  snowmanx.add(snowmanxxx);
               }

               snowman.add("sample", snowmanx);
            }

            return snowman;
         }
      }
   }

   public static class b implements JsonDeserializer<js>, JsonSerializer<js> {
      public js a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = ni.l(snowman, "status");
         js snowmanx = new js();
         if (snowman.has("description")) {
            snowmanx.a((eu)snowman.deserialize(snowman.get("description"), eu.class));
         }

         if (snowman.has("players")) {
            snowmanx.a((js.a)snowman.deserialize(snowman.get("players"), js.a.class));
         }

         if (snowman.has("version")) {
            snowmanx.a((js.c)snowman.deserialize(snowman.get("version"), js.c.class));
         }

         if (snowman.has("favicon")) {
            snowmanx.a(ni.h(snowman, "favicon"));
         }

         return snowmanx;
      }

      public JsonElement a(js var1, Type var2, JsonSerializationContext var3) {
         JsonObject snowman = new JsonObject();
         if (snowman.a() != null) {
            snowman.add("description", snowman.serialize(snowman.a()));
         }

         if (snowman.b() != null) {
            snowman.add("players", snowman.serialize(snowman.b()));
         }

         if (snowman.c() != null) {
            snowman.add("version", snowman.serialize(snowman.c()));
         }

         if (snowman.d() != null) {
            snowman.addProperty("favicon", snowman.d());
         }

         return snowman;
      }
   }

   public static class c {
      private final String a;
      private final int b;

      public c(String var1, int var2) {
         this.a = snowman;
         this.b = snowman;
      }

      public String a() {
         return this.a;
      }

      public int b() {
         return this.b;
      }

      public static class a implements JsonDeserializer<js.c>, JsonSerializer<js.c> {
         public js.c a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
            JsonObject snowman = ni.l(snowman, "version");
            return new js.c(ni.h(snowman, "name"), ni.m(snowman, "protocol"));
         }

         public JsonElement a(js.c var1, Type var2, JsonSerializationContext var3) {
            JsonObject snowman = new JsonObject();
            snowman.addProperty("name", snowman.a());
            snowman.addProperty("protocol", snowman.b());
            return snowman;
         }
      }
   }
}
