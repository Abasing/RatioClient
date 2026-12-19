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
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.a();
   }

   private void a() {
      for (Entry<cq, bgi> snowman : this.c.entrySet()) {
         float[] snowmanx = this.a(snowman.getKey());
         snowman.getValue().e.a(snowmanx);
      }
   }

   private float[] a(cq var1) {
      float[] snowman;
      switch (snowman) {
         case a:
         case b:
            snowman = new float[]{this.a.x, this.a.z, this.b.x, this.b.z};
            break;
         case c:
         case d:
            snowman = new float[]{this.a.x, 16.0F - this.b.y, this.b.x, 16.0F - this.a.y};
            break;
         case e:
         case f:
            snowman = new float[]{this.a.z, 16.0F - this.b.y, this.b.z, 16.0F - this.a.y};
            break;
         default:
            throw new NullPointerException();
      }

      return snowman;
   }

   static class a implements JsonDeserializer<bgh> {
      public bgh a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         Vector3f snowmanx = this.e(snowman);
         Vector3f snowmanxx = this.d(snowman);
         bgj snowmanxxx = this.a(snowman);
         Map<cq, bgi> snowmanxxxx = this.a(snowman, snowman);
         if (snowman.has("shade") && !ni.c(snowman, "shade")) {
            throw new JsonParseException("Expected shade to be a Boolean");
         } else {
            boolean snowmanxxxxx = ni.a(snowman, "shade", true);
            return new bgh(snowmanx, snowmanxx, snowmanxxxx, snowmanxxx, snowmanxxxxx);
         }
      }

      private bgj a(JsonObject var1) {
         bgj snowman = null;
         if (snowman.has("rotation")) {
            JsonObject snowmanx = ni.s(snowman, "rotation");
            Vector3f snowmanxx = this.a(snowmanx, "origin");
            snowmanxx.scale(0.0625F);
            cq.a snowmanxxx = this.c(snowmanx);
            float snowmanxxxx = this.b(snowmanx);
            boolean snowmanxxxxx = ni.a(snowmanx, "rescale", false);
            snowman = new bgj(snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
         }

         return snowman;
      }

      private float b(JsonObject var1) {
         float snowman = ni.k(snowman, "angle");
         if (snowman != 0.0F && ns.e(snowman) != 22.5F && ns.e(snowman) != 45.0F) {
            throw new JsonParseException("Invalid rotation " + snowman + " found, only -45/-22.5/0/22.5/45 allowed");
         } else {
            return snowman;
         }
      }

      private cq.a c(JsonObject var1) {
         String snowman = ni.h(snowman, "axis");
         cq.a snowmanx = cq.a.a(snowman.toLowerCase());
         if (snowmanx == null) {
            throw new JsonParseException("Invalid rotation axis: " + snowman);
         } else {
            return snowmanx;
         }
      }

      private Map<cq, bgi> a(JsonDeserializationContext var1, JsonObject var2) {
         Map<cq, bgi> snowman = this.b(snowman, snowman);
         if (snowman.isEmpty()) {
            throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
         } else {
            return snowman;
         }
      }

      private Map<cq, bgi> b(JsonDeserializationContext var1, JsonObject var2) {
         Map<cq, bgi> snowman = Maps.newEnumMap(cq.class);
         JsonObject snowmanx = ni.s(snowman, "faces");

         for (Entry<String, JsonElement> snowmanxx : snowmanx.entrySet()) {
            cq snowmanxxx = this.a(snowmanxx.getKey());
            snowman.put(snowmanxxx, (bgi)snowman.deserialize(snowmanxx.getValue(), bgi.class));
         }

         return snowman;
      }

      private cq a(String var1) {
         cq snowman = cq.a(snowman);
         if (snowman == null) {
            throw new JsonParseException("Unknown facing: " + snowman);
         } else {
            return snowman;
         }
      }

      private Vector3f d(JsonObject var1) {
         Vector3f snowman = this.a(snowman, "to");
         if (!(snowman.x < -16.0F) && !(snowman.y < -16.0F) && !(snowman.z < -16.0F) && !(snowman.x > 32.0F) && !(snowman.y > 32.0F) && !(snowman.z > 32.0F)) {
            return snowman;
         } else {
            throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + snowman);
         }
      }

      private Vector3f e(JsonObject var1) {
         Vector3f snowman = this.a(snowman, "from");
         if (!(snowman.x < -16.0F) && !(snowman.y < -16.0F) && !(snowman.z < -16.0F) && !(snowman.x > 32.0F) && !(snowman.y > 32.0F) && !(snowman.z > 32.0F)) {
            return snowman;
         } else {
            throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + snowman);
         }
      }

      private Vector3f a(JsonObject var1, String var2) {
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
