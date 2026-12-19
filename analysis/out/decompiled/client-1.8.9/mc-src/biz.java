public class biz extends biv<ur> {
   private static final jy a = new jy("textures/particle/particles.png");

   public biz(biu var1) {
      super(☃);
   }

   public void a(ur var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)☃, (float)☃, (float)☃);
      bfl.B();
      bfl.a(0.5F, 0.5F, 0.5F);
      this.c(☃);
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      int ☃xx = 1;
      int ☃xxx = 2;
      float ☃xxxx = 0.0625F;
      float ☃xxxxx = 0.125F;
      float ☃xxxxxx = 0.125F;
      float ☃xxxxxxx = 0.1875F;
      float ☃xxxxxxxx = 1.0F;
      float ☃xxxxxxxxx = 0.5F;
      float ☃xxxxxxxxxx = 0.5F;
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      ☃x.a(7, bms.j);
      ☃x.b(-0.5, -0.5, 0.0).a(0.0625, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(0.5, -0.5, 0.0).a(0.125, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(0.5, 0.5, 0.0).a(0.125, 0.125).c(0.0F, 1.0F, 0.0F).d();
      ☃x.b(-0.5, 0.5, 0.0).a(0.0625, 0.125).c(0.0F, 1.0F, 0.0F).d();
      ☃.b();
      bfl.C();
      bfl.F();
      if (☃.b != null) {
         float ☃xxxxxxxxxxx = ☃.b.l(☃);
         float ☃xxxxxxxxxxxx = ns.a(ns.c(☃xxxxxxxxxxx) * (float) Math.PI);
         aui ☃xxxxxxxxxxxxx = new aui(-0.36, 0.03, 0.35);
         ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.a(-(☃.b.B + (☃.b.z - ☃.b.B) * ☃) * (float) Math.PI / 180.0F);
         ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b(-(☃.b.A + (☃.b.y - ☃.b.A) * ☃) * (float) Math.PI / 180.0F);
         ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b(☃xxxxxxxxxxxx * 0.5F);
         ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.a(-☃xxxxxxxxxxxx * 0.7F);
         double ☃xxxxxxxxxxxxxx = ☃.b.p + (☃.b.s - ☃.b.p) * ☃ + ☃xxxxxxxxxxxxx.a;
         double ☃xxxxxxxxxxxxxxx = ☃.b.q + (☃.b.t - ☃.b.q) * ☃ + ☃xxxxxxxxxxxxx.b;
         double ☃xxxxxxxxxxxxxxxx = ☃.b.r + (☃.b.u - ☃.b.r) * ☃ + ☃xxxxxxxxxxxxx.c;
         double ☃xxxxxxxxxxxxxxxxx = ☃.b.aS();
         if (this.b.g != null && this.b.g.aB > 0 || ☃.b != ave.A().h) {
            float ☃xxxxxxxxxxxxxxxxxx = (☃.b.aJ + (☃.b.aI - ☃.b.aJ) * ☃) * (float) Math.PI / 180.0F;
            double ☃xxxxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxxxxxxxx = 0.35;
            double ☃xxxxxxxxxxxxxxxxxxxxxx = 0.8;
            ☃xxxxxxxxxxxxxx = ☃.b.p + (☃.b.s - ☃.b.p) * ☃ - ☃xxxxxxxxxxxxxxxxxxxx * 0.35 - ☃xxxxxxxxxxxxxxxxxxx * 0.8;
            ☃xxxxxxxxxxxxxxx = ☃.b.q + ☃xxxxxxxxxxxxxxxxx + (☃.b.t - ☃.b.q) * ☃ - 0.45;
            ☃xxxxxxxxxxxxxxxx = ☃.b.r + (☃.b.u - ☃.b.r) * ☃ - ☃xxxxxxxxxxxxxxxxxxx * 0.35 + ☃xxxxxxxxxxxxxxxxxxxx * 0.8;
            ☃xxxxxxxxxxxxxxxxx = ☃.b.av() ? -0.1875 : 0.0;
         }

         double ☃xxxxxxxxxxxxxxxxxx = ☃.p + (☃.s - ☃.p) * ☃;
         double ☃xxxxxxxxxxxxxxxxxxx = ☃.q + (☃.t - ☃.q) * ☃ + 0.25;
         double ☃xxxxxxxxxxxxxxxxxxxx = ☃.r + (☃.u - ☃.r) * ☃;
         double ☃xxxxxxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxx);
         double ☃xxxxxxxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx) + ☃xxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx);
         bfl.x();
         bfl.f();
         ☃x.a(3, bms.f);
         int ☃xxxxxxxxxxxxxxxxxxxxxxxx = 16;

         for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxx <= 16; ☃xxxxxxxxxxxxxxxxxxxxxxxxx++) {
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx / 16.0F;
            ☃x.b(
                  ☃ + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx,
                  ☃ + ☃xxxxxxxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5 + 0.25,
                  ☃ + ☃xxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .b(0, 0, 0, 255)
               .d();
         }

         ☃.b();
         bfl.e();
         bfl.w();
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   protected jy a(ur var1) {
      return a;
   }
}
