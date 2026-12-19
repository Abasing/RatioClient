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
      this.k = snowman.k;
      this.l = snowman.l;
      this.m = snowman.m;
      this.n = snowman.n;
      this.o = snowman.o;
      this.p = snowman.p;
   }

   public bgr(bgq var1, bgq var2, bgq var3, bgq var4, bgq var5, bgq var6) {
      this.k = snowman;
      this.l = snowman;
      this.m = snowman;
      this.n = snowman;
      this.o = snowman;
      this.p = snowman;
   }

   public void a(bgr.b var1) {
      bgq snowman = this.b(snowman);
      if (snowman != bgq.a) {
         bfl.b(snowman.c.x + b, snowman.c.y + c, snowman.c.z + d);
         bfl.b(snowman.b.y + f, 0.0F, 1.0F, 0.0F);
         bfl.b(snowman.b.x + e, 1.0F, 0.0F, 0.0F);
         bfl.b(snowman.b.z + g, 0.0F, 0.0F, 1.0F);
         bfl.a(snowman.d.x + h, snowman.d.y + i, snowman.d.z + j);
      }
   }

   public bgq b(bgr.b var1) {
      switch (snowman) {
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
      return !this.b(snowman).equals(bgq.a);
   }

   static class a implements JsonDeserializer<bgr> {
      public bgr a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject snowman = snowman.getAsJsonObject();
         bgq snowmanx = this.a(snowman, snowman, "thirdperson");
         bgq snowmanxx = this.a(snowman, snowman, "firstperson");
         bgq snowmanxxx = this.a(snowman, snowman, "head");
         bgq snowmanxxxx = this.a(snowman, snowman, "gui");
         bgq snowmanxxxxx = this.a(snowman, snowman, "ground");
         bgq snowmanxxxxxx = this.a(snowman, snowman, "fixed");
         return new bgr(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
      }

      private bgq a(JsonDeserializationContext var1, JsonObject var2, String var3) {
         return snowman.has(snowman) ? (bgq)snowman.deserialize(snowman.get(snowman), bgq.class) : bgq.a;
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
