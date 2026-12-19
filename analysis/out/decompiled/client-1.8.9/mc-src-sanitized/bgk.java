import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class bgk {
   public float[] a;
   public final int b;

   public bgk(float[] var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public float a(int var1) {
      if (this.a == null) {
         throw new NullPointerException("uvs");
      } else {
         int snowman = this.d(snowman);
         return snowman != 0 && snowman != 1 ? this.a[2] : this.a[0];
      }
   }

   public float b(int var1) {
      if (this.a == null) {
         throw new NullPointerException("uvs");
      } else {
         int snowman = this.d(snowman);
         return snowman != 0 && snowman != 3 ? this.a[3] : this.a[1];
      }
   }

   private int d(int var1) {
      return (snowman + this.b / 90) % 4;
   }

   public int c(int var1) {
      return (snowman + (4 - this.b / 90)) % 4;
   }

   public void a(float[] var1) {
      if (this.a == null) {
         this.a = snowman;
      }
   }

   static class a implements JsonDeserializer<bgk> {
      public bgk a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         float[] snowmanx = this.b(snowman);
         int snowmanxx = this.a(snowman);
         return new bgk(snowmanx, snowmanxx);
      }

      protected int a(JsonObject var1) {
         int snowman = ni.a(snowman, "rotation", 0);
         if (snowman >= 0 && snowman % 90 == 0 && snowman / 90 <= 3) {
            return snowman;
         } else {
            throw new JsonParseException("Invalid rotation " + snowman + " found, only 0/90/180/270 allowed");
         }
      }

      private float[] b(JsonObject var1) {
         if (!snowman.has("uv")) {
            return null;
         } else {
            JsonArray snowman = ni.t(snowman, "uv");
            if (snowman.size() != 4) {
               throw new JsonParseException("Expected 4 uv values, found: " + snowman.size());
            } else {
               float[] snowmanx = new float[4];

               for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
                  snowmanx[snowmanxx] = ni.d(snowman.get(snowmanxx), "uv[" + snowmanxx + "]");
               }

               return snowmanx;
            }
         }
      }
   }
}
