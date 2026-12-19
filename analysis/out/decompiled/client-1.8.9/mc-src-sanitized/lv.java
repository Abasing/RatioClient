import com.google.gson.JsonObject;
import java.util.Date;

public class lv extends ls<String> {
   public lv(String var1) {
      this(snowman, null, null, null, null);
   }

   public lv(String var1, Date var2, String var3, Date var4, String var5) {
      super(snowman, snowman, snowman, snowman, snowman);
   }

   public lv(JsonObject var1) {
      super(b(snowman), snowman);
   }

   private static String b(JsonObject var0) {
      return snowman.has("ip") ? snowman.get("ip").getAsString() : null;
   }

   @Override
   protected void a(JsonObject var1) {
      if (this.f() != null) {
         snowman.addProperty("ip", this.f());
         super.a(snowman);
      }
   }
}
