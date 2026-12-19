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
      return ☃ * 360 + ☃;
   }

   private bor(int var3, int var4) {
      this.r = b(☃, ☃);
      this.s = new Matrix4f();
      Matrix4f ☃ = new Matrix4f();
      ☃.setIdentity();
      Matrix4f.rotate(-☃ * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), ☃, ☃);
      this.t = ns.a(☃ / 90);
      Matrix4f ☃x = new Matrix4f();
      ☃x.setIdentity();
      Matrix4f.rotate(-☃ * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), ☃x, ☃x);
      this.u = ns.a(☃ / 90);
      Matrix4f.mul(☃x, ☃, this.s);
   }

   public Matrix4f a() {
      return this.s;
   }

   public cq a(cq var1) {
      cq ☃ = ☃;

      for (int ☃x = 0; ☃x < this.t; ☃x++) {
         ☃ = ☃.a(cq.a.a);
      }

      if (☃.k() != cq.a.b) {
         for (int ☃x = 0; ☃x < this.u; ☃x++) {
            ☃ = ☃.a(cq.a.b);
         }
      }

      return ☃;
   }

   public int a(cq var1, int var2) {
      int ☃ = ☃;
      if (☃.k() == cq.a.a) {
         ☃ = (☃ + this.t) % 4;
      }

      cq ☃x = ☃;

      for (int ☃xx = 0; ☃xx < this.t; ☃xx++) {
         ☃x = ☃x.a(cq.a.a);
      }

      if (☃x.k() == cq.a.b) {
         ☃ = (☃ + this.u) % 4;
      }

      return ☃;
   }

   public static bor a(int var0, int var1) {
      return q.get(b(ns.b(☃, 360), ns.b(☃, 360)));
   }

   static {
      for (bor ☃ : values()) {
         q.put(☃.r, ☃);
      }
   }
}
