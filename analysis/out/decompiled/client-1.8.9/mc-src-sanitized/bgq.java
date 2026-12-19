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
      this.b = new Vector3f(snowman);
      this.c = new Vector3f(snowman);
      this.d = new Vector3f(snowman);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (this.getClass() != snowman.getClass()) {
         return false;
      } else {
         bgq snowman = (bgq)snowman;
         if (!this.b.equals(snowman.b)) {
            return false;
         } else {
            return !this.d.equals(snowman.d) ? false : this.c.equals(snowman.c);
         }
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.b.hashCode();
      snowman = 31 * snowman + this.c.hashCode();
      return 31 * snowman + this.d.hashCode();
   }

   static class a implements JsonDeserializer<bgq> {
      private static final Vector3f a = new Vector3f(0.0F, 0.0F, 0.0F);
      private static final Vector3f b = new Vector3f(0.0F, 0.0F, 0.0F);
      private static final Vector3f c = new Vector3f(1.0F, 1.0F, 1.0F);

      public bgq a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         Vector3f snowmanx = this.a(snowman, "rotation", a);
         Vector3f snowmanxx = this.a(snowman, "translation", b);
         snowmanxx.scale(0.0625F);
         snowmanxx.x = ns.a(snowmanxx.x, -1.5F, 1.5F);
         snowmanxx.y = ns.a(snowmanxx.y, -1.5F, 1.5F);
         snowmanxx.z = ns.a(snowmanxx.z, -1.5F, 1.5F);
         Vector3f snowmanxxx = this.a(snowman, "scale", c);
         snowmanxxx.x = ns.a(snowmanxxx.x, -4.0F, 4.0F);
         snowmanxxx.y = ns.a(snowmanxxx.y, -4.0F, 4.0F);
         snowmanxxx.z = ns.a(snowmanxxx.z, -4.0F, 4.0F);
         return new bgq(snowmanx, snowmanxx, snowmanxxx);
      }

      private Vector3f a(JsonObject var1, String var2, Vector3f var3) {
         if (!snowman.has(snowman)) {
            return snowman;
         } else {
            JsonArray snowman = ni.t(snowman, snowman);
            if (snowman.size() != 3) {
               throw new JsonParseException("Expected 3 " + snowman + " values, found: " + snowman.size());
            } else {
               float[] snowmanx = new float[3];

               for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
                  snowmanx[snowmanxx] = ni.d(snowman.get(snowmanxx), snowman + "[" + snowmanxx + "]");
               }

               return new Vector3f(snowmanx[0], snowmanx[1], snowmanx[2]);
            }
         }
      }
   }
}
