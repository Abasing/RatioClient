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
         if (☃.isJsonPrimitive()) {
            return new fa(☃.getAsString());
         } else if (!☃.isJsonObject()) {
            if (☃.isJsonArray()) {
               JsonArray ☃ = ☃.getAsJsonArray();
               eu ☃x = null;

               for (JsonElement ☃xx : ☃) {
                  eu ☃xxx = this.a(☃xx, ☃xx.getClass(), ☃);
                  if (☃x == null) {
                     ☃x = ☃xxx;
                  } else {
                     ☃x.a(☃xxx);
                  }
               }

               return ☃x;
            } else {
               throw new JsonParseException("Don't know how to turn " + ☃.toString() + " into a Component");
            }
         } else {
            JsonObject ☃ = ☃.getAsJsonObject();
            eu ☃x;
            if (☃.has("text")) {
               ☃x = new fa(☃.get("text").getAsString());
            } else if (☃.has("translate")) {
               String ☃xxx = ☃.get("translate").getAsString();
               if (☃.has("with")) {
                  JsonArray ☃xxxx = ☃.getAsJsonArray("with");
                  Object[] ☃xxxxx = new Object[☃xxxx.size()];

                  for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx.length; ☃xxxxxx++) {
                     ☃xxxxx[☃xxxxxx] = this.a(☃xxxx.get(☃xxxxxx), ☃, ☃);
                     if (☃xxxxx[☃xxxxxx] instanceof fa) {
                        fa ☃xxxxxxx = (fa)☃xxxxx[☃xxxxxx];
                        if (☃xxxxxxx.b().g() && ☃xxxxxxx.a().isEmpty()) {
                           ☃xxxxx[☃xxxxxx] = ☃xxxxxxx.g();
                        }
                     }
                  }

                  ☃x = new fb(☃xxx, ☃xxxxx);
               } else {
                  ☃x = new fb(☃xxx);
               }
            } else if (☃.has("score")) {
               JsonObject ☃xxx = ☃.getAsJsonObject("score");
               if (!☃xxx.has("name") || !☃xxx.has("objective")) {
                  throw new JsonParseException("A score component needs a least a name and an objective");
               }

               ☃x = new ex(ni.h(☃xxx, "name"), ni.h(☃xxx, "objective"));
               if (☃xxx.has("value")) {
                  ((ex)☃x).b(ni.h(☃xxx, "value"));
               }
            } else {
               if (!☃.has("selector")) {
                  throw new JsonParseException("Don't know how to turn " + ☃.toString() + " into a Component");
               }

               ☃x = new ey(ni.h(☃, "selector"));
            }

            if (☃.has("extra")) {
               JsonArray ☃xxxx = ☃.getAsJsonArray("extra");
               if (☃xxxx.size() <= 0) {
                  throw new JsonParseException("Unexpected empty array of components");
               }

               for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.size(); ☃xxxxx++) {
                  ☃x.a(this.a(☃xxxx.get(☃xxxxx), ☃, ☃));
               }
            }

            ☃x.a((ez)☃.deserialize(☃, ez.class));
            return ☃x;
         }
      }

      private void a(ez var1, JsonObject var2, JsonSerializationContext var3) {
         JsonElement ☃ = ☃.serialize(☃);
         if (☃.isJsonObject()) {
            JsonObject ☃x = (JsonObject)☃;

            for (Entry<String, JsonElement> ☃xx : ☃x.entrySet()) {
               ☃.add(☃xx.getKey(), ☃xx.getValue());
            }
         }
      }

      public JsonElement a(eu var1, Type var2, JsonSerializationContext var3) {
         if (☃ instanceof fa && ☃.b().g() && ☃.a().isEmpty()) {
            return new JsonPrimitive(((fa)☃).g());
         } else {
            JsonObject ☃ = new JsonObject();
            if (!☃.b().g()) {
               this.a(☃.b(), ☃, ☃);
            }

            if (!☃.a().isEmpty()) {
               JsonArray ☃x = new JsonArray();

               for (eu ☃xx : ☃.a()) {
                  ☃x.add(this.a(☃xx, ☃xx.getClass(), ☃));
               }

               ☃.add("extra", ☃x);
            }

            if (☃ instanceof fa) {
               ☃.addProperty("text", ((fa)☃).g());
            } else if (☃ instanceof fb) {
               fb ☃x = (fb)☃;
               ☃.addProperty("translate", ☃x.i());
               if (☃x.j() != null && ☃x.j().length > 0) {
                  JsonArray ☃xx = new JsonArray();

                  for (Object ☃xxx : ☃x.j()) {
                     if (☃xxx instanceof eu) {
                        ☃xx.add(this.a((eu)☃xxx, ☃xxx.getClass(), ☃));
                     } else {
                        ☃xx.add(new JsonPrimitive(String.valueOf(☃xxx)));
                     }
                  }

                  ☃.add("with", ☃xx);
               }
            } else if (☃ instanceof ex) {
               ex ☃x = (ex)☃;
               JsonObject ☃xx = new JsonObject();
               ☃xx.addProperty("name", ☃x.g());
               ☃xx.addProperty("objective", ☃x.h());
               ☃xx.addProperty("value", ☃x.e());
               ☃.add("score", ☃xx);
            } else {
               if (!(☃ instanceof ey)) {
                  throw new IllegalArgumentException("Don't know how to serialize " + ☃ + " as a Component");
               }

               ey ☃x = (ey)☃;
               ☃.addProperty("selector", ☃x.g());
            }

            return ☃;
         }
      }

      public static String a(eu var0) {
         return a.toJson(☃);
      }

      public static eu a(String var0) {
         return (eu)a.fromJson(☃, eu.class);
      }

      static {
         GsonBuilder ☃ = new GsonBuilder();
         ☃.registerTypeHierarchyAdapter(eu.class, new eu.a());
         ☃.registerTypeHierarchyAdapter(ez.class, new ez.a());
         ☃.registerTypeAdapterFactory(new nr());
         a = ☃.create();
      }
   }
}
