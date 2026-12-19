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
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
   }

   static class a implements JsonDeserializer<bgi> {
      public bgi a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         cq ☃x = this.c(☃);
         int ☃xx = this.a(☃);
         String ☃xxx = this.b(☃);
         bgk ☃xxxx = (bgk)☃.deserialize(☃, bgk.class);
         return new bgi(☃x, ☃xx, ☃xxx, ☃xxxx);
      }

      protected int a(JsonObject var1) {
         return ni.a(☃, "tintindex", -1);
      }

      private String b(JsonObject var1) {
         return ni.h(☃, "texture");
      }

      private cq c(JsonObject var1) {
         String ☃ = ni.a(☃, "cullface", "");
         return cq.a(☃);
      }
   }
}
