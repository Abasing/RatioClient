import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import org.apache.commons.lang3.Validate;

public class boe extends bnv<bod> {
   public bod a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject snowman = snowman.getAsJsonObject();
      float[] snowmanx = new float[256];
      float[] snowmanxx = new float[256];
      float[] snowmanxxx = new float[256];
      float snowmanxxxx = 1.0F;
      float snowmanxxxxx = 0.0F;
      float snowmanxxxxxx = 0.0F;
      if (snowman.has("characters")) {
         if (!snowman.get("characters").isJsonObject()) {
            throw new JsonParseException("Invalid font->characters: expected object, was " + snowman.get("characters"));
         }

         JsonObject snowmanxxxxxxx = snowman.getAsJsonObject("characters");
         if (snowmanxxxxxxx.has("default")) {
            if (!snowmanxxxxxxx.get("default").isJsonObject()) {
               throw new JsonParseException("Invalid font->characters->default: expected object, was " + snowmanxxxxxxx.get("default"));
            }

            JsonObject snowmanxxxxxxxx = snowmanxxxxxxx.getAsJsonObject("default");
            snowmanxxxx = ni.a(snowmanxxxxxxxx, "width", snowmanxxxx);
            Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxx, "Invalid default width");
            snowmanxxxxx = ni.a(snowmanxxxxxxxx, "spacing", snowmanxxxxx);
            Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxxx, "Invalid default spacing");
            snowmanxxxxxx = ni.a(snowmanxxxxxxxx, "left", snowmanxxxxx);
            Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxxxx, "Invalid default left");
         }

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 256; snowmanxxxxxxxx++) {
            JsonElement snowmanxxxxxxxxx = snowmanxxxxxxx.get(Integer.toString(snowmanxxxxxxxx));
            float snowmanxxxxxxxxxx = snowmanxxxx;
            float snowmanxxxxxxxxxxx = snowmanxxxxx;
            float snowmanxxxxxxxxxxxx = snowmanxxxxxx;
            if (snowmanxxxxxxxxx != null) {
               JsonObject snowmanxxxxxxxxxxxxx = ni.l(snowmanxxxxxxxxx, "characters[" + snowmanxxxxxxxx + "]");
               snowmanxxxxxxxxxx = ni.a(snowmanxxxxxxxxxxxxx, "width", snowmanxxxx);
               Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxxxxxxxx, "Invalid width");
               snowmanxxxxxxxxxxx = ni.a(snowmanxxxxxxxxxxxxx, "spacing", snowmanxxxxx);
               Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxxxxxxxxx, "Invalid spacing");
               snowmanxxxxxxxxxxxx = ni.a(snowmanxxxxxxxxxxxxx, "left", snowmanxxxxxx);
               Validate.inclusiveBetween(0.0, Float.MAX_VALUE, snowmanxxxxxxxxxxxx, "Invalid left");
            }

            snowmanx[snowmanxxxxxxxx] = snowmanxxxxxxxxxx;
            snowmanxx[snowmanxxxxxxxx] = snowmanxxxxxxxxxxx;
            snowmanxxx[snowmanxxxxxxxx] = snowmanxxxxxxxxxxxx;
         }
      }

      return new bod(snowmanx, snowmanxxx, snowmanxx);
   }

   @Override
   public String a() {
      return "font";
   }
}
