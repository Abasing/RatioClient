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
      JsonObject ☃ = ni.l(☃, "entry");
      bph ☃x = new bph();
      ☃x.a(ni.a(☃, "replace", false));
      bpg ☃xx = bpg.a(ni.a(☃, "category", bpg.a.a()));
      ☃x.a(☃xx);
      Validate.notNull(☃xx, "Invalid category", new Object[0]);
      if (☃.has("sounds")) {
         JsonArray ☃xxx = ni.t(☃, "sounds");

         for (int ☃xxxx = 0; ☃xxxx < ☃xxx.size(); ☃xxxx++) {
            JsonElement ☃xxxxx = ☃xxx.get(☃xxxx);
            bph.a ☃xxxxxx = new bph.a();
            if (ni.a(☃xxxxx)) {
               ☃xxxxxx.a(ni.a(☃xxxxx, "sound"));
            } else {
               JsonObject ☃xxxxxxx = ni.l(☃xxxxx, "sound");
               ☃xxxxxx.a(ni.h(☃xxxxxxx, "name"));
               if (☃xxxxxxx.has("type")) {
                  bph.a.a ☃xxxxxxxx = bph.a.a.a(ni.h(☃xxxxxxx, "type"));
                  Validate.notNull(☃xxxxxxxx, "Invalid type", new Object[0]);
                  ☃xxxxxx.a(☃xxxxxxxx);
               }

               if (☃xxxxxxx.has("volume")) {
                  float ☃xxxxxxxx = ni.k(☃xxxxxxx, "volume");
                  Validate.isTrue(☃xxxxxxxx > 0.0F, "Invalid volume", new Object[0]);
                  ☃xxxxxx.a(☃xxxxxxxx);
               }

               if (☃xxxxxxx.has("pitch")) {
                  float ☃xxxxxxxx = ni.k(☃xxxxxxx, "pitch");
                  Validate.isTrue(☃xxxxxxxx > 0.0F, "Invalid pitch", new Object[0]);
                  ☃xxxxxx.b(☃xxxxxxxx);
               }

               if (☃xxxxxxx.has("weight")) {
                  int ☃xxxxxxxx = ni.m(☃xxxxxxx, "weight");
                  Validate.isTrue(☃xxxxxxxx > 0, "Invalid weight", new Object[0]);
                  ☃xxxxxx.a(☃xxxxxxxx);
               }

               if (☃xxxxxxx.has("stream")) {
                  ☃xxxxxx.a(ni.i(☃xxxxxxx, "stream"));
               }
            }

            ☃x.a().add(☃xxxxxx);
         }
      }

      return ☃x;
   }
}
