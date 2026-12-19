import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class bok extends bnv<boj> implements JsonSerializer<boj> {
   public boj a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject snowman = snowman.getAsJsonObject();
      eu snowmanx = (eu)snowman.deserialize(snowman.get("description"), eu.class);
      if (snowmanx == null) {
         throw new JsonParseException("Invalid/missing description!");
      } else {
         int snowmanxx = ni.m(snowman, "pack_format");
         return new boj(snowmanx, snowmanxx);
      }
   }

   public JsonElement a(boj var1, Type var2, JsonSerializationContext var3) {
      JsonObject snowman = new JsonObject();
      snowman.addProperty("pack_format", snowman.b());
      snowman.add("description", snowman.serialize(snowman.a()));
      return snowman;
   }

   @Override
   public String a() {
      return "pack";
   }
}
