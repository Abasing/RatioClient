package mc;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import org.lwjgl.util.glu.GLU;

public class auz {
   private static final IntBuffer a = avd.f(16);
   private static final FloatBuffer b = avd.h(16);
   private static final FloatBuffer c = avd.h(16);
   private static final FloatBuffer d = avd.h(3);
   private static final aui e = new aui(0.0, 0.0, 0.0);
   private static final aui projectVec = new aui(0.0, 0.0, 0.0);
   private static float f;
   private static float g;
   private static float h;
   private static float i;
   private static float j;

   public static void a(wn var0, boolean var1) {
      float var2 = (aF.cFX[0] + aF.cFX[2]) / 2;
      float var3 = (aF.cFX[1] + aF.cFX[3]) / 2;
      a.put(aF.cFX);
      ((Buffer)a).rewind();
      GLU.gluUnProject(var2, var3, 0.0F, aF.getMatrixBuffer(5888), aF.getMatrixBuffer(5889), a, d);
      e.a = d.get(0);
      e.b = d.get(1);
      e.c = d.get(2);
      int var4 = var1 ? 1 : 0;
      float var5 = db.minecraft.getRenderManager().getPlayerViewX();
      float var6 = db.minecraft.getRenderManager().getPlayerViewY();
      f = ns.b(var6 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
      h = ns.a(var6 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
      i = -h * ns.a(var5 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
      j = f * ns.a(var5 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
      g = ns.b(var5 * (float) Math.PI / 180.0F);
   }

   public static aui a(pk var0, double var1) {
      double var3 = var0.p + (var0.s - var0.p) * var1;
      double var5 = var0.q + (var0.t - var0.q) * var1;
      double var7 = var0.r + (var0.u - var0.r) * var1;
      double var9 = var3 + e.a;
      double var11 = var5 + e.b;
      double var13 = var7 + e.c;
      return projectVec.set(var9, var11, var13);
   }

   public static afh a(adm var0, pk var1, float var2) {
      aui var3 = a(var1, var2);
      int var4 = ns.c(var3.a);
      int var5 = ns.c(var3.b);
      int var6 = ns.c(var3.c);
      alz var7 = var0.getBlockState(var4, var5, var6);
      afh var8 = var7.c();
      if (var8.t().d()) {
         float var9 = 0.0F;
         if (var7.c() instanceof ahv) {
            var9 = ahv.b((Integer)var7.b(ahv.b)) - 0.11111111F;
         }

         float var10 = var5 + 1 - var9;
         if (var3.b >= var10) {
            var8 = var0.getBlockState(var4, var5 + 1, var6).c();
         }
      }

      return var8;
   }

   public static aui a() {
      return e;
   }

   public static float b() {
      return ave.A().t.aB == 2 ? -f : f;
   }

   public static float c() {
      return g;
   }

   public static float d() {
      return ave.A().t.aB == 2 ? -h : h;
   }

   public static float e() {
      return i;
   }

   public static float f() {
      return j;
   }
}
