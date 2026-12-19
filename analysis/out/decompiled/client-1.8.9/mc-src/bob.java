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
      List<bnz> ☃ = Lists.newArrayList();
      JsonObject ☃x = ni.l(☃, "metadata section");
      int ☃xx = ni.a(☃x, "frametime", 1);
      if (☃xx != 1) {
         Validate.inclusiveBetween(1L, 2147483647L, ☃xx, "Invalid default frame time");
      }

      if (☃x.has("frames")) {
         try {
            JsonArray ☃xxx = ni.t(☃x, "frames");

            for (int ☃xxxx = 0; ☃xxxx < ☃xxx.size(); ☃xxxx++) {
               JsonElement ☃xxxxx = ☃xxx.get(☃xxxx);
               bnz ☃xxxxxx = this.a(☃xxxx, ☃xxxxx);
               if (☃xxxxxx != null) {
                  ☃.add(☃xxxxxx);
               }
            }
         } catch (ClassCastException var11) {
            throw new JsonParseException("Invalid animation->frames: expected array, was " + ☃x.get("frames"), var11);
         }
      }

      int ☃xxx = ni.a(☃x, "width", -1);
      int ☃xxxxx = ni.a(☃x, "height", -1);
      if (☃xxx != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, ☃xxx, "Invalid width");
      }

      if (☃xxxxx != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, ☃xxxxx, "Invalid height");
      }

      boolean ☃xxxxxx = ni.a(☃x, "interpolate", false);
      return new boa(☃, ☃xxx, ☃xxxxx, ☃xx, ☃xxxxxx);
   }

   private bnz a(int var1, JsonElement var2) {
      if (☃.isJsonPrimitive()) {
         return new bnz(ni.f(☃, "frames[" + ☃ + "]"));
      } else if (☃.isJsonObject()) {
         JsonObject ☃ = ni.l(☃, "frames[" + ☃ + "]");
         int ☃x = ni.a(☃, "time", -1);
         if (☃.has("time")) {
            Validate.inclusiveBetween(1L, 2147483647L, ☃x, "Invalid frame time");
         }

         int ☃xx = ni.m(☃, "index");
         Validate.inclusiveBetween(0L, 2147483647L, ☃xx, "Invalid frame index");
         return new bnz(☃xx, ☃x);
      } else {
         return null;
      }
   }

   public JsonElement a(boa var1, Type var2, JsonSerializationContext var3) {
      JsonObject ☃ = new JsonObject();
      ☃.addProperty("frametime", ☃.d());
      if (☃.b() != -1) {
         ☃.addProperty("width", ☃.b());
      }

      if (☃.a() != -1) {
         ☃.addProperty("height", ☃.a());
      }

      if (☃.c() > 0) {
         JsonArray ☃x = new JsonArray();

         for (int ☃xx = 0; ☃xx < ☃.c(); ☃xx++) {
            if (☃.b(☃xx)) {
               JsonObject ☃xxx = new JsonObject();
               ☃xxx.addProperty("index", ☃.c(☃xx));
               ☃xxx.addProperty("time", ☃.a(☃xx));
               ☃x.add(☃xxx);
            } else {
               ☃x.add(new JsonPrimitive(☃.c(☃xx)));
            }
         }

         ☃.add("frames", ☃x);
      }

      return ☃;
   }

   @Override
   public String a() {
      return "animation";
   }
}
