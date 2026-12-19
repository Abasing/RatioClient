import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import org.lwjgl.util.vector.Vector3f;

public class bgq {
   public static final bgq a = new bgq(new Vector3f(), new Vector3f(), new Vector3f(1.0F, 1.0F, 1.0F));
   public final Vector3f b;
   public final Vector3f c;
   public final Vector3f d;

   public bgq(Vector3f var1, Vector3f var2, Vector3f var3) {
      this.b = new Vector3f(☃);
      this.c = new Vector3f(☃);
      this.d = new Vector3f(☃);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (this.getClass() != ☃.getClass()) {
         return false;
      } else {
         bgq ☃ = (bgq)☃;
         if (!this.b.equals(☃.b)) {
            return false;
         } else {
            return !this.d.equals(☃.d) ? false : this.c.equals(☃.c);
         }
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.b.hashCode();
      ☃ = 31 * ☃ + this.c.hashCode();
      return 31 * ☃ + this.d.hashCode();
   }

   static class a implements JsonDeserializer<bgq> {
      private static final Vector3f a = new Vector3f(0.0F, 0.0F, 0.0F);
      private static final Vector3f b = new Vector3f(0.0F, 0.0F, 0.0F);
      private static final Vector3f c = new Vector3f(1.0F, 1.0F, 1.0F);

      public bgq a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         Vector3f ☃x = this.a(☃, "rotation", a);
         Vector3f ☃xx = this.a(☃, "translation", b);
         ☃xx.scale(0.0625F);
         ☃xx.x = ns.a(☃xx.x, -1.5F, 1.5F);
         ☃xx.y = ns.a(☃xx.y, -1.5F, 1.5F);
         ☃xx.z = ns.a(☃xx.z, -1.5F, 1.5F);
         Vector3f ☃xxx = this.a(☃, "scale", c);
         ☃xxx.x = ns.a(☃xxx.x, -4.0F, 4.0F);
         ☃xxx.y = ns.a(☃xxx.y, -4.0F, 4.0F);
         ☃xxx.z = ns.a(☃xxx.z, -4.0F, 4.0F);
         return new bgq(☃x, ☃xx, ☃xxx);
      }

      private Vector3f a(JsonObject var1, String var2, Vector3f var3) {
         if (!☃.has(☃)) {
            return ☃;
         } else {
            JsonArray ☃ = ni.t(☃, ☃);
            if (☃.size() != 3) {
               throw new JsonParseException("Expected 3 " + ☃ + " values, found: " + ☃.size());
            } else {
               float[] ☃x = new float[3];

               for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
                  ☃x[☃xx] = ni.d(☃.get(☃xx), ☃ + "[" + ☃xx + "]");
               }

               return new Vector3f(☃x[0], ☃x[1], ☃x[2]);
            }
         }
      }
   }
}
