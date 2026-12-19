import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.List;

public class boo extends bnv<bon> {
   public bon a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject ☃ = ☃.getAsJsonObject();
      boolean ☃x = ni.a(☃, "blur", false);
      boolean ☃xx = ni.a(☃, "clamp", false);
      List<Integer> ☃xxx = Lists.newArrayList();
      if (☃.has("mipmaps")) {
         try {
            JsonArray ☃xxxx = ☃.getAsJsonArray("mipmaps");

            for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.size(); ☃xxxxx++) {
               JsonElement ☃xxxxxx = ☃xxxx.get(☃xxxxx);
               if (☃xxxxxx.isJsonPrimitive()) {
                  try {
                     ☃xxx.add(☃xxxxxx.getAsInt());
                  } catch (NumberFormatException var12) {
                     throw new JsonParseException("Invalid texture->mipmap->" + ☃xxxxx + ": expected number, was " + ☃xxxxxx, var12);
                  }
               } else if (☃xxxxxx.isJsonObject()) {
                  throw new JsonParseException("Invalid texture->mipmap->" + ☃xxxxx + ": expected number, was " + ☃xxxxxx);
               }
            }
         } catch (ClassCastException var13) {
            throw new JsonParseException("Invalid texture->mipmaps: expected array, was " + ☃.get("mipmaps"), var13);
         }
      }

      return new bon(☃x, ☃xx, ☃xxx);
   }

   @Override
   public String a() {
      return "texture";
   }
}
