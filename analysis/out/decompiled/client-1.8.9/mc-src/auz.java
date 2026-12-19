import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class auz {
   private static final IntBuffer a = avd.f(16);
   private static final FloatBuffer b = avd.h(16);
   private static final FloatBuffer c = avd.h(16);
   private static final FloatBuffer d = avd.h(3);
   private static aui e = new aui(0.0, 0.0, 0.0);
   private static float f;
   private static float g;
   private static float h;
   private static float i;
   private static float j;

   public static void a(wn var0, boolean var1) {
      bfl.a(2982, b);
      bfl.a(2983, c);
      GL11.glGetInteger(2978, a);
      float ☃ = (a.get(0) + a.get(2)) / 2;
      float ☃x = (a.get(1) + a.get(3)) / 2;
      GLU.gluUnProject(☃, ☃x, 0.0F, b, c, a, d);
      e = new aui(d.get(0), d.get(1), d.get(2));
      int ☃xx = ☃ ? 1 : 0;
      float ☃xxx = ☃.z;
      float ☃xxxx = ☃.y;
      f = ns.b(☃xxxx * (float) Math.PI / 180.0F) * (1 - ☃xx * 2);
      h = ns.a(☃xxxx * (float) Math.PI / 180.0F) * (1 - ☃xx * 2);
      i = -h * ns.a(☃xxx * (float) Math.PI / 180.0F) * (1 - ☃xx * 2);
      j = f * ns.a(☃xxx * (float) Math.PI / 180.0F) * (1 - ☃xx * 2);
      g = ns.b(☃xxx * (float) Math.PI / 180.0F);
   }

   public static aui a(pk var0, double var1) {
      double ☃ = ☃.p + (☃.s - ☃.p) * ☃;
      double ☃x = ☃.q + (☃.t - ☃.q) * ☃;
      double ☃xx = ☃.r + (☃.u - ☃.r) * ☃;
      double ☃xxx = ☃ + e.a;
      double ☃xxxx = ☃x + e.b;
      double ☃xxxxx = ☃xx + e.c;
      return new aui(☃xxx, ☃xxxx, ☃xxxxx);
   }

   public static afh a(adm var0, pk var1, float var2) {
      aui ☃ = a(☃, ☃);
      cj ☃x = new cj(☃);
      alz ☃xx = ☃.p(☃x);
      afh ☃xxx = ☃xx.c();
      if (☃xxx.t().d()) {
         float ☃xxxx = 0.0F;
         if (☃xx.c() instanceof ahv) {
            ☃xxxx = ahv.b(☃xx.b(ahv.b)) - 0.11111111F;
         }

         float ☃xxxxx = ☃x.o() + 1 - ☃xxxx;
         if (☃.b >= ☃xxxxx) {
            ☃xxx = ☃.p(☃x.a()).c();
         }
      }

      return ☃xxx;
   }

   public static aui a() {
      return e;
   }

   public static float b() {
      return f;
   }

   public static float c() {
      return g;
   }

   public static float d() {
      return h;
   }

   public static float e() {
      return i;
   }

   public static float f() {
      return j;
   }
}
