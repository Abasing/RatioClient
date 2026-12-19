public class awm extends avp implements bai {
   private static final jy f = new jy("textures/gui/widgets.png");
   public static final jy a = new jy("textures/gui/spectator_widgets.png");
   private final ave g;
   private long h;
   private baf i;

   public awm(ave var1) {
      this.g = ☃;
   }

   public void a(int var1) {
      this.h = ave.J();
      if (this.i != null) {
         this.i.b(☃);
      } else {
         this.i = new baf(this);
      }
   }

   private float c() {
      long ☃ = this.h - ave.J() + 5000L;
      return ns.a((float)☃ / 2000.0F, 0.0F, 1.0F);
   }

   public void a(avr var1, float var2) {
      if (this.i != null) {
         float ☃ = this.c();
         if (☃ <= 0.0F) {
            this.i.d();
         } else {
            int ☃x = ☃.a() / 2;
            float ☃xx = this.e;
            this.e = -90.0F;
            float ☃xxx = ☃.b() - 22.0F * ☃;
            baj ☃xxxx = this.i.f();
            this.a(☃, ☃, ☃x, ☃xxx, ☃xxxx);
            this.e = ☃xx;
         }
      }
   }

   protected void a(avr var1, float var2, int var3, float var4, baj var5) {
      bfl.B();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, ☃);
      this.g.P().a(f);
      this.a(☃ - 91, ☃, 0, 0, 182, 22);
      if (☃.b() >= 0) {
         this.a(☃ - 91 - 1 + ☃.b() * 20, ☃ - 1.0F, 0, 22, 24, 22);
      }

      avc.c();

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(☃, ☃.a() / 2 - 90 + ☃ * 20 + 2, ☃ + 3.0F, ☃, ☃.a(☃));
      }

      avc.a();
      bfl.C();
      bfl.k();
   }

   private void a(int var1, int var2, float var3, float var4, bah var5) {
      this.g.P().a(a);
      if (☃ != baf.a) {
         int ☃ = (int)(☃ * 255.0F);
         bfl.E();
         bfl.b((float)☃, ☃, 0.0F);
         float ☃x = ☃.B_() ? 1.0F : 0.25F;
         bfl.c(☃x, ☃x, ☃x, ☃);
         ☃.a(☃x, ☃);
         bfl.F();
         String ☃xx = String.valueOf(avh.c(this.g.t.aw[☃].i()));
         if (☃ > 3 && ☃.B_()) {
            this.g.k.a(☃xx, (float)(☃ + 19 - 2 - this.g.k.a(☃xx)), ☃ + 6.0F + 3.0F, 16777215 + (☃ << 24));
         }
      }
   }

   public void a(avr var1) {
      int ☃ = (int)(this.c() * 255.0F);
      if (☃ > 3 && this.i != null) {
         bah ☃x = this.i.b();
         String ☃xx = ☃x != baf.a ? ☃x.A_().d() : this.i.c().b().d();
         if (☃xx != null) {
            int ☃xxx = (☃.a() - this.g.k.a(☃xx)) / 2;
            int ☃xxxx = ☃.b() - 35;
            bfl.E();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.g.k.a(☃xx, (float)☃xxx, (float)☃xxxx, 16777215 + (☃ << 24));
            bfl.k();
            bfl.F();
         }
      }
   }

   @Override
   public void a(baf var1) {
      this.i = null;
      this.h = 0L;
   }

   public boolean a() {
      return this.i != null;
   }

   public void b(int var1) {
      int ☃ = this.i.e() + ☃;

      while (☃ >= 0 && ☃ <= 8 && (this.i.a(☃) == baf.a || !this.i.a(☃).B_())) {
         ☃ += ☃;
      }

      if (☃ >= 0 && ☃ <= 8) {
         this.i.b(☃);
         this.h = ave.J();
      }
   }

   public void b() {
      this.h = ave.J();
      if (this.a()) {
         int ☃ = this.i.e();
         if (☃ != -1) {
            this.i.b(☃);
         }
      } else {
         this.i = new baf(this);
      }
   }
}
