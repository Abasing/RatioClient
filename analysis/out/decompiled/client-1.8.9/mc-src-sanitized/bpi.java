import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import org.apache.commons.lang3.Validate;

public class bpi implements JsonDeserializer<bph> {
   public bph a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject snowman = ni.l(snowman, "entry");
      bph snowmanx = new bph();
      snowmanx.a(ni.a(snowman, "replace", false));
      bpg snowmanxx = bpg.a(ni.a(snowman, "category", bpg.a.a()));
      snowmanx.a(snowmanxx);
      Validate.notNull(snowmanxx, "Invalid category", new Object[0]);
      if (snowman.has("sounds")) {
         JsonArray snowmanxxx = ni.t(snowman, "sounds");

         for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.size(); snowmanxxxx++) {
            JsonElement snowmanxxxxx = snowmanxxx.get(snowmanxxxx);
            bph.a snowmanxxxxxx = new bph.a();
            if (ni.a(snowmanxxxxx)) {
               snowmanxxxxxx.a(ni.a(snowmanxxxxx, "sound"));
            } else {
               JsonObject snowmanxxxxxxx = ni.l(snowmanxxxxx, "sound");
               snowmanxxxxxx.a(ni.h(snowmanxxxxxxx, "name"));
               if (snowmanxxxxxxx.has("type")) {
                  bph.a.a snowmanxxxxxxxx = bph.a.a.a(ni.h(snowmanxxxxxxx, "type"));
                  Validate.notNull(snowmanxxxxxxxx, "Invalid type", new Object[0]);
                  snowmanxxxxxx.a(snowmanxxxxxxxx);
               }

               if (snowmanxxxxxxx.has("volume")) {
                  float snowmanxxxxxxxx = ni.k(snowmanxxxxxxx, "volume");
                  Validate.isTrue(snowmanxxxxxxxx > 0.0F, "Invalid volume", new Object[0]);
                  snowmanxxxxxx.a(snowmanxxxxxxxx);
               }

               if (snowmanxxxxxxx.has("pitch")) {
                  float snowmanxxxxxxxx = ni.k(snowmanxxxxxxx, "pitch");
                  Validate.isTrue(snowmanxxxxxxxx > 0.0F, "Invalid pitch", new Object[0]);
                  snowmanxxxxxx.b(snowmanxxxxxxxx);
               }

               if (snowmanxxxxxxx.has("weight")) {
                  int snowmanxxxxxxxx = ni.m(snowmanxxxxxxx, "weight");
                  Validate.isTrue(snowmanxxxxxxxx > 0, "Invalid weight", new Object[0]);
                  snowmanxxxxxx.a(snowmanxxxxxxxx);
               }

               if (snowmanxxxxxxx.has("stream")) {
                  snowmanxxxxxx.a(ni.i(snowmanxxxxxxx, "stream"));
               }
            }

            snowmanx.a().add(snowmanxxxxxx);
         }
      }

      return snowmanx;
   }
}
