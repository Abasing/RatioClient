import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.lwjgl.opengl.GL11;

public class avc {
   private static FloatBuffer a = avd.h(16);
   private static final aui b = new aui(0.2F, 1.0, -0.7F).a();
   private static final aui c = new aui(-0.2F, 1.0, 0.7F).a();

   public static void a() {
      bfl.f();
      bfl.b(0);
      bfl.b(1);
      bfl.h();
   }

   public static void b() {
      bfl.e();
      bfl.a(0);
      bfl.a(1);
      bfl.g();
      bfl.a(1032, 5634);
      float snowman = 0.4F;
      float snowmanx = 0.6F;
      float snowmanxx = 0.0F;
      GL11.glLight(16384, 4611, a(b.a, b.b, b.c, 0.0));
      GL11.glLight(16384, 4609, a(snowmanx, snowmanx, snowmanx, 1.0F));
      GL11.glLight(16384, 4608, a(0.0F, 0.0F, 0.0F, 1.0F));
      GL11.glLight(16384, 4610, a(snowmanxx, snowmanxx, snowmanxx, 1.0F));
      GL11.glLight(16385, 4611, a(c.a, c.b, c.c, 0.0));
      GL11.glLight(16385, 4609, a(snowmanx, snowmanx, snowmanx, 1.0F));
      GL11.glLight(16385, 4608, a(0.0F, 0.0F, 0.0F, 1.0F));
      GL11.glLight(16385, 4610, a(snowmanxx, snowmanxx, snowmanxx, 1.0F));
      bfl.j(7424);
      GL11.glLightModel(2899, a(snowman, snowman, snowman, 1.0F));
   }

   private static FloatBuffer a(double var0, double var2, double var4, double var6) {
      return a((float)snowman, (float)snowman, (float)snowman, (float)snowman);
   }

   private static FloatBuffer a(float var0, float var1, float var2, float var3) {
      ((Buffer)a).clear();
      a.put(snowman).put(snowman).put(snowman).put(snowman);
      ((Buffer)a).flip();
      return a;
   }

   public static void c() {
      bfl.E();
      bfl.b(-30.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(165.0F, 1.0F, 0.0F, 0.0F);
      b();
      bfl.F();
   }
}
