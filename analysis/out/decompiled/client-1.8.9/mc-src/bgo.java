import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bgo {
   private static final float a = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
   private static final float b = 1.0F / (float)Math.cos((float) (Math.PI / 4)) - 1.0F;

   public bgg a(Vector3f var1, Vector3f var2, bgi var3, bmi var4, cq var5, bor var6, bgj var7, boolean var8, boolean var9) {
      int[] ☃ = this.a(☃, ☃, ☃, this.a(☃, ☃), ☃, ☃, ☃, ☃);
      cq ☃x = a(☃);
      if (☃) {
         this.a(☃, ☃x, ☃.e, ☃);
      }

      if (☃ == null) {
         this.a(☃, ☃x);
      }

      return new bgg(☃, ☃.c, ☃x);
   }

   private int[] a(bgi var1, bmi var2, cq var3, float[] var4, bor var5, bgj var6, boolean var7, boolean var8) {
      int[] ☃ = new int[28];

      for (int ☃x = 0; ☃x < 4; ☃x++) {
         this.a(☃, ☃x, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }

      return ☃;
   }

   private int a(cq var1) {
      float ☃ = this.b(☃);
      int ☃x = ns.a((int)(☃ * 255.0F), 0, 255);
      return 0xFF000000 | ☃x << 16 | ☃x << 8 | ☃x;
   }

   private float b(cq var1) {
      switch (☃) {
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
      float[] ☃ = new float[cq.values().length];
      ☃[bfj.a.f] = ☃.x / 16.0F;
      ☃[bfj.a.e] = ☃.y / 16.0F;
      ☃[bfj.a.d] = ☃.z / 16.0F;
      ☃[bfj.a.c] = ☃.x / 16.0F;
      ☃[bfj.a.b] = ☃.y / 16.0F;
      ☃[bfj.a.a] = ☃.z / 16.0F;
      return ☃;
   }

   private void a(int[] var1, int var2, cq var3, bgi var4, float[] var5, bmi var6, bor var7, bgj var8, boolean var9, boolean var10) {
      cq ☃ = ☃.a(☃);
      int ☃x = ☃ ? this.a(☃) : -1;
      bfj.b ☃xx = bfj.a(☃).a(☃);
      Vector3f ☃xxx = new Vector3f(☃[☃xx.a], ☃[☃xx.b], ☃[☃xx.c]);
      this.a(☃xxx, ☃);
      int ☃xxxx = this.a(☃xxx, ☃, ☃, ☃, ☃);
      this.a(☃, ☃xxxx, ☃, ☃xxx, ☃x, ☃, ☃.e);
   }

   private void a(int[] var1, int var2, int var3, Vector3f var4, int var5, bmi var6, bgk var7) {
      int ☃ = ☃ * 7;
      ☃[☃] = Float.floatToRawIntBits(☃.x);
      ☃[☃ + 1] = Float.floatToRawIntBits(☃.y);
      ☃[☃ + 2] = Float.floatToRawIntBits(☃.z);
      ☃[☃ + 3] = ☃;
      ☃[☃ + 4] = Float.floatToRawIntBits(☃.a((double)☃.a(☃)));
      ☃[☃ + 4 + 1] = Float.floatToRawIntBits(☃.b((double)☃.b(☃)));
   }

   private void a(Vector3f var1, bgj var2) {
      if (☃ != null) {
         Matrix4f ☃ = this.a();
         Vector3f ☃x = new Vector3f(0.0F, 0.0F, 0.0F);
         switch (☃.b) {
            case a:
               Matrix4f.rotate(☃.c * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), ☃, ☃);
               ☃x.set(0.0F, 1.0F, 1.0F);
               break;
            case b:
               Matrix4f.rotate(☃.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), ☃, ☃);
               ☃x.set(1.0F, 0.0F, 1.0F);
               break;
            case c:
               Matrix4f.rotate(☃.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 0.0F, 1.0F), ☃, ☃);
               ☃x.set(1.0F, 1.0F, 0.0F);
         }

         if (☃.d) {
            if (Math.abs(☃.c) == 22.5F) {
               ☃x.scale(a);
            } else {
               ☃x.scale(b);
            }

            Vector3f.add(☃x, new Vector3f(1.0F, 1.0F, 1.0F), ☃x);
         } else {
            ☃x.set(1.0F, 1.0F, 1.0F);
         }

         this.a(☃, new Vector3f(☃.a), ☃, ☃x);
      }
   }

   public int a(Vector3f var1, cq var2, int var3, bor var4, boolean var5) {
      if (☃ == bor.a) {
         return ☃;
      } else {
         this.a(☃, new Vector3f(0.5F, 0.5F, 0.5F), ☃.a(), new Vector3f(1.0F, 1.0F, 1.0F));
         return ☃.a(☃, ☃);
      }
   }

   private void a(Vector3f var1, Vector3f var2, Matrix4f var3, Vector3f var4) {
      Vector4f ☃ = new Vector4f(☃.x - ☃.x, ☃.y - ☃.y, ☃.z - ☃.z, 1.0F);
      Matrix4f.transform(☃, ☃, ☃);
      ☃.x = ☃.x * ☃.x;
      ☃.y = ☃.y * ☃.y;
      ☃.z = ☃.z * ☃.z;
      ☃.set(☃.x + ☃.x, ☃.y + ☃.y, ☃.z + ☃.z);
   }

   private Matrix4f a() {
      Matrix4f ☃ = new Matrix4f();
      ☃.setIdentity();
      return ☃;
   }

   public static cq a(int[] var0) {
      Vector3f ☃ = new Vector3f(Float.intBitsToFloat(☃[0]), Float.intBitsToFloat(☃[1]), Float.intBitsToFloat(☃[2]));
      Vector3f ☃x = new Vector3f(Float.intBitsToFloat(☃[7]), Float.intBitsToFloat(☃[8]), Float.intBitsToFloat(☃[9]));
      Vector3f ☃xx = new Vector3f(Float.intBitsToFloat(☃[14]), Float.intBitsToFloat(☃[15]), Float.intBitsToFloat(☃[16]));
      Vector3f ☃xxx = new Vector3f();
      Vector3f ☃xxxx = new Vector3f();
      Vector3f ☃xxxxx = new Vector3f();
      Vector3f.sub(☃, ☃x, ☃xxx);
      Vector3f.sub(☃xx, ☃x, ☃xxxx);
      Vector3f.cross(☃xxxx, ☃xxx, ☃xxxxx);
      float ☃xxxxxx = (float)Math.sqrt(☃xxxxx.x * ☃xxxxx.x + ☃xxxxx.y * ☃xxxxx.y + ☃xxxxx.z * ☃xxxxx.z);
      ☃xxxxx.x /= ☃xxxxxx;
      ☃xxxxx.y /= ☃xxxxxx;
      ☃xxxxx.z /= ☃xxxxxx;
      cq ☃xxxxxxx = null;
      float ☃xxxxxxxx = 0.0F;

      for (cq ☃xxxxxxxxx : cq.values()) {
         df ☃xxxxxxxxxx = ☃xxxxxxxxx.m();
         Vector3f ☃xxxxxxxxxxx = new Vector3f(☃xxxxxxxxxx.n(), ☃xxxxxxxxxx.o(), ☃xxxxxxxxxx.p());
         float ☃xxxxxxxxxxxx = Vector3f.dot(☃xxxxx, ☃xxxxxxxxxxx);
         if (☃xxxxxxxxxxxx >= 0.0F && ☃xxxxxxxxxxxx > ☃xxxxxxxx) {
            ☃xxxxxxxx = ☃xxxxxxxxxxxx;
            ☃xxxxxxx = ☃xxxxxxxxx;
         }
      }

      return ☃xxxxxxx == null ? cq.b : ☃xxxxxxx;
   }

   public void a(int[] var1, cq var2, bgk var3, bmi var4) {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   private void a(int[] var1, cq var2) {
      int[] ☃ = new int[☃.length];
      System.arraycopy(☃, 0, ☃, 0, ☃.length);
      float[] ☃x = new float[cq.values().length];
      ☃x[bfj.a.f] = 999.0F;
      ☃x[bfj.a.e] = 999.0F;
      ☃x[bfj.a.d] = 999.0F;
      ☃x[bfj.a.c] = -999.0F;
      ☃x[bfj.a.b] = -999.0F;
      ☃x[bfj.a.a] = -999.0F;

      for (int ☃xx = 0; ☃xx < 4; ☃xx++) {
         int ☃xxx = 7 * ☃xx;
         float ☃xxxx = Float.intBitsToFloat(☃[☃xxx]);
         float ☃xxxxx = Float.intBitsToFloat(☃[☃xxx + 1]);
         float ☃xxxxxx = Float.intBitsToFloat(☃[☃xxx + 2]);
         if (☃xxxx < ☃x[bfj.a.f]) {
            ☃x[bfj.a.f] = ☃xxxx;
         }

         if (☃xxxxx < ☃x[bfj.a.e]) {
            ☃x[bfj.a.e] = ☃xxxxx;
         }

         if (☃xxxxxx < ☃x[bfj.a.d]) {
            ☃x[bfj.a.d] = ☃xxxxxx;
         }

         if (☃xxxx > ☃x[bfj.a.c]) {
            ☃x[bfj.a.c] = ☃xxxx;
         }

         if (☃xxxxx > ☃x[bfj.a.b]) {
            ☃x[bfj.a.b] = ☃xxxxx;
         }

         if (☃xxxxxx > ☃x[bfj.a.a]) {
            ☃x[bfj.a.a] = ☃xxxxxx;
         }
      }

      bfj ☃xx = bfj.a(☃);

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < 4; ☃xxxxxxx++) {
         int ☃xxxxxxxx = 7 * ☃xxxxxxx;
         bfj.b ☃xxxxxxxxx = ☃xx.a(☃xxxxxxx);
         float ☃xxxxxxxxxx = ☃x[☃xxxxxxxxx.a];
         float ☃xxxxxxxxxxx = ☃x[☃xxxxxxxxx.b];
         float ☃xxxxxxxxxxxx = ☃x[☃xxxxxxxxx.c];
         ☃[☃xxxxxxxx] = Float.floatToRawIntBits(☃xxxxxxxxxx);
         ☃[☃xxxxxxxx + 1] = Float.floatToRawIntBits(☃xxxxxxxxxxx);
         ☃[☃xxxxxxxx + 2] = Float.floatToRawIntBits(☃xxxxxxxxxxxx);

         for (int ☃xxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxx++) {
            int ☃xxxxxxxxxxxxxx = 7 * ☃xxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxx = Float.intBitsToFloat(☃[☃xxxxxxxxxxxxxx]);
            float ☃xxxxxxxxxxxxxxxx = Float.intBitsToFloat(☃[☃xxxxxxxxxxxxxx + 1]);
            float ☃xxxxxxxxxxxxxxxxx = Float.intBitsToFloat(☃[☃xxxxxxxxxxxxxx + 2]);
            if (ns.a(☃xxxxxxxxxx, ☃xxxxxxxxxxxxxxx) && ns.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx) && ns.a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx)) {
               ☃[☃xxxxxxxx + 4] = ☃[☃xxxxxxxxxxxxxx + 4];
               ☃[☃xxxxxxxx + 4 + 1] = ☃[☃xxxxxxxxxxxxxx + 4 + 1];
            }
         }
      }
   }

   private void a(int var1, int[] var2, cq var3, bgk var4, bmi var5) {
      int ☃ = 7 * ☃;
      float ☃x = Float.intBitsToFloat(☃[☃]);
      float ☃xx = Float.intBitsToFloat(☃[☃ + 1]);
      float ☃xxx = Float.intBitsToFloat(☃[☃ + 2]);
      if (☃x < -0.1F || ☃x >= 1.1F) {
         ☃x -= ns.d(☃x);
      }

      if (☃xx < -0.1F || ☃xx >= 1.1F) {
         ☃xx -= ns.d(☃xx);
      }

      if (☃xxx < -0.1F || ☃xxx >= 1.1F) {
         ☃xxx -= ns.d(☃xxx);
      }

      float ☃xxxx = 0.0F;
      float ☃xxxxx = 0.0F;
      switch (☃) {
         case a:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = (1.0F - ☃xxx) * 16.0F;
            break;
         case b:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = ☃xxx * 16.0F;
            break;
         case c:
            ☃xxxx = (1.0F - ☃x) * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case d:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case e:
            ☃xxxx = ☃xxx * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case f:
            ☃xxxx = (1.0F - ☃xxx) * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
      }

      int ☃xxxx = ☃.c(☃) * 7;
      ☃[☃xxxx + 4] = Float.floatToRawIntBits(☃.a((double)☃xxxx));
      ☃[☃xxxx + 4 + 1] = Float.floatToRawIntBits(☃.b((double)☃xxxxx));
   }
}
