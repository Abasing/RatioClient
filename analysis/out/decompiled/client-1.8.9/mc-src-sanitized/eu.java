import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map.Entry;

public interface eu extends Iterable<eu> {
   eu a(ez var1);

   ez b();

   eu a(String var1);

   eu a(eu var1);

   String e();

   String c();

   String d();

   List<eu> a();

   eu f();

   public static class a implements JsonDeserializer<eu>, JsonSerializer<eu> {
      private static final Gson a;

      public eu a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (snowman.isJsonPrimitive()) {
            return new fa(snowman.getAsString());
         } else if (!snowman.isJsonObject()) {
            if (snowman.isJsonArray()) {
               JsonArray snowman = snowman.getAsJsonArray();
               eu snowmanx = null;

               for (JsonElement snowmanxx : snowman) {
                  eu snowmanxxx = this.a(snowmanxx, snowmanxx.getClass(), snowman);
                  if (snowmanx == null) {
                     snowmanx = snowmanxxx;
                  } else {
                     snowmanx.a(snowmanxxx);
                  }
               }

               return snowmanx;
            } else {
               throw new JsonParseException("Don't know how to turn " + snowman.toString() + " into a Component");
            }
         } else {
            JsonObject snowman = snowman.getAsJsonObject();
            eu snowmanx;
            if (snowman.has("text")) {
               snowmanx = new fa(snowman.get("text").getAsString());
            } else if (snowman.has("translate")) {
               String snowmanxxx = snowman.get("translate").getAsString();
               if (snowman.has("with")) {
                  JsonArray snowmanxxxx = snowman.getAsJsonArray("with");
                  Object[] snowmanxxxxx = new Object[snowmanxxxx.size()];

                  for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx.length; snowmanxxxxxx++) {
                     snowmanxxxxx[snowmanxxxxxx] = this.a(snowmanxxxx.get(snowmanxxxxxx), snowman, snowman);
                     if (snowmanxxxxx[snowmanxxxxxx] instanceof fa) {
                        fa snowmanxxxxxxx = (fa)snowmanxxxxx[snowmanxxxxxx];
                        if (snowmanxxxxxxx.b().g() && snowmanxxxxxxx.a().isEmpty()) {
                           snowmanxxxxx[snowmanxxxxxx] = snowmanxxxxxxx.g();
                        }
                     }
                  }

                  snowmanx = new fb(snowmanxxx, snowmanxxxxx);
               } else {
                  snowmanx = new fb(snowmanxxx);
               }
            } else if (snowman.has("score")) {
               JsonObject snowmanxxx = snowman.getAsJsonObject("score");
               if (!snowmanxxx.has("name") || !snowmanxxx.has("objective")) {
                  throw new JsonParseException("A score component needs a least a name and an objective");
               }

               snowmanx = new ex(ni.h(snowmanxxx, "name"), ni.h(snowmanxxx, "objective"));
               if (snowmanxxx.has("value")) {
                  ((ex)snowmanx).b(ni.h(snowmanxxx, "value"));
               }
            } else {
               if (!snowman.has("selector")) {
                  throw new JsonParseException("Don't know how to turn " + snowman.toString() + " into a Component");
               }

               snowmanx = new ey(ni.h(snowman, "selector"));
            }

            if (snowman.has("extra")) {
               JsonArray snowmanxxxx = snowman.getAsJsonArray("extra");
               if (snowmanxxxx.size() <= 0) {
                  throw new JsonParseException("Unexpected empty array of components");
               }

               for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.size(); snowmanxxxxx++) {
                  snowmanx.a(this.a(snowmanxxxx.get(snowmanxxxxx), snowman, snowman));
               }
            }

            snowmanx.a((ez)snowman.deserialize(snowman, ez.class));
            return snowmanx;
         }
      }

      private void a(ez var1, JsonObject var2, JsonSerializationContext var3) {
         JsonElement snowman = snowman.serialize(snowman);
         if (snowman.isJsonObject()) {
            JsonObject snowmanx = (JsonObject)snowman;

            for (Entry<String, JsonElement> snowmanxx : snowmanx.entrySet()) {
               snowman.add(snowmanxx.getKey(), snowmanxx.getValue());
            }
         }
      }

      public JsonElement a(eu var1, Type var2, JsonSerializationContext var3) {
         if (snowman instanceof fa && snowman.b().g() && snowman.a().isEmpty()) {
            return new JsonPrimitive(((fa)snowman).g());
         } else {
            JsonObject snowman = new JsonObject();
            if (!snowman.b().g()) {
               this.a(snowman.b(), snowman, snowman);
            }

            if (!snowman.a().isEmpty()) {
               JsonArray snowmanx = new JsonArray();

               for (eu snowmanxx : snowman.a()) {
                  snowmanx.add(this.a(snowmanxx, snowmanxx.getClass(), snowman));
               }

               snowman.add("extra", snowmanx);
            }

            if (snowman instanceof fa) {
               snowman.addProperty("text", ((fa)snowman).g());
            } else if (snowman instanceof fb) {
               fb snowmanx = (fb)snowman;
               snowman.addProperty("translate", snowmanx.i());
               if (snowmanx.j() != null && snowmanx.j().length > 0) {
                  JsonArray snowmanxx = new JsonArray();

                  for (Object snowmanxxx : snowmanx.j()) {
                     if (snowmanxxx instanceof eu) {
                        snowmanxx.add(this.a((eu)snowmanxxx, snowmanxxx.getClass(), snowman));
                     } else {
                        snowmanxx.add(new JsonPrimitive(String.valueOf(snowmanxxx)));
                     }
                  }

                  snowman.add("with", snowmanxx);
               }
            } else if (snowman instanceof ex) {
               ex snowmanx = (ex)snowman;
               JsonObject snowmanxx = new JsonObject();
               snowmanxx.addProperty("name", snowmanx.g());
               snowmanxx.addProperty("objective", snowmanx.h());
               snowmanxx.addProperty("value", snowmanx.e());
               snowman.add("score", snowmanxx);
            } else {
               if (!(snowman instanceof ey)) {
                  throw new IllegalArgumentException("Don't know how to serialize " + snowman + " as a Component");
               }

               ey snowmanx = (ey)snowman;
               snowman.addProperty("selector", snowmanx.g());
            }

            return snowman;
         }
      }

      public static String a(eu var0) {
         return a.toJson(snowman);
      }

      public static eu a(String var0) {
         return (eu)a.fromJson(snowman, eu.class);
      }

      static {
         GsonBuilder snowman = new GsonBuilder();
         snowman.registerTypeHierarchyAdapter(eu.class, new eu.a());
         snowman.registerTypeHierarchyAdapter(ez.class, new ez.a());
         snowman.registerTypeAdapterFactory(new nr());
         a = snowman.create();
      }
   }
}
