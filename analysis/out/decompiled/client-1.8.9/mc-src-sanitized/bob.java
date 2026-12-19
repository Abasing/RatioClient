import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.List;
import org.apache.commons.lang3.Validate;

public class bob extends bnv<boa> implements JsonSerializer<boa> {
   public boa a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      List<bnz> snowman = Lists.newArrayList();
      JsonObject snowmanx = ni.l(snowman, "metadata section");
      int snowmanxx = ni.a(snowmanx, "frametime", 1);
      if (snowmanxx != 1) {
         Validate.inclusiveBetween(1L, 2147483647L, snowmanxx, "Invalid default frame time");
      }

      if (snowmanx.has("frames")) {
         try {
            JsonArray snowmanxxx = ni.t(snowmanx, "frames");

            for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.size(); snowmanxxxx++) {
               JsonElement snowmanxxxxx = snowmanxxx.get(snowmanxxxx);
               bnz snowmanxxxxxx = this.a(snowmanxxxx, snowmanxxxxx);
               if (snowmanxxxxxx != null) {
                  snowman.add(snowmanxxxxxx);
               }
            }
         } catch (ClassCastException var11) {
            throw new JsonParseException("Invalid animation->frames: expected array, was " + snowmanx.get("frames"), var11);
         }
      }

      int snowmanxxx = ni.a(snowmanx, "width", -1);
      int snowmanxxxxx = ni.a(snowmanx, "height", -1);
      if (snowmanxxx != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, snowmanxxx, "Invalid width");
      }

      if (snowmanxxxxx != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, snowmanxxxxx, "Invalid height");
      }

      boolean snowmanxxxxxx = ni.a(snowmanx, "interpolate", false);
      return new boa(snowman, snowmanxxx, snowmanxxxxx, snowmanxx, snowmanxxxxxx);
   }

   private bnz a(int var1, JsonElement var2) {
      if (snowman.isJsonPrimitive()) {
         return new bnz(ni.f(snowman, "frames[" + snowman + "]"));
      } else if (snowman.isJsonObject()) {
         JsonObject snowman = ni.l(snowman, "frames[" + snowman + "]");
         int snowmanx = ni.a(snowman, "time", -1);
         if (snowman.has("time")) {
            Validate.inclusiveBetween(1L, 2147483647L, snowmanx, "Invalid frame time");
         }

         int snowmanxx = ni.m(snowman, "index");
         Validate.inclusiveBetween(0L, 2147483647L, snowmanxx, "Invalid frame index");
         return new bnz(snowmanxx, snowmanx);
      } else {
         return null;
      }
   }

   public JsonElement a(boa var1, Type var2, JsonSerializationContext var3) {
      JsonObject snowman = new JsonObject();
      snowman.addProperty("frametime", snowman.d());
      if (snowman.b() != -1) {
         snowman.addProperty("width", snowman.b());
      }

      if (snowman.a() != -1) {
         snowman.addProperty("height", snowman.a());
      }

      if (snowman.c() > 0) {
         JsonArray snowmanx = new JsonArray();

         for (int snowmanxx = 0; snowmanxx < snowman.c(); snowmanxx++) {
            if (snowman.b(snowmanxx)) {
               JsonObject snowmanxxx = new JsonObject();
               snowmanxxx.addProperty("index", snowman.c(snowmanxx));
               snowmanxxx.addProperty("time", snowman.a(snowmanxx));
               snowmanx.add(snowmanxxx);
            } else {
               snowmanx.add(new JsonPrimitive(snowman.c(snowmanxx)));
            }
         }

         snowman.add("frames", snowmanx);
      }

      return snowman;
   }

   @Override
   public String a() {
      return "animation";
   }
}
