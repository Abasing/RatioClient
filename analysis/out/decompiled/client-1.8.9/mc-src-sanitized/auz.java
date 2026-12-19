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
      float snowman = (a.get(0) + a.get(2)) / 2;
      float snowmanx = (a.get(1) + a.get(3)) / 2;
      GLU.gluUnProject(snowman, snowmanx, 0.0F, b, c, a, d);
      e = new aui(d.get(0), d.get(1), d.get(2));
      int snowmanxx = snowman ? 1 : 0;
      float snowmanxxx = snowman.z;
      float snowmanxxxx = snowman.y;
      f = ns.b(snowmanxxxx * (float) Math.PI / 180.0F) * (1 - snowmanxx * 2);
      h = ns.a(snowmanxxxx * (float) Math.PI / 180.0F) * (1 - snowmanxx * 2);
      i = -h * ns.a(snowmanxxx * (float) Math.PI / 180.0F) * (1 - snowmanxx * 2);
      j = f * ns.a(snowmanxxx * (float) Math.PI / 180.0F) * (1 - snowmanxx * 2);
      g = ns.b(snowmanxxx * (float) Math.PI / 180.0F);
   }

   public static aui a(pk var0, double var1) {
      double snowman = snowman.p + (snowman.s - snowman.p) * snowman;
      double snowmanx = snowman.q + (snowman.t - snowman.q) * snowman;
      double snowmanxx = snowman.r + (snowman.u - snowman.r) * snowman;
      double snowmanxxx = snowman + e.a;
      double snowmanxxxx = snowmanx + e.b;
      double snowmanxxxxx = snowmanxx + e.c;
      return new aui(snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public static afh a(adm var0, pk var1, float var2) {
      aui snowman = a(snowman, snowman);
      cj snowmanx = new cj(snowman);
      alz snowmanxx = snowman.p(snowmanx);
      afh snowmanxxx = snowmanxx.c();
      if (snowmanxxx.t().d()) {
         float snowmanxxxx = 0.0F;
         if (snowmanxx.c() instanceof ahv) {
            snowmanxxxx = ahv.b(snowmanxx.b(ahv.b)) - 0.11111111F;
         }

         float snowmanxxxxx = snowmanx.o() + 1 - snowmanxxxx;
         if (snowman.b >= snowmanxxxxx) {
            snowmanxxx = snowman.p(snowmanx.a()).c();
         }
      }

      return snowmanxxx;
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
