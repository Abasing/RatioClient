import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bgo {
   private static final float a = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
   private static final float b = 1.0F / (float)Math.cos((float) (Math.PI / 4)) - 1.0F;

   public bgg a(Vector3f var1, Vector3f var2, bgi var3, bmi var4, cq var5, bor var6, bgj var7, boolean var8, boolean var9) {
      int[] snowman = this.a(snowman, snowman, snowman, this.a(snowman, snowman), snowman, snowman, snowman, snowman);
      cq snowmanx = a(snowman);
      if (snowman) {
         this.a(snowman, snowmanx, snowman.e, snowman);
      }

      if (snowman == null) {
         this.a(snowman, snowmanx);
      }

      return new bgg(snowman, snowman.c, snowmanx);
   }

   private int[] a(bgi var1, bmi var2, cq var3, float[] var4, bor var5, bgj var6, boolean var7, boolean var8) {
      int[] snowman = new int[28];

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         this.a(snowman, snowmanx, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }

      return snowman;
   }

   private int a(cq var1) {
      float snowman = this.b(snowman);
      int snowmanx = ns.a((int)(snowman * 255.0F), 0, 255);
      return 0xFF000000 | snowmanx << 16 | snowmanx << 8 | snowmanx;
   }

   private float b(cq var1) {
      switch (snowman) {
         case a:
            return 0.5F;
         case b:
            return 1.0F;
         case c:
         case d:
            return 0.8F;
         case e:
         case f:
            return 0.6F;
         default:
            return 1.0F;
      }
   }

   private float[] a(Vector3f var1, Vector3f var2) {
      float[] snowman = new float[cq.values().length];
      snowman[bfj.a.f] = snowman.x / 16.0F;
      snowman[bfj.a.e] = snowman.y / 16.0F;
      snowman[bfj.a.d] = snowman.z / 16.0F;
      snowman[bfj.a.c] = snowman.x / 16.0F;
      snowman[bfj.a.b] = snowman.y / 16.0F;
      snowman[bfj.a.a] = snowman.z / 16.0F;
      return snowman;
   }

   private void a(int[] var1, int var2, cq var3, bgi var4, float[] var5, bmi var6, bor var7, bgj var8, boolean var9, boolean var10) {
      cq snowman = snowman.a(snowman);
      int snowmanx = snowman ? this.a(snowman) : -1;
      bfj.b snowmanxx = bfj.a(snowman).a(snowman);
      Vector3f snowmanxxx = new Vector3f(snowman[snowmanxx.a], snowman[snowmanxx.b], snowman[snowmanxx.c]);
      this.a(snowmanxxx, snowman);
      int snowmanxxxx = this.a(snowmanxxx, snowman, snowman, snowman, snowman);
      this.a(snowman, snowmanxxxx, snowman, snowmanxxx, snowmanx, snowman, snowman.e);
   }

   private void a(int[] var1, int var2, int var3, Vector3f var4, int var5, bmi var6, bgk var7) {
      int snowman = snowman * 7;
      snowman[snowman] = Float.floatToRawIntBits(snowman.x);
      snowman[snowman + 1] = Float.floatToRawIntBits(snowman.y);
      snowman[snowman + 2] = Float.floatToRawIntBits(snowman.z);
      snowman[snowman + 3] = snowman;
      snowman[snowman + 4] = Float.floatToRawIntBits(snowman.a((double)snowman.a(snowman)));
      snowman[snowman + 4 + 1] = Float.floatToRawIntBits(snowman.b((double)snowman.b(snowman)));
   }

   private void a(Vector3f var1, bgj var2) {
      if (snowman != null) {
         Matrix4f snowman = this.a();
         Vector3f snowmanx = new Vector3f(0.0F, 0.0F, 0.0F);
         switch (snowman.b) {
            case a:
               Matrix4f.rotate(snowman.c * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), snowman, snowman);
               snowmanx.set(0.0F, 1.0F, 1.0F);
               break;
            case b:
               Matrix4f.rotate(snowman.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), snowman, snowman);
               snowmanx.set(1.0F, 0.0F, 1.0F);
               break;
            case c:
               Matrix4f.rotate(snowman.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 0.0F, 1.0F), snowman, snowman);
               snowmanx.set(1.0F, 1.0F, 0.0F);
         }

         if (snowman.d) {
            if (Math.abs(snowman.c) == 22.5F) {
               snowmanx.scale(a);
            } else {
               snowmanx.scale(b);
            }

            Vector3f.add(snowmanx, new Vector3f(1.0F, 1.0F, 1.0F), snowmanx);
         } else {
            snowmanx.set(1.0F, 1.0F, 1.0F);
         }

         this.a(snowman, new Vector3f(snowman.a), snowman, snowmanx);
      }
   }

   public int a(Vector3f var1, cq var2, int var3, bor var4, boolean var5) {
      if (snowman == bor.a) {
         return snowman;
      } else {
         this.a(snowman, new Vector3f(0.5F, 0.5F, 0.5F), snowman.a(), new Vector3f(1.0F, 1.0F, 1.0F));
         return snowman.a(snowman, snowman);
      }
   }

   private void a(Vector3f var1, Vector3f var2, Matrix4f var3, Vector3f var4) {
      Vector4f snowman = new Vector4f(snowman.x - snowman.x, snowman.y - snowman.y, snowman.z - snowman.z, 1.0F);
      Matrix4f.transform(snowman, snowman, snowman);
      snowman.x = snowman.x * snowman.x;
      snowman.y = snowman.y * snowman.y;
      snowman.z = snowman.z * snowman.z;
      snowman.set(snowman.x + snowman.x, snowman.y + snowman.y, snowman.z + snowman.z);
   }

   private Matrix4f a() {
      Matrix4f snowman = new Matrix4f();
      snowman.setIdentity();
      return snowman;
   }

   public static cq a(int[] var0) {
      Vector3f snowman = new Vector3f(Float.intBitsToFloat(snowman[0]), Float.intBitsToFloat(snowman[1]), Float.intBitsToFloat(snowman[2]));
      Vector3f snowmanx = new Vector3f(Float.intBitsToFloat(snowman[7]), Float.intBitsToFloat(snowman[8]), Float.intBitsToFloat(snowman[9]));
      Vector3f snowmanxx = new Vector3f(Float.intBitsToFloat(snowman[14]), Float.intBitsToFloat(snowman[15]), Float.intBitsToFloat(snowman[16]));
      Vector3f snowmanxxx = new Vector3f();
      Vector3f snowmanxxxx = new Vector3f();
      Vector3f snowmanxxxxx = new Vector3f();
      Vector3f.sub(snowman, snowmanx, snowmanxxx);
      Vector3f.sub(snowmanxx, snowmanx, snowmanxxxx);
      Vector3f.cross(snowmanxxxx, snowmanxxx, snowmanxxxxx);
      float snowmanxxxxxx = (float)Math.sqrt(snowmanxxxxx.x * snowmanxxxxx.x + snowmanxxxxx.y * snowmanxxxxx.y + snowmanxxxxx.z * snowmanxxxxx.z);
      snowmanxxxxx.x /= snowmanxxxxxx;
      snowmanxxxxx.y /= snowmanxxxxxx;
      snowmanxxxxx.z /= snowmanxxxxxx;
      cq snowmanxxxxxxx = null;
      float snowmanxxxxxxxx = 0.0F;

      for (cq snowmanxxxxxxxxx : cq.values()) {
         df snowmanxxxxxxxxxx = snowmanxxxxxxxxx.m();
         Vector3f snowmanxxxxxxxxxxx = new Vector3f(snowmanxxxxxxxxxx.n(), snowmanxxxxxxxxxx.o(), snowmanxxxxxxxxxx.p());
         float snowmanxxxxxxxxxxxx = Vector3f.dot(snowmanxxxxx, snowmanxxxxxxxxxxx);
         if (snowmanxxxxxxxxxxxx >= 0.0F && snowmanxxxxxxxxxxxx > snowmanxxxxxxxx) {
            snowmanxxxxxxxx = snowmanxxxxxxxxxxxx;
            snowmanxxxxxxx = snowmanxxxxxxxxx;
         }
      }

      return snowmanxxxxxxx == null ? cq.b : snowmanxxxxxxx;
   }

   public void a(int[] var1, cq var2, bgk var3, bmi var4) {
      for (int snowman = 0; snowman < 4; snowman++) {
         this.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   private void a(int[] var1, cq var2) {
      int[] snowman = new int[snowman.length];
      System.arraycopy(snowman, 0, snowman, 0, snowman.length);
      float[] snowmanx = new float[cq.values().length];
      snowmanx[bfj.a.f] = 999.0F;
      snowmanx[bfj.a.e] = 999.0F;
      snowmanx[bfj.a.d] = 999.0F;
      snowmanx[bfj.a.c] = -999.0F;
      snowmanx[bfj.a.b] = -999.0F;
      snowmanx[bfj.a.a] = -999.0F;

      for (int snowmanxx = 0; snowmanxx < 4; snowmanxx++) {
         int snowmanxxx = 7 * snowmanxx;
         float snowmanxxxx = Float.intBitsToFloat(snowman[snowmanxxx]);
         float snowmanxxxxx = Float.intBitsToFloat(snowman[snowmanxxx + 1]);
         float snowmanxxxxxx = Float.intBitsToFloat(snowman[snowmanxxx + 2]);
         if (snowmanxxxx < snowmanx[bfj.a.f]) {
            snowmanx[bfj.a.f] = snowmanxxxx;
         }

         if (snowmanxxxxx < snowmanx[bfj.a.e]) {
            snowmanx[bfj.a.e] = snowmanxxxxx;
         }

         if (snowmanxxxxxx < snowmanx[bfj.a.d]) {
            snowmanx[bfj.a.d] = snowmanxxxxxx;
         }

         if (snowmanxxxx > snowmanx[bfj.a.c]) {
            snowmanx[bfj.a.c] = snowmanxxxx;
         }

         if (snowmanxxxxx > snowmanx[bfj.a.b]) {
            snowmanx[bfj.a.b] = snowmanxxxxx;
         }

         if (snowmanxxxxxx > snowmanx[bfj.a.a]) {
            snowmanx[bfj.a.a] = snowmanxxxxxx;
         }
      }

      bfj snowmanxx = bfj.a(snowman);

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 4; snowmanxxxxxxx++) {
         int snowmanxxxxxxxx = 7 * snowmanxxxxxxx;
         bfj.b snowmanxxxxxxxxx = snowmanxx.a(snowmanxxxxxxx);
         float snowmanxxxxxxxxxx = snowmanx[snowmanxxxxxxxxx.a];
         float snowmanxxxxxxxxxxx = snowmanx[snowmanxxxxxxxxx.b];
         float snowmanxxxxxxxxxxxx = snowmanx[snowmanxxxxxxxxx.c];
         snowman[snowmanxxxxxxxx] = Float.floatToRawIntBits(snowmanxxxxxxxxxx);
         snowman[snowmanxxxxxxxx + 1] = Float.floatToRawIntBits(snowmanxxxxxxxxxxx);
         snowman[snowmanxxxxxxxx + 2] = Float.floatToRawIntBits(snowmanxxxxxxxxxxxx);

         for (int snowmanxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxx++) {
            int snowmanxxxxxxxxxxxxxx = 7 * snowmanxxxxxxxxxxxxx;
            float snowmanxxxxxxxxxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxxxxxxxxxx]);
            float snowmanxxxxxxxxxxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxxxxxxxxxx + 1]);
            float snowmanxxxxxxxxxxxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxxxxxxxxxx + 2]);
            if (ns.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx) && ns.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx) && ns.a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx)) {
               snowman[snowmanxxxxxxxx + 4] = snowman[snowmanxxxxxxxxxxxxxx + 4];
               snowman[snowmanxxxxxxxx + 4 + 1] = snowman[snowmanxxxxxxxxxxxxxx + 4 + 1];
            }
         }
      }
   }

   private void a(int var1, int[] var2, cq var3, bgk var4, bmi var5) {
      int snowman = 7 * snowman;
      float snowmanx = Float.intBitsToFloat(snowman[snowman]);
      float snowmanxx = Float.intBitsToFloat(snowman[snowman + 1]);
      float snowmanxxx = Float.intBitsToFloat(snowman[snowman + 2]);
      if (snowmanx < -0.1F || snowmanx >= 1.1F) {
         snowmanx -= ns.d(snowmanx);
      }

      if (snowmanxx < -0.1F || snowmanxx >= 1.1F) {
         snowmanxx -= ns.d(snowmanxx);
      }

      if (snowmanxxx < -0.1F || snowmanxxx >= 1.1F) {
         snowmanxxx -= ns.d(snowmanxxx);
      }

      float snowmanxxxx = 0.0F;
      float snowmanxxxxx = 0.0F;
      switch (snowman) {
         case a:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxxx) * 16.0F;
            break;
         case b:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = snowmanxxx * 16.0F;
            break;
         case c:
            snowmanxxxx = (1.0F - snowmanx) * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case d:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case e:
            snowmanxxxx = snowmanxxx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case f:
            snowmanxxxx = (1.0F - snowmanxxx) * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
      }

      int snowmanxxxx = snowman.c(snowman) * 7;
      snowman[snowmanxxxx + 4] = Float.floatToRawIntBits(snowman.a((double)snowmanxxxx));
      snowman[snowmanxxxx + 4 + 1] = Float.floatToRawIntBits(snowman.b((double)snowmanxxxxx));
   }
}
