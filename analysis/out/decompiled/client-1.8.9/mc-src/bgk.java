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
      this.a = ☃;
      this.b = ☃;
   }

   public float a(int var1) {
      if (this.a == null) {
         throw new NullPointerException("uvs");
      } else {
         int ☃ = this.d(☃);
         return ☃ != 0 && ☃ != 1 ? this.a[2] : this.a[0];
      }
   }

   public float b(int var1) {
      if (this.a == null) {
         throw new NullPointerException("uvs");
      } else {
         int ☃ = this.d(☃);
         return ☃ != 0 && ☃ != 3 ? this.a[3] : this.a[1];
      }
   }

   private int d(int var1) {
      return (☃ + this.b / 90) % 4;
   }

   public int c(int var1) {
      return (☃ + (4 - this.b / 90)) % 4;
   }

   public void a(float[] var1) {
      if (this.a == null) {
         this.a = ☃;
      }
   }

   static class a implements JsonDeserializer<bgk> {
      public bgk a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         float[] ☃x = this.b(☃);
         int ☃xx = this.a(☃);
         return new bgk(☃x, ☃xx);
      }

      protected int a(JsonObject var1) {
         int ☃ = ni.a(☃, "rotation", 0);
         if (☃ >= 0 && ☃ % 90 == 0 && ☃ / 90 <= 3) {
            return ☃;
         } else {
            throw new JsonParseException("Invalid rotation " + ☃ + " found, only 0/90/180/270 allowed");
         }
      }

      private float[] b(JsonObject var1) {
         if (!☃.has("uv")) {
            return null;
         } else {
            JsonArray ☃ = ni.t(☃, "uv");
            if (☃.size() != 4) {
               throw new JsonParseException("Expected 4 uv values, found: " + ☃.size());
            } else {
               float[] ☃x = new float[4];

               for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
                  ☃x[☃xx] = ni.d(☃.get(☃xx), "uv[" + ☃xx + "]");
               }

               return ☃x;
            }
         }
      }
   }
}
