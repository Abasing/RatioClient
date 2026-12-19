public class rf extends ro {
   private final wi c;
   private boolean d;
   private boolean e;
   private int f;

   public rf(wi var1, double var2) {
      super(☃, ☃, 16);
      this.c = ☃;
   }

   @Override
   public boolean a() {
      if (this.a <= 0) {
         if (!this.c.o.Q().b("mobGriefing")) {
            return false;
         }

         this.f = -1;
         this.d = this.c.cu();
         this.e = this.c.ct();
      }

      return super.a();
   }

   @Override
   public boolean b() {
      return this.f >= 0 && super.b();
   }

   @Override
   public void c() {
      super.c();
   }

   @Override
   public void d() {
      super.d();
   }

   @Override
   public void e() {
      super.e();
      this.c.p().a(this.b.n() + 0.5, this.b.o() + 1, this.b.p() + 0.5, 10.0F, this.c.bQ());
      if (this.f()) {
         adm ☃ = this.c.o;
         cj ☃x = this.b.a();
         alz ☃xx = ☃.p(☃x);
         afh ☃xxx = ☃xx.c();
         if (this.f == 0 && ☃xxx instanceof afz && ☃xx.b(afz.a) == 7) {
            ☃.b(☃x, true);
         } else if (this.f == 1 && ☃xxx == afi.a) {
            oq ☃xxxx = this.c.cq();

            for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.o_(); ☃xxxxx++) {
               zx ☃xxxxxx = ☃xxxx.a(☃xxxxx);
               boolean ☃xxxxxxx = false;
               if (☃xxxxxx != null) {
                  if (☃xxxxxx.b() == zy.N) {
                     ☃.a(☃x, afi.aj.Q(), 3);
                     ☃xxxxxxx = true;
                  } else if (☃xxxxxx.b() == zy.bS) {
                     ☃.a(☃x, afi.cc.Q(), 3);
                     ☃xxxxxxx = true;
                  } else if (☃xxxxxx.b() == zy.bR) {
                     ☃.a(☃x, afi.cb.Q(), 3);
                     ☃xxxxxxx = true;
                  }
               }

               if (☃xxxxxxx) {
                  ☃xxxxxx.b--;
                  if (☃xxxxxx.b <= 0) {
                     ☃xxxx.a(☃xxxxx, null);
                  }
                  break;
               }
            }
         }

         this.f = -1;
         this.a = 10;
      }
   }

   @Override
   protected boolean a(adm var1, cj var2) {
      afh ☃ = ☃.p(☃).c();
      if (☃ == afi.ak) {
         ☃ = ☃.a();
         alz ☃x = ☃.p(☃);
         ☃ = ☃x.c();
         if (☃ instanceof afz && ☃x.b(afz.a) == 7 && this.e && (this.f == 0 || this.f < 0)) {
            this.f = 0;
            return true;
         }

         if (☃ == afi.a && this.d && (this.f == 1 || this.f < 0)) {
            this.f = 1;
            return true;
         }
      }

      return false;
   }
}
