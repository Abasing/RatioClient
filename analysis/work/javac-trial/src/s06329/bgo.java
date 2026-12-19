import bfj.a;
import net.minecraftforge.client.model.ITransformation;
import net.optifine.model.BlockModelUtils;
import net.optifine.shaders.Shaders;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bgo {
   private static final float a = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
   private static final float b = 1.0F / (float)Math.cos(Math.PI / 4) - 1.0F;

   public bgg a(Vector3f var1, Vector3f var2, bgi var3, bmi var4, cq var5, bor var6, bgj var7, boolean var8, boolean var9) {
      return this.makeBakedQuad(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public bgg makeBakedQuad(Vector3f var1, Vector3f var2, bgi var3, bmi var4, cq var5, ITransformation var6, bgj var7, boolean var8, boolean var9) {
      int[] var10 = this.makeQuadVertexData(var3, var4, var5, this.a(var1, var2), var6, var7, var8, var9);
      cq var11 = a(var10);
      if (var8) {
         this.a(var10, var11, var3.e, var4);
      }

      if (var7 == null) {
         this.a(var10, var11);
      }

      return new bgg(var10, var3.c, var11);
   }

   private int[] makeQuadVertexData(bgi var1, bmi var2, cq var3, float[] var4, ITransformation var5, bgj var6, boolean var7, boolean var8) {
      byte var9 = 28;
      if (Config.isShaders()) {
         var9 = 56;
      }

      int[] var10 = new int[var9];

      for (int var11 = 0; var11 < 4; var11++) {
         this.fillVertexData(var10, var11, var3, var1, var4, var2, var5, var6, var7, var8);
      }

      return var10;
   }

   private int a(cq var1) {
      float var2 = b(var1);
      int var3 = ns.a((int)(var2 * 255.0F), 0, 255);
      return 0xFF000000 | var3 << 16 | var3 << 8 | var3;
   }

   public static float b(cq var0) {
      switch (var0) {
         case a:
            if (Config.isShaders()) {
               return Shaders.blockLightLevel05;
            }

            return 0.5F;
         case b:
            return 1.0F;
         case c:
         case d:
            if (Config.isShaders()) {
               return Shaders.blockLightLevel08;
            }

            return 0.8F;
         case e:
         case f:
            if (Config.isShaders()) {
               return Shaders.blockLightLevel06;
            }

            return 0.6F;
         default:
            return 1.0F;
      }
   }

   private float[] a(Vector3f var1, Vector3f var2) {
      float[] var3 = new float[cq.n.length];
      var3[bfj.a.f] = var1.x / 16.0F;
      var3[bfj.a.e] = var1.y / 16.0F;
      var3[bfj.a.d] = var1.z / 16.0F;
      var3[bfj.a.c] = var2.x / 16.0F;
      var3[bfj.a.b] = var2.y / 16.0F;
      var3[bfj.a.a] = var2.z / 16.0F;
      return var3;
   }

   private void fillVertexData(int[] var1, int var2, cq var3, bgi var4, float[] var5, bmi var6, ITransformation var7, bgj var8, boolean var9, boolean var10) {
      cq var11 = var7.rotate(var3);
      int var12 = var10 ? this.a(var11) : -1;
      bfj.b var13 = bfj.a(var3).a(var2);
      Vector3f var14 = new Vector3f(var5[var13.a], var5[var13.b], var5[var13.c]);
      this.a(var14, var8);
      int var15 = this.rotateVertex(var14, var3, var2, var7, var9);
      BlockModelUtils.snapVertexPosition(var14);
      this.a(var1, var15, var2, var14, var12, var6, var4.e);
   }

   private void a(int[] var1, int var2, int var3, Vector3f var4, int var5, bmi var6, bgk var7) {
      int var8 = var1.length / 4;
      int var9 = var2 * var8;
      var1[var9] = Float.floatToRawIntBits(var4.x);
      var1[var9 + 1] = Float.floatToRawIntBits(var4.y);
      var1[var9 + 2] = Float.floatToRawIntBits(var4.z);
      var1[var9 + 3] = var5;
      var1[var9 + 4] = Float.floatToRawIntBits(var6.a(var7.a(var3) * 0.999 + var7.a((var3 + 2) % 4) * 0.001));
      var1[var9 + 4 + 1] = Float.floatToRawIntBits(var6.b(var7.b(var3) * 0.999 + var7.b((var3 + 2) % 4) * 0.001));
   }

   private void a(Vector3f var1, bgj var2) {
      if (var2 != null) {
         Matrix4f var3 = this.a();
         Vector3f var4 = new Vector3f(0.0F, 0.0F, 0.0F);
         switch (var2.b) {
            case a:
               Matrix4f.rotate(var2.c * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), var3, var3);
               var4.set(0.0F, 1.0F, 1.0F);
               break;
            case b:
               Matrix4f.rotate(var2.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), var3, var3);
               var4.set(1.0F, 0.0F, 1.0F);
               break;
            case c:
               Matrix4f.rotate(var2.c * (float) (Math.PI / 180.0), new Vector3f(0.0F, 0.0F, 1.0F), var3, var3);
               var4.set(1.0F, 1.0F, 0.0F);
         }

         if (var2.d) {
            if (Math.abs(var2.c) == 22.5F) {
               var4.scale(a);
            } else {
               var4.scale(b);
            }

            Vector3f.add(var4, new Vector3f(1.0F, 1.0F, 1.0F), var4);
         } else {
            var4.set(1.0F, 1.0F, 1.0F);
         }

         this.a(var1, new Vector3f(var2.a), var3, var4);
      }
   }

   public int a(Vector3f var1, cq var2, int var3, bor var4, boolean var5) {
      return this.rotateVertex(var1, var2, var3, var4, var5);
   }

   public int rotateVertex(Vector3f var1, cq var2, int var3, ITransformation var4, boolean var5) {
      if (var4 == bor.a) {
         return var3;
      } else {
         this.a(var1, new Vector3f(0.5F, 0.5F, 0.5F), ((bor)var4).a(), new Vector3f(1.0F, 1.0F, 1.0F));
         return var4.rotate(var2, var3);
      }
   }

   private void a(Vector3f var1, Vector3f var2, Matrix4f var3, Vector3f var4) {
      Vector4f var5 = new Vector4f(var1.x - var2.x, var1.y - var2.y, var1.z - var2.z, 1.0F);
      Matrix4f.transform(var3, var5, var5);
      var5.x = var5.x * var4.x;
      var5.y = var5.y * var4.y;
      var5.z = var5.z * var4.z;
      var1.set(var5.x + var2.x, var5.y + var2.y, var5.z + var2.z);
   }

   private Matrix4f a() {
      Matrix4f var1 = new Matrix4f();
      var1.setIdentity();
      return var1;
   }

   public static cq a(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int var3 = var1 * 3;
      Vector3f var4 = new Vector3f(Float.intBitsToFloat(var0[0]), Float.intBitsToFloat(var0[1]), Float.intBitsToFloat(var0[2]));
      Vector3f var5 = new Vector3f(Float.intBitsToFloat(var0[var1]), Float.intBitsToFloat(var0[var1 + 1]), Float.intBitsToFloat(var0[var1 + 2]));
      Vector3f var6 = new Vector3f(Float.intBitsToFloat(var0[var2]), Float.intBitsToFloat(var0[var2 + 1]), Float.intBitsToFloat(var0[var2 + 2]));
      Vector3f var7 = new Vector3f();
      Vector3f var8 = new Vector3f();
      Vector3f var9 = new Vector3f();
      Vector3f.sub(var4, var5, var7);
      Vector3f.sub(var6, var5, var8);
      Vector3f.cross(var8, var7, var9);
      float var10 = (float)Math.sqrt(var9.x * var9.x + var9.y * var9.y + var9.z * var9.z);
      var9.x /= var10;
      var9.y /= var10;
      var9.z /= var10;
      cq var11 = null;
      float var12 = 0.0F;

      for (cq var16 : cq.n) {
         df var17 = var16.m();
         Vector3f var18 = new Vector3f(var17.n(), var17.o(), var17.p());
         float var19 = Vector3f.dot(var9, var18);
         if (var19 >= 0.0F && var19 > var12) {
            var12 = var19;
            var11 = var16;
         }
      }

      return var11 == null ? cq.b : var11;
   }

   public void a(int[] var1, cq var2, bgk var3, bmi var4) {
      for (int var5 = 0; var5 < 4; var5++) {
         this.a(var5, var1, var2, var3, var4);
      }
   }

   private void a(int[] var1, cq var2) {
      int[] var3 = new int[var1.length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      float[] var4 = new float[cq.n.length];
      var4[bfj.a.f] = 999.0F;
      var4[bfj.a.e] = 999.0F;
      var4[bfj.a.d] = 999.0F;
      var4[bfj.a.c] = -999.0F;
      var4[bfj.a.b] = -999.0F;
      var4[bfj.a.a] = -999.0F;
      int var5 = var1.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var5 * var6;
         float var8 = Float.intBitsToFloat(var3[var7]);
         float var9 = Float.intBitsToFloat(var3[var7 + 1]);
         float var10 = Float.intBitsToFloat(var3[var7 + 2]);
         if (var8 < var4[bfj.a.f]) {
            var4[bfj.a.f] = var8;
         }

         if (var9 < var4[bfj.a.e]) {
            var4[bfj.a.e] = var9;
         }

         if (var10 < var4[bfj.a.d]) {
            var4[bfj.a.d] = var10;
         }

         if (var8 > var4[bfj.a.c]) {
            var4[bfj.a.c] = var8;
         }

         if (var9 > var4[bfj.a.b]) {
            var4[bfj.a.b] = var9;
         }

         if (var10 > var4[bfj.a.a]) {
            var4[bfj.a.a] = var10;
         }
      }

      bfj var18 = bfj.a(var2);

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = var5 * var19;
         bfj.b var21 = var18.a(var19);
         float var22 = var4[var21.a];
         float var11 = var4[var21.b];
         float var12 = var4[var21.c];
         var1[var20] = Float.floatToRawIntBits(var22);
         var1[var20 + 1] = Float.floatToRawIntBits(var11);
         var1[var20 + 2] = Float.floatToRawIntBits(var12);

         for (int var13 = 0; var13 < 4; var13++) {
            int var14 = var5 * var13;
            float var15 = Float.intBitsToFloat(var3[var14]);
            float var16 = Float.intBitsToFloat(var3[var14 + 1]);
            float var17 = Float.intBitsToFloat(var3[var14 + 2]);
            if (ns.a(var22, var15) && ns.a(var11, var16) && ns.a(var12, var17)) {
               var1[var20 + 4] = var3[var14 + 4];
               var1[var20 + 4 + 1] = var3[var14 + 4 + 1];
            }
         }
      }
   }

   private void a(int var1, int[] var2, cq var3, bgk var4, bmi var5) {
      int var6 = var2.length / 4;
      int var7 = var6 * var1;
      float var8 = Float.intBitsToFloat(var2[var7]);
      float var9 = Float.intBitsToFloat(var2[var7 + 1]);
      float var10 = Float.intBitsToFloat(var2[var7 + 2]);
      if (var8 < -0.1F || var8 >= 1.1F) {
         var8 -= ns.d(var8);
      }

      if (var9 < -0.1F || var9 >= 1.1F) {
         var9 -= ns.d(var9);
      }

      if (var10 < -0.1F || var10 >= 1.1F) {
         var10 -= ns.d(var10);
      }

      float var11 = 0.0F;
      float var12 = 0.0F;
      switch (var3) {
         case a:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var10) * 16.0F;
            break;
         case b:
            var11 = var8 * 16.0F;
            var12 = var10 * 16.0F;
            break;
         case c:
            var11 = (1.0F - var8) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case d:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case e:
            var11 = var10 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case f:
            var11 = (1.0F - var10) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
      }

      int var13 = var4.c(var1) * var6;
      var2[var13 + 4] = Float.floatToRawIntBits(var5.a((double)var11));
      var2[var13 + 4 + 1] = Float.floatToRawIntBits(var5.b((double)var12));
   }
}
