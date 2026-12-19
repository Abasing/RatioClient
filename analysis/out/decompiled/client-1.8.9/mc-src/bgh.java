import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.util.vector.Vector3f;

public class bgh {
   public final Vector3f a;
   public final Vector3f b;
   public final Map<cq, bgi> c;
   public final bgj d;
   public final boolean e;

   public bgh(Vector3f var1, Vector3f var2, Map<cq, bgi> var3, bgj var4, boolean var5) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.a();
   }

   private void a() {
      for (Entry<cq, bgi> ☃ : this.c.entrySet()) {
         float[] ☃x = this.a(☃.getKey());
         ☃.getValue().e.a(☃x);
      }
   }

   private float[] a(cq var1) {
      float[] ☃;
      switch (☃) {
         case a:
         case b:
            ☃ = new float[]{this.a.x, this.a.z, this.b.x, this.b.z};
            break;
         case c:
         case d:
            ☃ = new float[]{this.a.x, 16.0F - this.b.y, this.b.x, 16.0F - this.a.y};
            break;
         case e:
         case f:
            ☃ = new float[]{this.a.z, 16.0F - this.b.y, this.b.z, 16.0F - this.a.y};
            break;
         default:
            throw new NullPointerException();
      }

      return ☃;
   }

   static class a implements JsonDeserializer<bgh> {
      public bgh a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         Vector3f ☃x = this.e(☃);
         Vector3f ☃xx = this.d(☃);
         bgj ☃xxx = this.a(☃);
         Map<cq, bgi> ☃xxxx = this.a(☃, ☃);
         if (☃.has("shade") && !ni.c(☃, "shade")) {
            throw new JsonParseException("Expected shade to be a Boolean");
         } else {
            boolean ☃xxxxx = ni.a(☃, "shade", true);
            return new bgh(☃x, ☃xx, ☃xxxx, ☃xxx, ☃xxxxx);
         }
      }

      private bgj a(JsonObject var1) {
         bgj ☃ = null;
         if (☃.has("rotation")) {
            JsonObject ☃x = ni.s(☃, "rotation");
            Vector3f ☃xx = this.a(☃x, "origin");
            ☃xx.scale(0.0625F);
            cq.a ☃xxx = this.c(☃x);
            float ☃xxxx = this.b(☃x);
            boolean ☃xxxxx = ni.a(☃x, "rescale", false);
            ☃ = new bgj(☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
         }

         return ☃;
      }

      private float b(JsonObject var1) {
         float ☃ = ni.k(☃, "angle");
         if (☃ != 0.0F && ns.e(☃) != 22.5F && ns.e(☃) != 45.0F) {
            throw new JsonParseException("Invalid rotation " + ☃ + " found, only -45/-22.5/0/22.5/45 allowed");
         } else {
            return ☃;
         }
      }

      private cq.a c(JsonObject var1) {
         String ☃ = ni.h(☃, "axis");
         cq.a ☃x = cq.a.a(☃.toLowerCase());
         if (☃x == null) {
            throw new JsonParseException("Invalid rotation axis: " + ☃);
         } else {
            return ☃x;
         }
      }

      private Map<cq, bgi> a(JsonDeserializationContext var1, JsonObject var2) {
         Map<cq, bgi> ☃ = this.b(☃, ☃);
         if (☃.isEmpty()) {
            throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
         } else {
            return ☃;
         }
      }

      private Map<cq, bgi> b(JsonDeserializationContext var1, JsonObject var2) {
         Map<cq, bgi> ☃ = Maps.newEnumMap(cq.class);
         JsonObject ☃x = ni.s(☃, "faces");

         for (Entry<String, JsonElement> ☃xx : ☃x.entrySet()) {
            cq ☃xxx = this.a(☃xx.getKey());
            ☃.put(☃xxx, (bgi)☃.deserialize(☃xx.getValue(), bgi.class));
         }

         return ☃;
      }

      private cq a(String var1) {
         cq ☃ = cq.a(☃);
         if (☃ == null) {
            throw new JsonParseException("Unknown facing: " + ☃);
         } else {
            return ☃;
         }
      }

      private Vector3f d(JsonObject var1) {
         Vector3f ☃ = this.a(☃, "to");
         if (!(☃.x < -16.0F) && !(☃.y < -16.0F) && !(☃.z < -16.0F) && !(☃.x > 32.0F) && !(☃.y > 32.0F) && !(☃.z > 32.0F)) {
            return ☃;
         } else {
            throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + ☃);
         }
      }

      private Vector3f e(JsonObject var1) {
         Vector3f ☃ = this.a(☃, "from");
         if (!(☃.x < -16.0F) && !(☃.y < -16.0F) && !(☃.z < -16.0F) && !(☃.x > 32.0F) && !(☃.y > 32.0F) && !(☃.z > 32.0F)) {
            return ☃;
         } else {
            throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + ☃);
         }
      }

      private Vector3f a(JsonObject var1, String var2) {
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
