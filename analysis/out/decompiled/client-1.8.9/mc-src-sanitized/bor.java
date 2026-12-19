import com.google.common.collect.Maps;
import java.util.Map;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public enum bor {
   a(0, 0),
   b(0, 90),
   c(0, 180),
   d(0, 270),
   e(90, 0),
   f(90, 90),
   g(90, 180),
   h(90, 270),
   i(180, 0),
   j(180, 90),
   k(180, 180),
   l(180, 270),
   m(270, 0),
   n(270, 90),
   o(270, 180),
   p(270, 270);

   private static final Map<Integer, bor> q = Maps.newHashMap();
   private final int r;
   private final Matrix4f s;
   private final int t;
   private final int u;

   private static int b(int var0, int var1) {
      return snowman * 360 + snowman;
   }

   private bor(int var3, int var4) {
      this.r = b(snowman, snowman);
      this.s = new Matrix4f();
      Matrix4f snowman = new Matrix4f();
      snowman.setIdentity();
      Matrix4f.rotate(-snowman * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), snowman, snowman);
      this.t = ns.a(snowman / 90);
      Matrix4f snowmanx = new Matrix4f();
      snowmanx.setIdentity();
      Matrix4f.rotate(-snowman * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), snowmanx, snowmanx);
      this.u = ns.a(snowman / 90);
      Matrix4f.mul(snowmanx, snowman, this.s);
   }

   public Matrix4f a() {
      return this.s;
   }

   public cq a(cq var1) {
      cq snowman = snowman;

      for (int snowmanx = 0; snowmanx < this.t; snowmanx++) {
         snowman = snowman.a(cq.a.a);
      }

      if (snowman.k() != cq.a.b) {
         for (int snowmanx = 0; snowmanx < this.u; snowmanx++) {
            snowman = snowman.a(cq.a.b);
         }
      }

      return snowman;
   }

   public int a(cq var1, int var2) {
      int snowman = snowman;
      if (snowman.k() == cq.a.a) {
         snowman = (snowman + this.t) % 4;
      }

      cq snowmanx = snowman;

      for (int snowmanxx = 0; snowmanxx < this.t; snowmanxx++) {
         snowmanx = snowmanx.a(cq.a.a);
      }

      if (snowmanx.k() == cq.a.b) {
         snowman = (snowman + this.u) % 4;
      }

      return snowman;
   }

   public static bor a(int var0, int var1) {
      return q.get(b(ns.b(snowman, 360), ns.b(snowman, 360)));
   }

   static {
      for (bor snowman : values()) {
         q.put(snowman.r, snowman);
      }
   }
}
