import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.Map.Entry;

public class boh extends bnv<bog> {
   public bog a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject snowman = snowman.getAsJsonObject();
      Set<bnr> snowmanx = Sets.newHashSet();

      for (Entry<String, JsonElement> snowmanxx : snowman.entrySet()) {
         String snowmanxxx = snowmanxx.getKey();
         JsonObject snowmanxxxx = ni.l(snowmanxx.getValue(), "language");
         String snowmanxxxxx = ni.h(snowmanxxxx, "region");
         String snowmanxxxxxx = ni.h(snowmanxxxx, "name");
         boolean snowmanxxxxxxx = ni.a(snowmanxxxx, "bidirectional", false);
         if (snowmanxxxxx.isEmpty()) {
            throw new JsonParseException("Invalid language->'" + snowmanxxx + "'->region: empty value");
         }

         if (snowmanxxxxxx.isEmpty()) {
            throw new JsonParseException("Invalid language->'" + snowmanxxx + "'->name: empty value");
         }

         if (!snowmanx.add(new bnr(snowmanxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx))) {
            throw new JsonParseException("Duplicate language->'" + snowmanxxx + "' defined");
         }
      }

      return new bog(snowmanx);
   }

   @Override
   public String a() {
      return "language";
   }
}
