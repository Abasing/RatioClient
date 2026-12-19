import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class bgr {
   public static final bgr a = new bgr();
   public static float b = 0.0F;
   public static float c = 0.0F;
   public static float d = 0.0F;
   public static float e = 0.0F;
   public static float f = 0.0F;
   public static float g = 0.0F;
   public static float h = 0.0F;
   public static float i = 0.0F;
   public static float j = 0.0F;
   public final bgq k;
   public final bgq l;
   public final bgq m;
   public final bgq n;
   public final bgq o;
   public final bgq p;

   private bgr() {
      this(bgq.a, bgq.a, bgq.a, bgq.a, bgq.a, bgq.a);
   }

   public bgr(bgr var1) {
      this.k = ☃.k;
      this.l = ☃.l;
      this.m = ☃.m;
      this.n = ☃.n;
      this.o = ☃.o;
      this.p = ☃.p;
   }

   public bgr(bgq var1, bgq var2, bgq var3, bgq var4, bgq var5, bgq var6) {
      this.k = ☃;
      this.l = ☃;
      this.m = ☃;
      this.n = ☃;
      this.o = ☃;
      this.p = ☃;
   }

   public void a(bgr.b var1) {
      bgq ☃ = this.b(☃);
      if (☃ != bgq.a) {
         bfl.b(☃.c.x + b, ☃.c.y + c, ☃.c.z + d);
         bfl.b(☃.b.y + f, 0.0F, 1.0F, 0.0F);
         bfl.b(☃.b.x + e, 1.0F, 0.0F, 0.0F);
         bfl.b(☃.b.z + g, 0.0F, 0.0F, 1.0F);
         bfl.a(☃.d.x + h, ☃.d.y + i, ☃.d.z + j);
      }
   }

   public bgq b(bgr.b var1) {
      switch (☃) {
         case b:
            return this.k;
         case c:
            return this.l;
         case d:
            return this.m;
         case e:
            return this.n;
         case f:
            return this.o;
         case g:
            return this.p;
         default:
            return bgq.a;
      }
   }

   public boolean c(bgr.b var1) {
      return !this.b(☃).equals(bgq.a);
   }

   static class a implements JsonDeserializer<bgr> {
      public bgr a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject ☃ = ☃.getAsJsonObject();
         bgq ☃x = this.a(☃, ☃, "thirdperson");
         bgq ☃xx = this.a(☃, ☃, "firstperson");
         bgq ☃xxx = this.a(☃, ☃, "head");
         bgq ☃xxxx = this.a(☃, ☃, "gui");
         bgq ☃xxxxx = this.a(☃, ☃, "ground");
         bgq ☃xxxxxx = this.a(☃, ☃, "fixed");
         return new bgr(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx);
      }

      private bgq a(JsonDeserializationContext var1, JsonObject var2, String var3) {
         return ☃.has(☃) ? (bgq)☃.deserialize(☃.get(☃), bgq.class) : bgq.a;
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f,
      g;
   }
}
