import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class bok extends bnv<boj> implements JsonSerializer<boj> {
   public boj a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject ☃ = ☃.getAsJsonObject();
      eu ☃x = (eu)☃.deserialize(☃.get("description"), eu.class);
      if (☃x == null) {
         throw new JsonParseException("Invalid/missing description!");
      } else {
         int ☃xx = ni.m(☃, "pack_format");
         return new boj(☃x, ☃xx);
      }
   }

   public JsonElement a(boj var1, Type var2, JsonSerializationContext var3) {
      JsonObject ☃ = new JsonObject();
      ☃.addProperty("pack_format", ☃.b());
      ☃.add("description", ☃.serialize(☃.a()));
      return ☃;
   }

   @Override
   public String a() {
      return "pack";
   }
}
