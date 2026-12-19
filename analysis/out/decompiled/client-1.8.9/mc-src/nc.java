import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Set;

public class nc extends ForwardingSet<String> implements mz {
   private final Set<String> a = Sets.newHashSet();

   @Override
   public void a(JsonElement var1) {
      if (☃.isJsonArray()) {
         for (JsonElement ☃ : ☃.getAsJsonArray()) {
            this.add(☃.getAsString());
         }
      }
   }

   @Override
   public JsonElement a() {
      JsonArray ☃ = new JsonArray();

      for (String ☃x : this) {
         ☃.add(new JsonPrimitive(☃x));
      }

      return ☃;
   }

   protected Set<String> delegate() {
      return this.a;
   }
}
