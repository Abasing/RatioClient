import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.util.vector.Matrix4f;

public class blv {
   private static final Logger a = LogManager.getLogger();
   private int b;
   private final int c;
   private final int d;
   private final IntBuffer e;
   private final FloatBuffer f;
   private final String g;
   private boolean h;
   private final blq i;

   public blv(String var1, int var2, int var3, blq var4) {
      this.g = snowman;
      this.c = snowman;
      this.d = snowman;
      this.i = snowman;
      if (snowman <= 3) {
         this.e = BufferUtils.createIntBuffer(snowman);
         this.f = null;
      } else {
         this.e = null;
         this.f = BufferUtils.createFloatBuffer(snowman);
      }

      this.b = -1;
      this.h();
   }

   private void h() {
      this.h = true;
      if (this.i != null) {
         this.i.d();
      }
   }

   public static int a(String var0) {
      int snowman = -1;
      if (snowman.equals("int")) {
         snowman = 0;
      } else if (snowman.equals("float")) {
         snowman = 4;
      } else if (snowman.startsWith("matrix")) {
         if (snowman.endsWith("2x2")) {
            snowman = 8;
         } else if (snowman.endsWith("3x3")) {
            snowman = 9;
         } else if (snowman.endsWith("4x4")) {
            snowman = 10;
         }
      }

      return snowman;
   }

   public void b(int var1) {
      this.b = snowman;
   }

   public String a() {
      return this.g;
   }

   public void a(float var1) {
      ((Buffer)this.f).position(0);
      this.f.put(0, snowman);
      this.h();
   }

   public void a(float var1, float var2) {
      ((Buffer)this.f).position(0);
      this.f.put(0, snowman);
      this.f.put(1, snowman);
      this.h();
   }

   public void a(float var1, float var2, float var3) {
      ((Buffer)this.f).position(0);
      this.f.put(0, snowman);
      this.f.put(1, snowman);
      this.f.put(2, snowman);
      this.h();
   }

   public void a(float var1, float var2, float var3, float var4) {
      ((Buffer)this.f).position(0);
      this.f.put(snowman);
      this.f.put(snowman);
      this.f.put(snowman);
      this.f.put(snowman);
      ((Buffer)this.f).flip();
      this.h();
   }

   public void b(float var1, float var2, float var3, float var4) {
      ((Buffer)this.f).position(0);
      if (this.d >= 4) {
         this.f.put(0, snowman);
      }

      if (this.d >= 5) {
         this.f.put(1, snowman);
      }

      if (this.d >= 6) {
         this.f.put(2, snowman);
      }

      if (this.d >= 7) {
         this.f.put(3, snowman);
      }

      this.h();
   }

   public void a(int var1, int var2, int var3, int var4) {
      ((Buffer)this.e).position(0);
      if (this.d >= 0) {
         this.e.put(0, snowman);
      }

      if (this.d >= 1) {
         this.e.put(1, snowman);
      }

      if (this.d >= 2) {
         this.e.put(2, snowman);
      }

      if (this.d >= 3) {
         this.e.put(3, snowman);
      }

      this.h();
   }

   public void a(float[] var1) {
      if (snowman.length < this.c) {
         a.warn("Uniform.set called with a too-small value array (expected " + this.c + ", got " + snowman.length + "). Ignoring.");
      } else {
         ((Buffer)this.f).position(0);
         this.f.put(snowman);
         ((Buffer)this.f).position(0);
         this.h();
      }
   }

   public void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      ((Buffer)this.f).position(0);
      this.f.put(0, snowman);
      this.f.put(1, snowman);
      this.f.put(2, snowman);
      this.f.put(3, snowman);
      this.f.put(4, snowman);
      this.f.put(5, snowman);
      this.f.put(6, snowman);
      this.f.put(7, snowman);
      this.f.put(8, snowman);
      this.f.put(9, snowman);
      this.f.put(10, snowman);
      this.f.put(11, snowman);
      this.f.put(12, snowman);
      this.f.put(13, snowman);
      this.f.put(14, snowman);
      this.f.put(15, snowman);
      this.h();
   }

   public void a(Matrix4f var1) {
      this.a(snowman.m00, snowman.m01, snowman.m02, snowman.m03, snowman.m10, snowman.m11, snowman.m12, snowman.m13, snowman.m20, snowman.m21, snowman.m22, snowman.m23, snowman.m30, snowman.m31, snowman.m32, snowman.m33);
   }

   public void b() {
      if (!this.h) {
      }

      this.h = false;
      if (this.d <= 3) {
         this.i();
      } else if (this.d <= 7) {
         this.j();
      } else {
         if (this.d > 10) {
            a.warn("Uniform.upload called, but type value (" + this.d + ") is not " + "a valid type. Ignoring.");
            return;
         }

         this.k();
      }
   }

   private void i() {
      switch (this.d) {
         case 0:
            bqs.a(this.b, this.e);
            break;
         case 1:
            bqs.b(this.b, this.e);
            break;
         case 2:
            bqs.c(this.b, this.e);
            break;
         case 3:
            bqs.d(this.b, this.e);
            break;
         default:
            a.warn("Uniform.upload called, but count value (" + this.c + ") is " + " not in the range of 1 to 4. Ignoring.");
      }
   }

   private void j() {
      switch (this.d) {
         case 4:
            bqs.a(this.b, this.f);
            break;
         case 5:
            bqs.b(this.b, this.f);
            break;
         case 6:
            bqs.c(this.b, this.f);
            break;
         case 7:
            bqs.d(this.b, this.f);
            break;
         default:
            a.warn("Uniform.upload called, but count value (" + this.c + ") is " + "not in the range of 1 to 4. Ignoring.");
      }
   }

   private void k() {
      switch (this.d) {
         case 8:
            bqs.a(this.b, true, this.f);
            break;
         case 9:
            bqs.b(this.b, true, this.f);
            break;
         case 10:
            bqs.c(this.b, true, this.f);
      }
   }
}
