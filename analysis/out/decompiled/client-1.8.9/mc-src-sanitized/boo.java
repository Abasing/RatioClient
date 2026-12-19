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
      JsonObject snowman = snowman.getAsJsonObject();
      boolean snowmanx = ni.a(snowman, "blur", false);
      boolean snowmanxx = ni.a(snowman, "clamp", false);
      List<Integer> snowmanxxx = Lists.newArrayList();
      if (snowman.has("mipmaps")) {
         try {
            JsonArray snowmanxxxx = snowman.getAsJsonArray("mipmaps");

            for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.size(); snowmanxxxxx++) {
               JsonElement snowmanxxxxxx = snowmanxxxx.get(snowmanxxxxx);
               if (snowmanxxxxxx.isJsonPrimitive()) {
                  try {
                     snowmanxxx.add(snowmanxxxxxx.getAsInt());
                  } catch (NumberFormatException var12) {
                     throw new JsonParseException("Invalid texture->mipmap->" + snowmanxxxxx + ": expected number, was " + snowmanxxxxxx, var12);
                  }
               } else if (snowmanxxxxxx.isJsonObject()) {
                  throw new JsonParseException("Invalid texture->mipmap->" + snowmanxxxxx + ": expected number, was " + snowmanxxxxxx);
               }
            }
         } catch (ClassCastException var13) {
            throw new JsonParseException("Invalid texture->mipmaps: expected array, was " + snowman.get("mipmaps"), var13);
         }
      }

      return new bon(snowmanx, snowmanxx, snowmanxxx);
   }

   @Override
   public String a() {
      return "texture";
   }
}
