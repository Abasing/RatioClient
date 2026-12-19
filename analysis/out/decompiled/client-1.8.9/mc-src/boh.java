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
      JsonObject ☃ = ☃.getAsJsonObject();
      Set<bnr> ☃x = Sets.newHashSet();

      for (Entry<String, JsonElement> ☃xx : ☃.entrySet()) {
         String ☃xxx = ☃xx.getKey();
         JsonObject ☃xxxx = ni.l(☃xx.getValue(), "language");
         String ☃xxxxx = ni.h(☃xxxx, "region");
         String ☃xxxxxx = ni.h(☃xxxx, "name");
         boolean ☃xxxxxxx = ni.a(☃xxxx, "bidirectional", false);
         if (☃xxxxx.isEmpty()) {
            throw new JsonParseException("Invalid language->'" + ☃xxx + "'->region: empty value");
         }

         if (☃xxxxxx.isEmpty()) {
            throw new JsonParseException("Invalid language->'" + ☃xxx + "'->name: empty value");
         }

         if (!☃x.add(new bnr(☃xxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx))) {
            throw new JsonParseException("Duplicate language->'" + ☃xxx + "' defined");
         }
      }

      return new bog(☃x);
   }

   @Override
   public String a() {
      return "language";
   }
}
