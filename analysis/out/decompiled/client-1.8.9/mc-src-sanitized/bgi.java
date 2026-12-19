import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class bgi {
   public static final cq a = null;
   public final cq b;
   public final int c;
   public final String d;
   public final bgk e;

   public bgi(cq var1, int var2, String var3, bgk var4) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   static class a implements JsonDeserializer<bgi> {
      public bgi a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         cq snowmanx = this.c(snowman);
         int snowmanxx = this.a(snowman);
         String snowmanxxx = this.b(snowman);
         bgk snowmanxxxx = (bgk)snowman.deserialize(snowman, bgk.class);
         return new bgi(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
      }

      protected int a(JsonObject var1) {
         return ni.a(snowman, "tintindex", -1);
      }

      private String b(JsonObject var1) {
         return ni.h(snowman, "texture");
      }

      private cq c(JsonObject var1) {
         String snowman = ni.a(snowman, "cullface", "");
         return cq.a(snowman);
      }
   }
}
