public class sv extends sw {
   protected ata a;
   private boolean f;

   public sv(ps var1, adm var2) {
      super(☃, ☃);
   }

   @Override
   protected asy a() {
      this.a = new ata();
      this.a.a(true);
      return new asy(this.a);
   }

   @Override
   protected boolean b() {
      return this.b.C || this.h() && this.o() || this.b.au() && this.b instanceof we && this.b.m instanceof tn;
   }

   @Override
   protected aui c() {
      return new aui(this.b.s, this.p(), this.b.u);
   }

   private int p() {
      if (this.b.V() && this.h()) {
         int ☃ = (int)this.b.aR().b;
         afh ☃x = this.c.p(new cj(ns.c(this.b.s), ☃, ns.c(this.b.u))).c();
         int ☃xx = 0;

         while (☃x == afi.i || ☃x == afi.j) {
            ☃x = this.c.p(new cj(ns.c(this.b.s), ++☃, ns.c(this.b.u))).c();
            if (++☃xx > 16) {
               return (int)this.b.aR().b;
            }
         }

         return ☃;
      } else {
         return (int)(this.b.aR().b + 0.5);
      }
   }

   @Override
   protected void d() {
      super.d();
      if (this.f) {
         if (this.c.i(new cj(ns.c(this.b.s), (int)(this.b.aR().b + 0.5), ns.c(this.b.u)))) {
            return;
         }

         for (int ☃ = 0; ☃ < this.d.d(); ☃++) {
            asv ☃x = this.d.a(☃);
            if (this.c.i(new cj(☃x.a, ☃x.b, ☃x.c))) {
               this.d.b(☃ - 1);
               return;
            }
         }
      }
   }

   @Override
   protected boolean a(aui var1, aui var2, int var3, int var4, int var5) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.c);
      double ☃xx = ☃.a - ☃.a;
      double ☃xxx = ☃.c - ☃.c;
      double ☃xxxx = ☃xx * ☃xx + ☃xxx * ☃xxx;
      if (☃xxxx < 1.0E-8) {
         return false;
      } else {
         double ☃xxxxx = 1.0 / Math.sqrt(☃xxxx);
         ☃xx *= ☃xxxxx;
         ☃xxx *= ☃xxxxx;
         ☃ += 2;
         ☃ += 2;
         if (!this.a(☃, (int)☃.b, ☃x, ☃, ☃, ☃, ☃, ☃xx, ☃xxx)) {
            return false;
         } else {
            ☃ -= 2;
            ☃ -= 2;
            double ☃xxxxxx = 1.0 / Math.abs(☃xx);
            double ☃xxxxxxx = 1.0 / Math.abs(☃xxx);
            double ☃xxxxxxxx = ☃ * 1 - ☃.a;
            double ☃xxxxxxxxx = ☃x * 1 - ☃.c;
            if (☃xx >= 0.0) {
               ☃xxxxxxxx++;
            }

            if (☃xxx >= 0.0) {
               ☃xxxxxxxxx++;
            }

            ☃xxxxxxxx /= ☃xx;
            ☃xxxxxxxxx /= ☃xxx;
            int ☃xxxxxxxxxx = ☃xx < 0.0 ? -1 : 1;
            int ☃xxxxxxxxxxx = ☃xxx < 0.0 ? -1 : 1;
            int ☃xxxxxxxxxxxx = ns.c(☃.a);
            int ☃xxxxxxxxxxxxx = ns.c(☃.c);
            int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃;
            int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx - ☃x;

            while (☃xxxxxxxxxxxxxx * ☃xxxxxxxxxx > 0 || ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxx > 0) {
               if (☃xxxxxxxx < ☃xxxxxxxxx) {
                  ☃xxxxxxxx += ☃xxxxxx;
                  ☃ += ☃xxxxxxxxxx;
                  ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃;
               } else {
                  ☃xxxxxxxxx += ☃xxxxxxx;
                  ☃x += ☃xxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx - ☃x;
               }

               if (!this.a(☃, (int)☃.b, ☃x, ☃, ☃, ☃, ☃, ☃xx, ☃xxx)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, aui var7, double var8, double var10) {
      int ☃ = ☃ - ☃ / 2;
      int ☃x = ☃ - ☃ / 2;
      if (!this.b(☃, ☃, ☃x, ☃, ☃, ☃, ☃, ☃, ☃)) {
         return false;
      } else {
         for (int ☃xx = ☃; ☃xx < ☃ + ☃; ☃xx++) {
            for (int ☃xxx = ☃x; ☃xxx < ☃x + ☃; ☃xxx++) {
               double ☃xxxx = ☃xx + 0.5 - ☃.a;
               double ☃xxxxx = ☃xxx + 0.5 - ☃.c;
               if (!(☃xxxx * ☃ + ☃xxxxx * ☃ < 0.0)) {
                  afh ☃xxxxxx = this.c.p(new cj(☃xx, ☃ - 1, ☃xxx)).c();
                  arm ☃xxxxxxx = ☃xxxxxx.t();
                  if (☃xxxxxxx == arm.a) {
                     return false;
                  }

                  if (☃xxxxxxx == arm.h && !this.b.V()) {
                     return false;
                  }

                  if (☃xxxxxxx == arm.i) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private boolean b(int var1, int var2, int var3, int var4, int var5, int var6, aui var7, double var8, double var10) {
      for (cj ☃ : cj.a(new cj(☃, ☃, ☃), new cj(☃ + ☃ - 1, ☃ + ☃ - 1, ☃ + ☃ - 1))) {
         double ☃x = ☃.n() + 0.5 - ☃.a;
         double ☃xx = ☃.p() + 0.5 - ☃.c;
         if (!(☃x * ☃ + ☃xx * ☃ < 0.0)) {
            afh ☃xxx = this.c.p(☃).c();
            if (!☃xxx.b((adq)this.c, ☃)) {
               return false;
            }
         }
      }

      return true;
   }

   public void a(boolean var1) {
      this.a.c(☃);
   }

   public boolean e() {
      return this.a.e();
   }

   public void b(boolean var1) {
      this.a.b(☃);
   }

   public void c(boolean var1) {
      this.a.a(☃);
   }

   public boolean g() {
      return this.a.b();
   }

   public void d(boolean var1) {
      this.a.d(☃);
   }

   public boolean h() {
      return this.a.d();
   }

   public void e(boolean var1) {
      this.f = ☃;
   }
}
