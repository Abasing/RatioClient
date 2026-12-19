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
      if (snowman.isJsonArray()) {
         for (JsonElement snowman : snowman.getAsJsonArray()) {
            this.add(snowman.getAsString());
         }
      }
   }

   @Override
   public JsonElement a() {
      JsonArray snowman = new JsonArray();

      for (String snowmanx : this) {
         snowman.add(new JsonPrimitive(snowmanx));
      }

      return snowman;
   }

   protected Set<String> delegate() {
      return this.a;
   }
}
