public class rb extends rd {
   private qa d;
   private pr e;
   adm a;
   private double f;
   private sw g;
   private int h;
   float b;
   float c;
   private boolean i;

   public rb(qa var1, double var2, float var4, float var5) {
      this.d = ☃;
      this.a = ☃.o;
      this.f = ☃;
      this.g = ☃.s();
      this.c = ☃;
      this.b = ☃;
      this.a(3);
      if (!(☃.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
      }
   }

   @Override
   public boolean a() {
      pr ☃ = this.d.co();
      if (☃ == null) {
         return false;
      } else if (☃ instanceof wn && ((wn)☃).v()) {
         return false;
      } else if (this.d.cn()) {
         return false;
      } else if (this.d.h(☃) < this.c * this.c) {
         return false;
      } else {
         this.e = ☃;
         return true;
      }
   }

   @Override
   public boolean b() {
      return !this.g.m() && this.d.h(this.e) > this.b * this.b && !this.d.cn();
   }

   @Override
   public void c() {
      this.h = 0;
      this.i = ((sv)this.d.s()).e();
      ((sv)this.d.s()).a(false);
   }

   @Override
   public void d() {
      this.e = null;
      this.g.n();
      ((sv)this.d.s()).a(true);
   }

   private boolean a(cj var1) {
      alz ☃ = this.a.p(☃);
      afh ☃x = ☃.c();
      return ☃x == afi.a ? true : !☃x.d();
   }

   @Override
   public void e() {
      this.d.p().a(this.e, 10.0F, this.d.bQ());
      if (!this.d.cn()) {
         if (--this.h <= 0) {
            this.h = 10;
            if (!this.g.a(this.e, this.f)) {
               if (!this.d.cc()) {
                  if (!(this.d.h(this.e) < 144.0)) {
                     int ☃ = ns.c(this.e.s) - 2;
                     int ☃x = ns.c(this.e.u) - 2;
                     int ☃xx = ns.c(this.e.aR().b);

                     for (int ☃xxx = 0; ☃xxx <= 4; ☃xxx++) {
                        for (int ☃xxxx = 0; ☃xxxx <= 4; ☃xxxx++) {
                           if ((☃xxx < 1 || ☃xxxx < 1 || ☃xxx > 3 || ☃xxxx > 3)
                              && adm.a(this.a, new cj(☃ + ☃xxx, ☃xx - 1, ☃x + ☃xxxx))
                              && this.a(new cj(☃ + ☃xxx, ☃xx, ☃x + ☃xxxx))
                              && this.a(new cj(☃ + ☃xxx, ☃xx + 1, ☃x + ☃xxxx))) {
                              this.d.b(☃ + ☃xxx + 0.5F, ☃xx, ☃x + ☃xxxx + 0.5F, this.d.y, this.d.z);
                              this.g.n();
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
